# Plan: Refactor TS-2 — Vacuous Assertion (Strengthen `item_toStringContainsFields`)

## Context

```java
@Test
void item_toStringContainsFields() {
    assertNotNull(new Item("Foo", 5, 10).toString());
}
```

`Object.toString()` is specified never to return null. The assertion `assertNotNull(toString())` therefore passes for every possible `Item` implementation, including one that returns `""` or `"garbage"`. The test name promises field verification but the body delivers none. This is the **Vacuous Assertion** smell: an assertion that can never fail regardless of the code under test.

## Fix

Replace the body with an assertion that verifies at least one field value appears in the output:

```java
@Test
void item_toStringContainsFields() {
    String s = new Item("Foo", 5, 10).toString();
    assertTrue(s.contains("Foo"));
}
```

This fails if `Item.toString()` omits the name, making the test meaningful.

## Critical Files

- [GildedRoseTest.java](../../Java/src/test/java/com/gildedrose/GildedRoseTest.java) — lines 145–148

## Verification

Run `./gradlew test`. All tests pass (the assertion now verifies real behaviour).
