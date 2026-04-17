# Plan: Refactor CS-3 — Deeply Nested Conditionals (Replace Nested Conditional with Guard Clauses)

## Context

The original code had 5 levels of nesting. CS-1 (Extract Method) reduced most of it, but two structural issues remain in the current code:

**Issue A — Duplicated dispatch in `updateQuality()`** (lines 22–28 and 33–40):  
Quality updates are split across two dispatch blocks — one before `sellIn` is decremented (pre-expiry) and one after (post-expiry). The same `if/else if/else` dispatch pattern appears twice, making the loop harder to follow than necessary.

**Issue B — Sequential conditionals in `updateBackstagePassQuality()`** (lines 57–65):  
The three quality increments are expressed as three separate `if` checks rather than a single coherent decision tree with guard clauses. Each check partially re-guards the same quality cap (`< 50`).

The fix consolidates both: decrement `sellIn` first, then dispatch **once** to each item method which owns its full quality logic (handling both pre- and post-expiry internally).

This is a pure structural refactoring. No behaviour changes. Existing tests must still pass.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — only file to be modified
- `Java/src/main/java/com/gildedrose/Item.java` — read-only (constraint C-1)
- `Java/src/test/java/com/gildedrose/GildedRoseTest.java` — must stay green

---

## Implementation Steps

### Step 1 — Move `sellIn` decrement before the dispatch and consolidate to a single dispatch

Restructure `updateQuality()` so that `sellIn` is decremented first, then a single dispatch calls the appropriate method. Each extracted method already receives `item`, so it can check `item.sellIn < 0` itself.

Target loop body:
```java
if (item.name.equals(SULFURAS)) {
    continue;
}
item.sellIn = item.sellIn - 1;
if (item.name.equals(AGED_BRIE)) {
    updateAgedBrieQuality(item);
} else if (item.name.equals(BACKSTAGE_PASS)) {
    updateBackstagePassQuality(item);
} else {
    updateRegularItemQuality(item);
}
```

Run tests.

### Step 2 — Absorb post-expiry logic into `updateRegularItemQuality()`

With `sellIn` already decremented, the method sees the final `sellIn` and can apply the double-degradation rule internally:
```java
private void updateRegularItemQuality(Item item) {
    if (item.quality > 0) {
        item.quality = item.quality - 1;
    }
    if (item.sellIn < 0 && item.quality > 0) {
        item.quality = item.quality - 1;
    }
}
```
Run tests.

### Step 3 — Absorb post-expiry logic into `updateAgedBrieQuality()`

```java
private void updateAgedBrieQuality(Item item) {
    if (item.quality < 50) {
        item.quality = item.quality + 1;
    }
    if (item.sellIn < 0 && item.quality < 50) {
        item.quality = item.quality + 1;
    }
}
```
Run tests.

### Step 4 — Absorb post-expiry logic into `updateBackstagePassQuality()` and apply guard clause

After the concert (`sellIn < 0`) quality drops to 0. Use a guard clause to return early:
```java
private void updateBackstagePassQuality(Item item) {
    if (item.sellIn < 0) {
        item.quality = 0;
        return;
    }
    if (item.quality < 50) {
        item.quality = item.quality + 1;
    }
    if (item.sellIn < 10 && item.quality < 50) {
        item.quality = item.quality + 1;
    }
    if (item.sellIn < 5 && item.quality < 50) {
        item.quality = item.quality + 1;
    }
}
```

> **Note on threshold shift:** The original pre-decrement thresholds were `sellIn < 11` (≤10 days) and `sellIn < 6` (≤5 days). After moving the decrement before the call, the equivalent post-decrement thresholds become `sellIn < 10` and `sellIn < 5`. Verify this against requirements F-10 and F-11.

Run tests.

---

## Scope

- **Local** — changes confined to `GildedRose.java` only
- No new methods or constants

---

## Verification

```bash
cd Java && ./gradlew test      # must stay green after every step
```
