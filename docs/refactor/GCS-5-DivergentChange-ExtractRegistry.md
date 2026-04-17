# Plan: Refactor GCS-5 — Divergent Change in GildedRose (Extract Class: ItemUpdaterRegistry)

## Context

`GildedRose` currently has two independent reasons to change:

1. **Orchestration** — changes to how `updateQuality()` iterates items, decrements `sellIn`, or dispatches to updaters
2. **Registry** — changes when item types are added or removed (constants + map entries)

Single Responsibility Principle identifies this as **Divergent Change**: one class changing for multiple unrelated reasons. The constructor mixes object-graph wiring with business-type registration:

```java
public GildedRose(Item[] items) {
    this.items = items;
    updaters = new HashMap<>();                           // registry concern
    updaters.put(AGED_BRIE, new AgedBrieUpdater());      // registry concern
    updaters.put(SULFURAS, new SulfurasUpdater());        // registry concern
    updaters.put(BACKSTAGE_PASS, new BackstagePassUpdater()); // registry concern
}
```

## Status: Open (low priority)

No action taken. With three item types, the violation is mild. Priority rises if additional item types are added.

## Approach

Extract the `HashMap` and its initialisation into a `ItemUpdaterRegistry` class:

```java
class ItemUpdaterRegistry {
    private static final ItemUpdater DEFAULT = new DefaultItemUpdater();
    private final Map<String, ItemUpdater> map;

    ItemUpdaterRegistry() {
        map = new HashMap<>();
        map.put(GildedRose.AGED_BRIE, new AgedBrieUpdater());
        map.put(GildedRose.BACKSTAGE_PASS, new BackstagePassUpdater());
    }

    ItemUpdater forItem(Item item) {
        return map.getOrDefault(item.name, DEFAULT);
    }
}
```

`GildedRose` becomes:

```java
public GildedRose(Item[] items) {
    this.items = items;
    registry = new ItemUpdaterRegistry();
}

public void updateQuality() {
    for (Item item : items) {
        if (item.name.equals(SULFURAS)) continue;
        item.sellIn = item.sellIn - 1;
        registry.forItem(item).update(item);
    }
}
```

This also resolves **GCS-3** naturally: `SulfurasUpdater` simply is not registered.

## Prerequisite

Resolve GCS-3 (remove `SulfurasUpdater`) first to avoid carrying dead code into the extracted class.

## Critical Files

- [GildedRose.java](../../Java/src/main/java/com/gildedrose/GildedRose.java) — constructor simplified
- New file: `ItemUpdaterRegistry.java`

## Verification

Run `./gradlew test`. No test changes required — behaviour is unchanged.
