# Plan: Refactor GCS-3 — Dead Code: SulfurasUpdater (Remove Dead Code)

## Context

`GildedRose.updateQuality()` contains a guard clause at line 27:

```java
if (item.name.equals(SULFURAS)) {
    continue;  // exits the loop iteration entirely
}
item.sellIn = item.sellIn - 1;
updaters.getOrDefault(item.name, defaultUpdater).update(item);
```

The `continue` statement exits the iteration before `updaters.getOrDefault(...).update(item)` is reached. For a Sulfuras item, `SulfurasUpdater.update()` is **never called**.

`SulfurasUpdater` is instantiated in the constructor and stored in the map, but it is dead code. Its existence implies it participates in the update loop; it does not.

## Status: Open

`SulfurasUpdater.java` exists and is registered. Its `update()` method has never been invoked in production.

## Approach

### Option A — Remove SulfurasUpdater (recommended)

The guard clause already provides complete Sulfuras handling (no `sellIn` decrement, no quality change). `SulfurasUpdater` adds no value.

Steps:
1. Delete `SulfurasUpdater.java`
2. Remove `updaters.put(SULFURAS, new SulfurasUpdater())` from the `GildedRose` constructor
3. Run tests — all pass with no changes

This is the minimal, reversible fix. The guard clause remains the single point of Sulfuras logic.

### Option B — Invert: remove the guard clause, delegate to SulfurasUpdater

Move `sellIn` decrement inside each `update()` method. `SulfurasUpdater.update()` becomes a true no-op (handles both sellIn and quality suppression). Remove the guard clause from `updateQuality()`.

This is a larger structural change that affects every updater and requires test verification of the `sellIn` decrement timing for all item types. Not recommended unless the orchestration loop is being restructured for another reason.

## Critical Files

- [GildedRose.java](../../Java/src/main/java/com/gildedrose/GildedRose.java) — remove `put()` call
- [SulfurasUpdater.java](../../Java/src/main/java/com/gildedrose/SulfurasUpdater.java) — delete

## Verification

Run `./gradlew test`. The `sulfuras_neverChanges` test must pass. No test changes required.
