# Feature: F-9, F-10, F-11, F-12 — Backstage Pass Quality Increase

## Context

Backstage Passes are tickets to a concert. Their value increases as the concert approaches, modeled as a Quality increase. Unlike normal items (which degrade), passes increase in value each day, with a tiered schedule based on urgency:

- **More than 10 days:** +1 Quality per day (casual interest)
- **10 days or fewer:** +2 Quality per day (growing excitement)
- **5 days or fewer:** +3 Quality per day (urgency peaks)
- **After concert:** Quality drops to 0 (pass expires)

Like all non-legendary items, Quality is capped at 50.

---

## Critical Files

- **Test file (read-write):** `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- **Production file (read-write):** `Java/src/main/java/com/gildedrose/GildedRose.java`
- **Read-only (C-1):** `Java/src/main/java/com/gildedrose/Item.java`

---

## TDD Steps

### Step 1 — [GREEN] Backstage Pass Quality increases by one when SellIn > 10

**Test method:**
```java
void backstagePass_qualityIncreasesByOneWhenSellInAboveTen() {
    Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(14);
    assertThat(item.quality).isEqualTo(21);
}
```

**Narrative:** When more than 10 days remain before the concert, the pass increases in value at a slow rate: +1 per day. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 2 — [GREEN] Backstage Pass Quality increases by two when SellIn ≤ 10

**Test method:**
```java
void backstagePass_qualityIncreasesByTwoWhenSellInTenOrLess() {
    Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(9);
    assertThat(item.quality).isEqualTo(22);
}
```

**Narrative:** When 10 days or fewer remain, excitement picks up and the pass increases by 2 per day. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 3 — [GREEN] Backstage Pass Quality increases by three when SellIn ≤ 5

**Test method:**
```java
void backstagePass_qualityIncreasesByThreeWhenSellInFiveOrLess() {
    Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(4);
    assertThat(item.quality).isEqualTo(23);
}
```

**Narrative:** When 5 days or fewer remain, urgency peaks and the pass increases by 3 per day. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 4 — [GREEN] Backstage Pass Quality drops to zero after concert

**Test method:**
```java
void backstagePass_qualityDropsToZeroAfterConcert() {
    Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(-1);
    assertThat(item.quality).isEqualTo(0);
}
```

**Narrative:** Once the concert has occurred (`SellIn < 0`), the pass becomes worthless and its Quality drops to 0 immediately. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 5 — [GREEN] Backstage Pass Quality never exceeds 50

**Test method:**
```java
void backstagePass_qualityNeverExceedsFifty() {
    Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isAtMost(50);
}
```

**Narrative:** Even though passes increase rapidly as the concert approaches, their Quality is capped at 50 (C-5).

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

## Scope

- **Changes:** None (features already implemented).
- **Not Changed:** `Item.java`, production logic for other item types.
- **Tests Added:** 5 characterization tests.

---

## Verification

```bash
cd Java && ./gradlew test
```

All tests must pass. These tests characterize existing behaviour only.
