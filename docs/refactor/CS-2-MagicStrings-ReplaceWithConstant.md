# Plan: Refactor CS-2 — Magic Strings (Replace Magic Literal with Constant)

## Context

After the CS-1 Extract Method refactor, the three item-type string literals are now clearly visible as the sole branching keys in `updateQuality()`. Each literal appears multiple times:

| Literal | Occurrences in GildedRose.java |
|---|---|
| `"Sulfuras, Hand of Ragnaros"` | lines 14 |
| `"Aged Brie"` | lines 18, 29 |
| `"Backstage passes to a TAFKAL80ETC concert"` | lines 20, 31 |

A typo in any occurrence silently breaks behaviour with no compiler error. Replacing them with named constants makes intent explicit and lets the compiler catch mistakes.

This is a pure structural refactoring. No behaviour changes. Existing tests must still pass.

---

## Critical File

- `Java/src/main/java/com/gildedrose/GildedRose.java` — only file to be modified
- `Java/src/main/java/com/gildedrose/Item.java` — read-only (constraint C-1)
- `Java/src/test/java/com/gildedrose/GildedRoseTest.java` — must stay green

---

## Implementation Steps

### Step 1 — Declare the three constants in `GildedRose`
Add at the top of the class body:
```java
private static final String AGED_BRIE = "Aged Brie";
private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
```
Run tests (no behaviour change yet — constants unused).

### Step 2 — Replace all string literals with constants
Substitute every occurrence in `updateQuality()` and the extracted private methods:
- `"Sulfuras, Hand of Ragnaros"` → `SULFURAS`
- `"Aged Brie"` → `AGED_BRIE`
- `"Backstage passes to a TAFKAL80ETC concert"` → `BACKSTAGE_PASS`

Run tests.

---

## Scope

- **Local** — changes confined to `GildedRose.java` only
- No new classes or files

---

## Verification

```bash
cd Java && ./gradlew test      # must stay green after every step
```
