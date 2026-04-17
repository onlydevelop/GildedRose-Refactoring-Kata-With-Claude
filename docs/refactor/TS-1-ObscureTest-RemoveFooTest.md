# Plan: Refactor TS-1 — Obscure Test (Remove `foo()`)

## Context

`foo()` is the original skeleton test shipped with the kata:

```java
@Test
void foo() {
    Item[] items = new Item[] { new Item("foo", 0, 0) };
    GildedRose app = new GildedRose(items);
    app.updateQuality();
    assertEquals("foo", app.items[0].name);
}
```

It creates an item with `sellIn=0, quality=0`, calls `updateQuality()`, then asserts the name is still `"foo"`. The name field is never mutated by any production code path, so this assertion can never fail. The same state (quality floor at zero, past sell-in) is fully covered by the explicit tests `normalItem_qualityFloorIsZero` and `normalItem_pastSellIn_qualityFloorIsZero`. The test name gives no hint of intent.

This is the **Obscure Test** smell: a test that passes for the wrong reason and communicates nothing.

## Fix

Delete `foo()` entirely (lines 9–15 in `GildedRoseTest.java`).

No replacement test is needed — the covered behaviour already has dedicated tests.

## Critical Files

- [GildedRoseTest.java](../../Java/src/test/java/com/gildedrose/GildedRoseTest.java) — delete lines 9–15

## Verification

Run `./gradlew test`. Test count drops by 1; all remaining tests pass.
