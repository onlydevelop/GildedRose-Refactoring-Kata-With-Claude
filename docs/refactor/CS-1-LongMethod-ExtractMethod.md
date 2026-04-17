# Plan: Refactor CS-1 — Long Method (Extract Method)

## Context

`updateQuality()` in `GildedRose.java` handles all four item categories (Regular, Aged Brie, Sulfuras, Backstage passes) in a single 50-line method with no delegation. This makes it hard to read, test, and extend. The refactoring pattern is **Extract Method** — one private method per item type, dispatched from a slimmed-down `updateQuality()` loop.

This is a pure structural refactoring. No behaviour changes. Existing tests must still pass after each step.

> **Note:** Current test coverage is very low (one trivial assertion). The extraction is safe by construction — code is moved, not rewritten — but full behavioural verification will require tests to be added in a later step.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — only file to be modified
- `Java/src/main/java/com/gildedrose/Item.java` — read-only (constraint C-1)
- `Java/src/test/java/com/gildedrose/GildedRoseTest.java` — must stay green

---

## Implementation Steps

### Step 1 — Introduce local variable `item` in loop body
Replace every `items[i]` inside the loop with a local `Item item = items[i]` declared at the top of the loop. Run tests.

### Step 2 — Extract `updateAgedBrieQuality(Item item)`
Extract the Aged Brie pre-expiry quality increase (inside the `else` branch, lines 20–21) and its post-expiry increase (lines 54–57) into a single private method. Signature:
```java
private void updateAgedBrieQuality(Item item)
```
The method handles both pre- and post-expiry by reading `item.sellIn` after it has been decremented. Run tests.

### Step 3 — Extract `updateBackstagePassQuality(Item item)`
Extract the backstage pass logic (quality bumps at ≤10 and ≤5 days, drop to 0 after concert) into:
```java
private void updateBackstagePassQuality(Item item)
```
Replace `item.quality = item.quality - item.quality` with `item.quality = 0` (CS-5 fix, safe substitution). Run tests.

### Step 4 — Extract `updateRegularItemQuality(Item item)`
Extract the normal item quality degradation (pre- and post-expiry) into:
```java
private void updateRegularItemQuality(Item item)
```
Run tests.

### Step 5 — Simplify `updateQuality()` loop
With the three helpers in place, replace the nested conditional body with:
- A guard clause `continue` for Sulfuras (eliminating the three scattered Sulfuras checks)
- A dispatch `if/else if/else` to the three extracted methods
- A single `item.sellIn--` (skipped by the Sulfuras guard)

Run tests. Final loop should be ~15 lines.

---

## Scope

- **Local** — changes confined to `GildedRose.java` only
- String literals kept as-is (CS-2 is a separate smell)
- No new abstractions beyond the extracted private methods

---

## Verification

```bash
cd Java && ./gradlew test       # must stay green after every step
cd Java && ./gradlew test jacocoTestReport  # confirm coverage unchanged or improved
```
