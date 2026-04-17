# Plan: Refactor CS-4 — Duplicate Conditional Logic (Consolidate Duplicate Conditional Fragments)

## Context

The original `updateQuality()` excluded Sulfuras from all mutations by repeating the same negative conditional three independent times:

| Line | Check |
|---|---|
| 15 | `if (!items[i].name.equals("Sulfuras, Hand of Ragnaros"))` — outer quality/sellIn block |
| 39 | `if (!items[i].name.equals("Sulfuras, Hand of Ragnaros"))` — sellIn decrement |
| 47 | `if (!items[i].name.equals("Sulfuras, Hand of Ragnaros"))` — post-expiry block |

A single structural decision (skip legendary items early) was expressed as three separate guards. Any change to Sulfuras handling required updating all three occurrences consistently.

## Status: Resolved via CS-1 and CS-3

This smell was eliminated as a natural consequence of earlier refactoring steps:

- **CS-1 Step 5** introduced a single Sulfuras guard clause at the top of the loop:
  ```java
  if (item.name.equals(SULFURAS)) {
      continue;
  }
  ```
  This single `continue` replaced all three scattered negative conditionals.

- **CS-2** replaced the repeated string literal with the `SULFURAS` constant, making the guard's intent explicit.

- **CS-3** preserved this structure when consolidating the dispatch logic.

**No further code change is needed.** The current `GildedRose.java` already satisfies the intent of this refactoring.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — read for verification only
- No modifications required

---

## Verification

```bash
cd Java && ./gradlew test      # confirm tests still green (no change expected)
```
