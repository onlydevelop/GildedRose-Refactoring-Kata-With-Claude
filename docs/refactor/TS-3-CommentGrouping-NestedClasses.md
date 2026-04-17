# Plan: Refactor TS-3 — Comment-Based Test Grouping (Introduce `@Nested` Classes)

## Context

`GildedRoseTest` uses six inline comments as structural dividers:

```java
// DefaultItemUpdater
// AgedBrieUpdater
// BackstagePassUpdater
// SulfurasUpdater
// GildedRose orchestration
// Item
```

These comments are invisible to the JUnit runner and IDEs. They convey intent to a reader but provide no tooling support: sections cannot be run independently, results are not grouped in the test report, and the structure disappears in tree views. This is the **Comment-Based Test Grouping** smell.

## Fix

Wrap each comment-delimited block in a `@Nested` inner class. The `runUpdateQuality` helper stays at the outer-class level so all nested classes can share it without duplication.

```java
class GildedRoseTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) { ... }

    @Nested
    class DefaultItemUpdaterTests {
        @Test void normalItem_qualityDecreasesBy1() { ... }
        // ...
    }

    @Nested
    class AgedBrieUpdaterTests { ... }

    @Nested
    class BackstagePassUpdaterTests { ... }

    @Nested
    class SulfurasTests { ... }

    @Nested
    class GildedRoseOrchestrationTests { ... }

    @Nested
    class ItemTests { ... }
}
```

All test method bodies remain **identical** — only the structural wrapping changes.

## Critical Files

- [GildedRoseTest.java](../../Java/src/test/java/com/gildedrose/GildedRoseTest.java) — replace comment dividers with `@Nested` class declarations

## Verification

Run `./gradlew test`. Same number of tests pass; results now appear grouped under nested class names in the test report.
