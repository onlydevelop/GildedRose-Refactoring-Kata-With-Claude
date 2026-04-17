# Plan: Refactor GCS-2 — Shotgun Surgery (Self-Registration / Extract Factory)

## Context

Adding a new item type currently requires coordinated edits across two files:

1. Add a `static final String` constant to `GildedRose`
2. Create a new `*Updater` class implementing `ItemUpdater`
3. Call `updaters.put(NAME, new *Updater())` in the `GildedRose` constructor

The type catalogue is fragmented. Forgetting any of the three steps silently falls back to `DefaultItemUpdater` with no compile-time or runtime error. The immediate consequence is the unimplemented "Conjured" item type — the kata's stated goal.

## Status: Open (blocks Conjured feature)

No change made. The three-step edit requirement is fully present.

## Approach

### Option A — Minimum viable: add Conjured without restructuring

Add the constant, `ConjuredUpdater` class, and `put()` call using the existing pattern. This satisfies the kata goal without changing the structure. The Shotgun Surgery smell remains but is documented.

### Option B — Self-registration via constructor convention

Each updater declares the item name it handles. `GildedRose` discovers registrations reflectively or via a service list. Eliminates the `put()` call in `GildedRose` but adds complexity inappropriate for a three-type kata.

### Option C — Extract factory method

Move the map initialisation into a `static Map<String, ItemUpdater> buildRegistry()` factory method on `GildedRose` (or a separate `ItemUpdaterRegistry` class — see GCS-5). New type additions are isolated to the factory. Simpler than Option B, compatible with the current structure.

**Recommendation:** Option A for the immediate Conjured feature; Option C if a second new type is added.

## Critical Files

- [GildedRose.java](../../Java/src/main/java/com/gildedrose/GildedRose.java) — constant + `put()` call
- New file: `ConjuredUpdater.java`

## Verification

New tests covering Conjured behaviour must pass. All existing tests must continue to pass. Run `./gradlew test` after each step.
