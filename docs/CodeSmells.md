# Code Smells in `updateQuality()`

Analysis of [GildedRose.java](../Java/src/main/java/com/gildedrose/GildedRose.java) — `updateQuality()` method.

---

## Summary Table

| # | Code Smell | Description | Priority | Refactoring Pattern |
|---|---|---|---|---|
| 1 | Long Method | `updateQuality()` handles all item types in a single 50-line method with no delegation | High | Extract Method |
| 2 | Magic Strings | Item types are identified by raw string literals (`"Aged Brie"`, `"Sulfuras, Hand of Ragnaros"`, `"Backstage passes to a TAFKAL80ETC concert"`) repeated across the method | High | Replace Magic Literal with Constant |
| 3 | Deeply Nested Conditionals | Logic reaches 5 levels of nesting, making the control flow extremely hard to follow | High | Replace Nested Conditional with Guard Clauses |
| 4 | Duplicate Conditional Logic | The Sulfuras exclusion check (`!name.equals("Sulfuras...")`) appears three times independently (lines 15, 39, 47) | High | Consolidate Duplicate Conditional Fragments |
| 5 | Oddball Solution | `items[i].quality = items[i].quality - items[i].quality` (line 52) is an obfuscated way to write `quality = 0` | Medium | Substitute Algorithm |
| 6 | Repeated Array Access | `items[i]` is dereferenced on almost every line instead of being assigned to a local variable once per iteration | Medium | Introduce Explaining Variable |
| 7 | Primitive Obsession | Item behaviour is entirely governed by its `name` string. There is no type abstraction to represent different item categories | Medium | Replace Type Code with Strategy / Replace Conditional with Polymorphism |
| 8 | Inconsistent Abstraction Level | Pre-expiry and post-expiry quality updates are interleaved with the `sellIn` decrement rather than being clearly separated into distinct phases | Medium | Extract Method |
| 9 | Missing Guard Clause for Legendary Item | Sulfuras is excluded from all mutations by negative conditionals scattered throughout, rather than a single early return | Low | Replace Nested Conditional with Guard Clauses |
| 10 | Feature Envy | `updateQuality()` directly manipulates `Item`'s fields on every line instead of asking `Item` to manage its own state | Low | Move Method |

---

## Detail

### CS-1: Long Method
`updateQuality()` is responsible for computing the new state of every item category. All branching, all quality arithmetic, and all sellIn updates live in one block. Each category should be handled by its own extracted method.

### CS-2: Magic Strings
`"Aged Brie"`, `"Sulfuras, Hand of Ragnaros"`, and `"Backstage passes to a TAFKAL80ETC concert"` each appear multiple times. A typo in any occurrence silently introduces a bug. These should be named constants.

### CS-3: Deeply Nested Conditionals
The backstage-pass branch reaches nesting depth 5 (loop → else → if-quality → if-name → if-sellIn). Each additional level multiplies the mental overhead of understanding the code path.

### CS-4: Duplicate Conditional Logic
The Sulfuras guard is independently re-checked at lines 15, 39, and 47. A single structural decision (skip legendary items early) should replace all three occurrences.

### CS-5: Oddball Solution
`items[i].quality = items[i].quality - items[i].quality` (line 52) produces 0 but requires the reader to work it out. It should be `items[i].quality = 0`.

### CS-6: Repeated Array Access
`items[i]` is repeated ~25 times. Assigning `Item item = items[i]` at the top of the loop body eliminates the noise and makes each statement readable.

### CS-7: Primitive Obsession
All item-specific behaviour is encoded as string comparisons against `name`. Introducing a type abstraction (an interface or strategy per item category) would let each type own its update rule.

### CS-8: Inconsistent Abstraction Level
The first half of the loop body updates quality before decrementing `sellIn`; the second half re-adjusts quality after. The two phases are not clearly delineated, making the overall algorithm hard to reason about.

### CS-9: Missing Guard Clause for Legendary Item
Instead of `if (isSulfuras) return;` at the top of the item update, the Sulfuras exclusion is woven into three separate negative conditions. A single guard clause would eliminate all three.

### CS-10: Feature Envy
`updateQuality()` reaches into `Item`'s fields directly for every arithmetic operation. The logic belongs closer to the data it manipulates, either on `Item` itself or on a per-type strategy.
