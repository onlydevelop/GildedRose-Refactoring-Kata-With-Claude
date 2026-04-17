# Plan: Refactor CS-8 — Inconsistent Abstraction Level (Extract Method)

## Context

The original `updateQuality()` interleaved two distinct phases across the loop body:

1. **Pre-expiry phase** — quality adjustments made before `sellIn` was decremented (lines 18–41)
2. **`sellIn` decrement** — buried in the middle of the loop (lines 43–45)
3. **Post-expiry phase** — quality re-adjustments made after decrement (lines 47–67)

These phases were not delineated: the reader had to track which half of the loop they were in to understand whether `sellIn` had already been decremented. Pre-expiry and post-expiry logic for the same item type were separated by the decrement and interleaved with other item types' logic.

The refactoring pattern is **Extract Method** — move the decrement to a consistent position so each item's update logic is handled as a single coherent unit.

## Status: Resolved via CS-1 and CS-3

- **CS-1 Step 5** restructured the loop to place `item.sellIn--` immediately after the Sulfuras guard, before the item-type dispatch. Each extracted private method could then see the final `sellIn` value and own both its pre- and post-expiry logic internally.

- **CS-3 Step 1** reinforced this by consolidating the two separate dispatch blocks (pre- and post-expiry) into a single dispatch. Steps 2–4 absorbed all post-expiry logic into the extracted methods, ensuring each method handled its full update lifecycle without the caller splitting it across two sites.

The current `updateQuality()` (post CS-7) does exactly one thing per item: decrement `sellIn` (for non-Sulfuras), then delegate to a strategy that owns all quality logic:

```java
public void updateQuality() {
    for (int i = 0; i < items.length; i++) {
        Item item = items[i];
        if (!item.name.equals(SULFURAS)) {
            item.sellIn = item.sellIn - 1;
        }
        updaters.getOrDefault(item.name, defaultUpdater).update(item);
    }
}
```

No further change needed.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — read for verification only
- No modifications required

---

## Verification

```bash
cd Java && ./gradlew test      # confirm tests still green (no change expected)
```
