# Feature: F-7, F-8 — Sulfuras Legendary Item

## Context

Sulfuras is a legendary sword that defies the normal rules of inventory degradation. As a legendary item, it never changes: `SellIn` is constant (the sell-by date never approaches) and `Quality` is always 80. Sulfuras is an exception to constraint C-5 (quality cap of 50) because its fixed quality of 80 represents its immutable legendary status. This item requires special handling in the update logic to skip all degradation and quality-cap checks.

---

## Critical Files

- **Test file (read-write):** `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- **Production file (read-write):** `Java/src/main/java/com/gildedrose/GildedRose.java`
- **Read-only (C-1):** `Java/src/main/java/com/gildedrose/Item.java`

---

## TDD Steps

### Step 1 — [GREEN] Sulfuras SellIn never changes

**Test method:**
```java
void sulfuras_sellInNeverChanges() {
    Item item = new Item("Sulfuras, Hand of Ragnaros", 5, 80);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.sellIn).isEqualTo(5);
}
```

**Narrative:** Sulfuras is a legendary item; its sell-by date is frozen. Each day, its `SellIn` value remains unchanged. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

### Step 2 — [GREEN] Sulfuras Quality is always 80

**Test method:**
```java
void sulfuras_qualityIsAlways80() {
    Item item = new Item("Sulfuras, Hand of Ragnaros", 5, 80);
    GildedRose app = new GildedRose(new Item[] { item });
    app.updateQuality();
    assertThat(item.quality).isEqualTo(80);
}
```

**Narrative:** Sulfuras' Quality is immutable and always 80. This is an exception to the normal quality cap of 50; a legendary item's power does not diminish. The production code already implements this.

**Action:** Verify the test passes with existing code.

Run tests:
```bash
cd Java && ./gradlew test
```

---

## Scope

- **Changes:** None (features already implemented).
- **Not Changed:** `Item.java`, production logic for other item types.
- **Tests Added:** 2 characterization tests.

---

## Verification

```bash
cd Java && ./gradlew test
```

All tests must pass. These tests characterize existing behaviour only.

---

## Notes

Sulfuras is identified by name (`item.name.contains("Sulfuras")` or exact match). The production code checks for this string to apply the no-op update logic.
