# Plan: Refactor GCS-4 — Inappropriate Intimacy (Encapsulate Field)

## Context

Every `ItemUpdater` implementation accesses `Item`'s state as raw public fields:

```java
item.quality = item.quality + 1;   // AgedBrieUpdater, BackstagePassUpdater
item.quality = item.quality - 1;   // DefaultItemUpdater
item.sellIn < 0                    // read in every updater
```

`Item` offers no encapsulation: all three fields (`name`, `sellIn`, `quality`) are `public`. The strategies are tightly coupled to `Item`'s internal representation. Renaming any field, restricting access, or adding validation would cascade changes to all four strategy files simultaneously.

This is the global manifestation of **CS-10 (Feature Envy)**. The per-method smell was partially resolved by extracting strategies from `GildedRose`; the cross-class coupling remains.

## Status: Acknowledged, blocked by constraint C-1

The root fix — adding `incrementQuality()`, `decrementQuality()`, `resetQuality()`, `decrementSellIn()`, and `isPastSellDate()` to `Item` — requires modifying `Item.java`, which is **prohibited by constraint C-1**.

## What the fix would look like (for reference)

```java
// On Item — encapsulates bounds and field access:
void incrementQuality() { if (quality < 50) quality++; }
void decrementQuality() { if (quality > 0) quality--; }
void resetQuality()     { quality = 0; }
void decrementSellIn()  { sellIn--; }
boolean isPastSellDate(){ return sellIn < 0; }
```

Updaters would then read as intent:

```java
// AgedBrieUpdater:
item.incrementQuality();
if (item.isPastSellDate()) item.incrementQuality();
```

This also resolves **GCS-1** (quality bounds enforcement) as a side effect: bounds checks move inside `Item`, eliminating the repeated `< 50` / `> 0` guards in all strategy classes.

## Recommendation

No code change is possible under the current kata constraints. If the kata scope is extended to allow `Item` modification (e.g. to implement the Conjured feature cleanly), this refactoring should be the first step — it resolves both GCS-4 and GCS-1 together.

## Critical Files

- `Java/src/main/java/com/gildedrose/Item.java` — would be the primary change site; off-limits under C-1
- All `*Updater` files — would be simplified as a consequence
