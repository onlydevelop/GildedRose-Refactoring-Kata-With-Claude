# Plan: Refactor CS-7 — Primitive Obsession (Replace Conditional with Polymorphism)

## Context

All item-specific behaviour is currently driven by string comparisons against `item.name` inside `GildedRose`. There is no type abstraction — the item category is encoded as a raw string, and `GildedRose` owns all the update logic via a manual dispatch chain. Adding a new item type (e.g. Conjured) requires editing the dispatch and adding another private method.

The refactoring pattern is **Replace Conditional with Polymorphism** implemented via a **Strategy** per item category. Since `Item.java` is off-limits (constraint C-1), behaviour cannot move onto `Item` itself — an external strategy interface is required.

This is a pure structural refactoring. No behaviour changes. Existing tests must still pass after each step.

---

## Critical Files

- `Java/src/main/java/com/gildedrose/GildedRose.java` — primary file to be modified
- `Java/src/main/java/com/gildedrose/ItemUpdater.java` — new interface to create
- `Java/src/main/java/com/gildedrose/Item.java` — read-only (constraint C-1)
- `Java/src/test/java/com/gildedrose/GildedRoseTest.java` — must stay green

---

## Implementation Steps

### Step 1 — Introduce `ItemUpdater` interface

Create a new file with a single-method interface:

```java
package com.gildedrose;

interface ItemUpdater {
    void update(Item item);
}
```

Run tests (no behaviour change — interface unused).

### Step 2 — Implement `DefaultItemUpdater` (regular items)

```java
package com.gildedrose;

class DefaultItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
        if (item.sellIn < 0 && item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }
}
```

Run tests.

### Step 3 — Implement `AgedBrieUpdater`

```java
package com.gildedrose;

class AgedBrieUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }
}
```

Run tests.

### Step 4 — Implement `BackstagePassUpdater`

```java
package com.gildedrose;

class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn < 0) {
            item.quality = 0;
            return;
        }
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 10 && item.quality < 50) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 5 && item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }
}
```

Run tests.

### Step 5 — Implement `SulfurasUpdater`

```java
package com.gildedrose;

class SulfurasUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        // Sulfuras never changes
    }
}
```

Run tests.

### Step 6 — Wire up a strategy map in `GildedRose` and replace the dispatch

Add a `Map<String, ItemUpdater>` field populated in the constructor, and replace the entire `updateQuality()` loop body with a lookup + delegate:

```java
import java.util.HashMap;
import java.util.Map;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";

    Item[] items;

    private final Map<String, ItemUpdater> updaters;
    private final ItemUpdater defaultUpdater = new DefaultItemUpdater();

    public GildedRose(Item[] items) {
        this.items = items;
        updaters = new HashMap<>();
        updaters.put(AGED_BRIE, new AgedBrieUpdater());
        updaters.put(SULFURAS, new SulfurasUpdater());
        updaters.put(BACKSTAGE_PASS, new BackstagePassUpdater());
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!item.name.equals(SULFURAS)) {
                item.sellIn = item.sellIn - 1;
            }
            updaters.getOrDefault(item.name, defaultUpdater).update(item);
        }
    }
}
```

Delete the three private methods (`updateAgedBrieQuality`, `updateRegularItemQuality`, `updateBackstagePassQuality`) — their logic now lives in the strategy classes.

Run tests.

---

## Scope

- New files: `ItemUpdater.java`, `DefaultItemUpdater.java`, `AgedBrieUpdater.java`, `BackstagePassUpdater.java`, `SulfurasUpdater.java`
- Modified: `GildedRose.java` — add map field, replace loop body, remove private methods
- No changes to `Item.java`

---

## Verification

```bash
cd Java && ./gradlew test      # must stay green after every step
```
