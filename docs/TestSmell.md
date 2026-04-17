# Test Smells in `GildedRoseTest`

Analysis of [GildedRoseTest.java](../Java/src/test/java/com/gildedrose/GildedRoseTest.java).

---

## Summary Table

| # | Test Smell | Description | Priority | Refactoring Pattern |
|---|---|---|---|---|
| TS-1 | Obscure Test | `foo()` is a leftover placeholder that asserts only the item name — behaviour already covered by the DefaultItemUpdater tests | High | Delete Test |
| TS-2 | Vacuous Assertion | `item_toStringContainsFields` calls `assertNotNull(toString())` — `Object.toString()` never returns null, so the assertion proves nothing | Medium | Strengthen Assertion |
| TS-3 | Comment-Based Test Grouping | Six `// SectionName` comments act as structural dividers; JUnit 5 `@Nested` classes give the same structure with IDE and test-runner support | Low | Introduce Nested Test Classes |

---

## Detail

### TS-1: Obscure Test

```java
@Test
void foo() {
    Item[] items = new Item[] { new Item("foo", 0, 0) };
    GildedRose app = new GildedRose(items);
    app.updateQuality();
    assertEquals("foo", app.items[0].name);
}
```

`foo()` is the original kata skeleton test. It constructs an anonymous item with `sellIn=0, quality=0` and asserts only that the name field is unchanged after `updateQuality()`. The name field is never mutated by any code path, so this test exercises nothing meaningful. The same item state (quality floor, past sell-in) is fully covered by `normalItem_qualityFloorIsZero` and `normalItem_pastSellIn_qualityFloorIsZero`. The test name `foo` gives no indication of intent. Delete it.

### TS-2: Vacuous Assertion

```java
@Test
void item_toStringContainsFields() {
    assertNotNull(new Item("Foo", 5, 10).toString());
}
```

`Object.toString()` is specified to never return null, so `assertNotNull` on a `toString()` result can never fail regardless of the implementation. The test name claims to verify that `toString` contains the item's fields, but the assertion does not check the string content at all. Replace with an assertion that actually verifies a field value appears in the output.

### TS-3: Comment-Based Test Grouping

Six inline comments divide the test class into sections:

```java
// DefaultItemUpdater
// AgedBrieUpdater
// BackstagePassUpdater
// SulfurasUpdater
// GildedRose orchestration
// Item
```

Comments are invisible to the test runner and IDEs treat them as noise. JUnit 5 `@Nested` inner classes provide identical logical grouping with the added benefit that test results are reported under the nested class name, collapsed in tree views, and individually runnable. The `runUpdateQuality` helper stays at the outer class level so all nested classes can share it.
