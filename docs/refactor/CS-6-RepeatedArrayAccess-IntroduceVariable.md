# Plan: Refactor CS-6 — Repeated Array Access (Introduce Explaining Variable)

## Context

The original `updateQuality()` dereferenced `items[i]` on almost every line — approximately 25 times across the method body. This repeated indexing added noise and made each statement harder to read at a glance.

The refactoring pattern is **Introduce Explaining Variable** — assign `Item item = items[i]` once at the top of the loop body and use `item` throughout.

## Status: Resolved via CS-1

This smell was eliminated during **CS-1 Step 1**, the first micro-step of the Extract Method refactoring:

> Introduce local variable `item` in loop body — replace every `items[i]` inside the loop with a local `Item item = items[i]` declared at the top of the loop.

The current `GildedRose.java` loop body opens with:

```java
Item item = items[i];
```

and uses `item` exclusively from that point on. No further change needed.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — read for verification only
- No modifications required

---

## Verification

```bash
cd Java && ./gradlew test      # confirm tests still green (no change expected)
```
