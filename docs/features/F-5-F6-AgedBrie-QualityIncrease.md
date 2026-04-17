# Feature: F-5, F-6 — Aged Brie Quality Increase

## Context

Aged Brie is an exceptional item: its Quality *increases* over time instead of decreasing. This models real-world aged cheese, which becomes more valuable as it matures. Aged Brie increases in Quality by 1 per day normally, and by 2 per day once the sell-by date has passed (`SellIn < 0`). Like all items (except Sulfuras), its Quality is capped at 50.

---

## Critical Files

- **Test file (read-write):** `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- **Production file (read-write):** `Java/src/main/java/com/gildedrose/GildedRose.java`
- **Read-only (C-1):** `Java/src/main/java/com/gildedrose/Item.java`

---

## TDD Steps

### Step 1 — [GREEN] Aged Brie Quality increases by one each day

**Test method:**
```java
void agedBrie_qualityIncreasesByOneEachDay() {
    Item item = new Item("Aged Brie", 10, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(9);
    assertThat(item.quality).isEqualTo(21);
}
```

**Narrative:** Unlike normal items, Aged Brie's Quality increases by 1 each day instead of decreasing. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 2 — [GREEN] Aged Brie Quality increases by two per day after sell-by date

**Test method:**
```java
void agedBrie_qualityIncreasesByTwoAfterSellByDate() {
    Item item = new Item("Aged Brie", 0, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(-1);
    assertThat(item.quality).isEqualTo(22);
}
```

**Narrative:** After the sell-by date, Aged Brie increases in Quality by 2 per day. This accelerated maturation reflects that it becomes more valuable as it ages past the nominal sell-by point.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 3 — [GREEN] Aged Brie Quality never exceeds 50

**Test method:**
```java
void agedBrie_qualityNeverExceedsFifty() {
    Item item = new Item("Aged Brie", 10, 50);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isAtMost(50);
}
```

**Narrative:** Even though Aged Brie increases in Quality, it is subject to the quality cap of 50 (C-5, except Sulfuras).

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

## Scope

- **Changes:** None (features already implemented).
- **Not Changed:** `Item.java`, production logic for other item types.
- **Tests Added:** 3 characterization tests.

---

## Verification

```bash
cd Java && ./gradlew test
```

All tests must pass. These tests characterize existing behaviour only.
