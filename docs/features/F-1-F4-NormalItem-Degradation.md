# Feature: F-1, F-2, F-3, F-4 — Normal Item Degradation

## Context

Every item in the Gilded Rose has two numeric properties: `SellIn` (days left to sell) and `Quality` (worth). Normal items (those without a special name like "Aged Brie" or "Sulfuras") degrade in Quality each day: -1 per day normally, and -2 per day once the sell-by date has passed (`SellIn < 0`). This is the baseline behaviour against which all other item types are compared.

---

## Critical Files

- **Test file (read-write):** `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- **Production file (read-write):** `Java/src/main/java/com/gildedrose/GildedRose.java`
- **Read-only (C-1):** `Java/src/main/java/com/gildedrose/Item.java`

---

## TDD Steps

### Step 1 — [GREEN] Normal item Quality and SellIn decrease by one each day

**Test method:**
```java
void normalItem_qualityAndSellInDecreaseByOneEachDay() {
    Item item = new Item("Normal Item", 10, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(9);
    assertThat(item.quality).isEqualTo(19);
}
```

**Narrative:** This test verifies the foundational behaviour: both `SellIn` and `Quality` decrease by 1 each day for normal items. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 2 — [GREEN] Normal item Quality degrades twice as fast after sell-by date

**Test method:**
```java
void normalItem_qualityDegradesTwiceAsFastAfterSellByDate() {
    Item item = new Item("Normal Item", 0, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(-1);
    assertThat(item.quality).isEqualTo(18);
}
```

**Narrative:** Once the sell-by date has passed (`SellIn < 0`), Quality degrades by 2 per day instead of 1. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 3 — [GREEN] Quality never goes below zero

**Test method:**
```java
void normalItem_qualityNeverGoesNegative() {
    Item item = new Item("Normal Item", 0, 1);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isAtLeast(0);
}
```

**Narrative:** Quality is never negative (C-4). Even if the item would degrade below 0, it is clamped to 0.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 4 — [GREEN] Quality never exceeds 50

**Test method:**
```java
void normalItem_qualityNeverExceedsFifty() {
    Item item = new Item("Normal Item", 10, 50);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isAtMost(50);
}
```

**Narrative:** Quality is capped at 50 for normal items (C-5). This test confirms that normal items never exceed this cap.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

## Scope

- **Changes:** None (features already implemented).
- **Not Changed:** `Item.java`, production logic for other item types.
- **Tests Added:** 4 characterization tests.

---

## Verification

```bash
cd Java && ./gradlew test
```

All tests must pass. These tests characterize existing behaviour only.
