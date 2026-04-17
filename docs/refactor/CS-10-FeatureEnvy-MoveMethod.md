# Plan: Refactor CS-10 — Feature Envy (Move Method)

## Context

The update logic directly manipulates `Item`'s fields (`quality`, `sellIn`) on every line rather than asking `Item` to manage its own state. The data and the behaviour that operates on it live in separate classes. This is the classic **Feature Envy** smell: a method is more interested in another class's data than its own.

The refactoring pattern is **Move Method** — move quality and sellIn update behaviour onto `Item` itself, so callers ask the item to update rather than reaching in and mutating its fields.

## Status: Partially improved, blocked by constraint C-1

**CS-7** moved the manipulation out of `GildedRose` and into dedicated strategy classes (`AgedBrieUpdater`, `BackstagePassUpdater`, etc.). The envy is now localised to those strategy classes rather than scattered across one large method — an improvement in isolation, but the field manipulation remains.

The root fix — adding `incrementQuality()`, `decrementQuality()`, and `resetQuality()` methods to `Item` so strategies ask rather than reach — requires modifying `Item.java`.

**Constraint C-1** prohibits any modification to `Item.java`.

## What the fix would look like (for reference)

If `Item.java` were available, the ideal approach would be:

```java
// On Item:
void incrementQuality() { if (quality < 50) quality++; }
void decrementQuality() { if (quality > 0) quality--; }
void resetQuality()     { quality = 0; }
void decrementSellIn()  { sellIn--; }
boolean isPastSellDate(){ return sellIn < 0; }
```

Each strategy would then read as intent rather than arithmetic:

```java
// AgedBrieUpdater:
item.incrementQuality();
if (item.isPastSellDate()) item.incrementQuality();
```

The quality cap and floor constraints would be enforced inside `Item`, eliminating the repeated `< 50` and `> 0` guards across all strategies.

## Recommendation

No code change is possible under the current kata constraints. This smell is **acknowledged but unresolvable** without lifting constraint C-1. If the kata scope is extended to allow `Item` modification (e.g. for the Conjured feature), revisit this refactoring at that point.

---

## Critical File

- `Java/src/main/java/com/gildedrose/Item.java` — would be modified, but is off-limits (C-1)
- No modifications possible

---

## Verification

N/A — no change to make.
