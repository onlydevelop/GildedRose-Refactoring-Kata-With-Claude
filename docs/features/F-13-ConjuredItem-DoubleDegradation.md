# Feature: F-13 — Conjured Item Double Degradation

## Context

Conjured items are a new category introduced by a supplier. They degrade in Quality twice as fast as normal items: -2 per day before the sell-by date, and -4 per day after (`SellIn < 0`). This represents their magical nature — they lose their enchantment more rapidly than mundane goods. Like all non-legendary items, their Quality is never negative and capped at 50.

This is the **only unimplemented feature** and will be implemented via the TDD cycle: RED → GREEN → (REFACTOR optional).

---

## Critical Files

- **Test file (read-write):** `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- **Production file (read-write):** `Java/src/main/java/com/gildedrose/GildedRose.java`
- **Read-only (C-1):** `Java/src/main/java/com/gildedrose/Item.java`

---

## TDD Steps

### Step 1 — [RED] Conjured item Quality degrades by two each day

**Test method:**
```java
void conjuredItem_qualityDegradesByTwoEachDay() {
    Item item = new Item("Conjured Mana Cake", 10, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(9);
    assertThat(item.quality).isEqualTo(18);
}
```

**Narrative:** A Conjured item loses value faster than normal items. Each day before the sell-by date, its Quality degrades by 2 (vs. 1 for normal items). This test will fail initially because the production code does not yet recognize Conjured items.

**Action:** Write test, run it, confirm it fails.

Run tests:
```bash
cd Java && ./gradlew test
```

**Commit (after test written):**
```bash
git add Java/src/test/java/com/gildedrose/GildedRoseTest.java
git commit -m "[RED] test: conjured item quality degrades by two each day"
```

---

### Step 2 — [GREEN] Add Conjured item name check and degrade by 2

**Narrative:** Implement the minimal production code to make the test pass. Add a name check for items starting with "Conjured" and apply a -2 quality degradation before the sell-by date.

**Code change (pseudocode):**
```
In updateQuality():
  For each item:
    If item name contains "Conjured":
      Degrade SellIn by 1
      Degrade Quality by 2
      (Continue with other logic or wrap in conditional)
```

**Action:** Modify `GildedRose.updateQuality()` to handle Conjured items with -2 degradation. Keep the change minimal; focus only on making the test pass.

Run tests:
```bash
cd Java && ./gradlew test
```

**Commit (after test passes):**
```bash
git add Java/src/main/java/com/gildedrose/GildedRose.java
git commit -m "[GREEN] feat: conjured items degrade quality by 2 per day"
```

---

### Step 3 — [RED] Conjured item Quality degrades by four after sell-by date

**Test method:**
```java
void conjuredItem_qualityDegradesByFourAfterSellByDate() {
    Item item = new Item("Conjured Mana Cake", 0, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(-1);
    assertThat(item.quality).isEqualTo(16);
}
```

**Narrative:** After the sell-by date, Conjured items degrade even faster: -4 per day. This test will fail because the production code does not yet handle post-sell-by degradation for Conjured items.

**Action:** Write test, run it, confirm it fails.

Run tests:
```bash
cd Java && ./gradlew test
```

**Commit (after test written):**
```bash
git add Java/src/test/java/com/gildedrose/GildedRoseTest.java
git commit -m "[RED] test: conjured item quality degrades by four after sell-by date"
```

---

### Step 4 — [GREEN] Add post-sell-by handling for Conjured items (-4)

**Narrative:** Extend the Conjured item logic to apply -4 quality degradation once the sell-by date has passed (`SellIn < 0`).

**Code change (pseudocode):**
```
In updateQuality():
  For each item:
    If item name contains "Conjured":
      Degrade SellIn by 1
      If SellIn >= 0:
        Degrade Quality by 2
      Else:
        Degrade Quality by 4
      Enforce Quality bounds (C-4: ≥ 0)
```

**Action:** Modify `GildedRose.updateQuality()` to handle post-sell-by Conjured degradation. Run tests.

Run tests:
```bash
cd Java && ./gradlew test
```

**Commit (after test passes):**
```bash
git add Java/src/main/java/com/gildedrose/GildedRose.java
git commit -m "[GREEN] feat: conjured items degrade quality by 4 per day after sell-by"
```

---

### Step 5 — [GREEN] Quality never goes below zero for Conjured items

**Test method:**
```java
void conjuredItem_qualityNeverGoesNegative() {
    Item item = new Item("Conjured Mana Cake", 0, 1);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isAtLeast(0);
}
```

**Narrative:** Even though Conjured items degrade rapidly (-4 per day after sell-by), their Quality is never allowed to go below 0 (C-4).

**Action:** Verify the test passes with the existing bounds-checking logic in `updateQuality()`. If it fails, add a `Math.max(quality, 0)` clamp or equivalent.

Run tests:
```bash
cd Java && ./gradlew test
```

**Commit (if changes made):**
```bash
git add Java/src/main/java/com/gildedrose/GildedRose.java
git commit -m "[GREEN] feat: ensure conjured quality never goes negative"
```

---

## Scope

- **Changes:** Add Conjured item detection and handling in `GildedRose.updateQuality()`.
- **Not Changed:** `Item.java`, logic for Normal, Aged Brie, Sulfuras, or Backstage Pass items.
- **Tests Added:** 5 new tests characterizing Conjured item behaviour.

---

## Verification

```bash
cd Java && ./gradlew test
```

All tests (including the existing ones) must pass. Run the text-based approval fixture to confirm end-to-end behaviour:

```bash
cd Java && ./gradlew run --args="2"
```

---

## Next Steps

After F-13 is complete (all tests green), the user may request refactoring. See [docs/refactor/](../refactor/) for code smell guidance. Common refactoring candidates:
- **CS-1:** Extract item-type handlers into separate methods
- **GCS-2:** Use a self-registering updater pattern to reduce duplication
- **CS-5:** Apply substitute algorithm to consolidate quality/sellin logic

The refactoring decision is entirely up to the user — this document focuses on the GREEN phase only.
