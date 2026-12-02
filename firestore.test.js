const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfile(uid, serverTimestamp) {
  return {
    userId: uid,
    displayName: "Puzzle Player",
    coins: 150,
    iqScore: 100,
    streakCount: 0,
    lastDailyDate: "",
    solvedCount: 0,
    hintsUsed: 0,
    hapticsEnabled: true,
    createdAt: serverTimestamp,
    updatedAt: serverTimestamp,
  };
}

function validSolvedLevel(uid, levelId, serverTimestamp) {
  return {
    userId: uid,
    levelId: levelId,
    levelTitle: "The Silent Key",
    category: "Classic Riddles",
    attempts: 1,
    hintsUsed: 0,
    coinsEarned: 20,
    solvedWithSkip: false,
    createdAt: serverTimestamp,
    updatedAt: serverTimestamp,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write user profiles or solvedLevels", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("solvedLevels").get());
  await assertFails(unauthDb.collection("users").get());
});

test("Authenticated user can create and read own profile with valid schema", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, now))
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
});

test("Authenticated user cannot list /users collection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").get());
});

test("Authenticated user cannot read or write another user's profile or solvedLevels", async () => {
  const now = new Date();
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const adminDb = ctx.firestore();
    await adminDb.collection("users").doc(BOB_UID).set(validProfile(BOB_UID, now));
    await adminDb.collection("users").doc(BOB_UID).collection("solvedLevels").doc("lvl_01").set(validSolvedLevel(BOB_UID, "lvl_01", now));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("solvedLevels").get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("solvedLevels").doc("lvl_02").set(validSolvedLevel(ALICE_UID, "lvl_02", now))
  );
});

test("Shadow Update & Ghost Field test: reject extra unknown fields", async () => {
  const now = new Date();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...validProfile(ALICE_UID, now),
      isAdmin: true,
    })
  );
});

test("Value Poisoning test: reject negative coins or oversized displayName", async () => {
  const now = new Date();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...validProfile(ALICE_UID, now),
      coins: -50,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...validProfile(ALICE_UID, now),
      displayName: "A".repeat(65),
    })
  );
});

test("Authenticated user can create, update, list, and delete own solvedLevels", async () => {
  const now = new Date();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, now))
  );
  const lvlRef = aliceDb.collection("users").doc(ALICE_UID).collection("solvedLevels").doc("lvl_01");
  await assertSucceeds(lvlRef.set(validSolvedLevel(ALICE_UID, "lvl_01", now)));
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("solvedLevels").get()
  );
  await assertSucceeds(
    lvlRef.update({
      attempts: 2,
      updatedAt: new Date(),
    })
  );
  await assertSucceeds(lvlRef.delete());
});

test("Immutable createdAt cannot be altered on profile update", async () => {
  const t1 = new Date(Date.now() - 10000);
  const t2 = new Date();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, t1))
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      coins: 130,
      createdAt: t2,
      updatedAt: t2,
    })
  );
});
