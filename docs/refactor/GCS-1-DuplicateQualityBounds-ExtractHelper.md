# Plan: Refactor GCS-1 — Duplicate Quality Bounds Enforcement (Extract Helper / Introduce Constant)

## Context

The quality ceiling (`50`) and floor (`0`) are business rules that recur across every `*Updater` class:

- `DefaultItemUpdater`: `quality > 0` on lines 6 and 9
- `AgedBrieUpdater`: `quality < 50` on lines 6 and 9
- `BackstagePassUpdater`: `quality < 50` on lines 10, 13, and 16

The literal `50` appears seven times across the strategy layer with no shared constant. A change to the quality ceiling (e.g. a new item category with a different cap) would require editing every class independently.

## Status: Open

No action taken. All three updater classes independently enforce quality bounds.

## Approach

### Step 1 — Introduce shared constants (micro-step, safe)

Extract `MIN_QUALITY = 0` and `MAX_QUALITY = 50` into a shared location. Options:

- **Option A:** Add them to `ItemUpdater` as `static final int` fields (interface constants, visible to all implementors).
- **Option B:** Create a `QualityBounds` utility class (avoids polluting the interface).

Option A is simpler given the small codebase. Option B is cleaner if the interface grows.

Replace all raw `50` and `0` quality literals in the three updater classes with the named constants.

### Step 2 — Extract helper methods (optional, follow-up)

If Step 1 still leaves repeated guard patterns, extract `incrementQuality(Item)` and `decrementQuality(Item)` as default or static helpers on `ItemUpdater`. Each helper enforces the bound internally, eliminating the `if (item.quality < MAX_QUALITY)` guards at call sites.

The ideal location for these is `Item` itself (moving enforcement to the data owner) — but that is **blocked by C-1**.

## Critical Files

- [DefaultItemUpdater.java](../../Java/src/main/java/com/gildedrose/DefaultItemUpdater.java)
- [AgedBrieUpdater.java](../../Java/src/main/java/com/gildedrose/AgedBrieUpdater.java)
- [BackstagePassUpdater.java](../../Java/src/main/java/com/gildedrose/BackstagePassUpdater.java)
- [ItemUpdater.java](../../Java/src/main/java/com/gildedrose/ItemUpdater.java) — if constants are added here

## Verification

Run `./gradlew test` after each micro-step. No test changes required — behaviour is unchanged.
