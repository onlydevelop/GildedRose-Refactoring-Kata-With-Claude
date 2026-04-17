# Plan: Refactor CS-9 — Missing Guard Clause for Legendary Item (Replace Nested Conditional with Guard Clauses)

## Context

The original `updateQuality()` excluded Sulfuras from all mutations via three separate negative conditionals scattered through the method body, rather than a single early return at the top. There was no guard clause — the Sulfuras exclusion had to be re-stated at every point where it mattered.

The refactoring pattern is **Replace Nested Conditional with Guard Clauses** — a single early `continue` at the top of the loop body to skip all processing for Sulfuras.

## Status: Substantially resolved via CS-1 and CS-7

**CS-1 Step 5** introduced a single guard clause that eliminated all three scattered negative conditionals:

```java
if (item.name.equals(SULFURAS)) {
    continue;
}
```

**CS-7** changed the approach: the strategy map routes Sulfuras to `SulfurasUpdater` (a no-op), removing the need for the explicit `continue`. However, the `sellIn` decrement is still guarded with an inline negative conditional:

```java
if (!item.name.equals(SULFURAS)) {
    item.sellIn = item.sellIn - 1;
}
```

This is the only remaining Sulfuras-specific check in `GildedRose`. It exists because `sellIn` decrement is not delegated to the strategies — it is handled by the caller.

### Options

**Option A — Accept current state.** The single inline check is a significant improvement over three scattered negative conditionals. The smell is largely resolved.

**Option B — Move sellIn decrement into each strategy.** Each `ItemUpdater` would receive the item before decrement and be responsible for decrementing (or not) itself. This eliminates the last Sulfuras check from `GildedRose` entirely, but couples the strategies to the decrement responsibility.

**Option C — Restore explicit guard clause.** Re-introduce `continue` for Sulfuras and let the `SulfurasUpdater` remain a registered no-op for safety. The loop body becomes:

```java
Item item = items[i];
if (item.name.equals(SULFURAS)) {
    continue;
}
item.sellIn = item.sellIn - 1;
updaters.getOrDefault(item.name, defaultUpdater).update(item);
```

This makes the Sulfuras exclusion a positive, readable guard at the top, consistent with the original CS-1/CS-3 intent.

## Recommendation

**Option C** is the clearest expression of intent and aligns with the guard clause pattern. It requires a one-line change to `GildedRose.java`.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — one-line change if Option C is chosen

---

## Implementation (Option C)

Replace the negative inline check with a guard clause `continue`:

```java
public void updateQuality() {
    for (int i = 0; i < items.length; i++) {
        Item item = items[i];
        if (item.name.equals(SULFURAS)) {
            continue;
        }
        item.sellIn = item.sellIn - 1;
        updaters.getOrDefault(item.name, defaultUpdater).update(item);
    }
}
```

Run tests.

---

## Verification

```bash
cd Java && ./gradlew test      # must stay green
```
