# Plan: Refactor CS-5 — Oddball Solution (Substitute Algorithm)

## Context

The original `updateQuality()` contained this expression on line 52:

```java
items[i].quality = items[i].quality - items[i].quality;
```

This sets quality to zero but forces the reader to evaluate the subtraction to understand the intent. The correct expression is simply `item.quality = 0`.

The refactoring pattern is **Substitute Algorithm** — replace the opaque expression with an equivalent one whose intent is immediately clear.

## Status: Resolved via CS-1

This smell was fixed opportunistically during **CS-1 Step 3** when extracting `updateBackstagePassQuality()`. The CS-1 plan explicitly noted:

> Replace `item.quality = item.quality - item.quality` with `item.quality = 0` (CS-5 fix, safe substitution).

The current `GildedRose.java` already uses `item.quality = 0`. No further change needed.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — read for verification only
- No modifications required

---

## Verification

```bash
cd Java && ./gradlew test      # confirm tests still green (no change expected)
```
