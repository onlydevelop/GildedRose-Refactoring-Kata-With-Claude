package com.gildedrose;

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
        updaters = buildRegistry();
    }

    private static Map<String, ItemUpdater> buildRegistry() {
        Map<String, ItemUpdater> registry = new HashMap<>();
        registry.put(AGED_BRIE, new AgedBrieUpdater());
        registry.put(SULFURAS, new SulfurasUpdater());
        registry.put(BACKSTAGE_PASS, new BackstagePassUpdater());
        return registry;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (item.name.equals(SULFURAS)) {
                continue;
            }
            item.sellIn = item.sellIn - 1;
            updaters.getOrDefault(item.name, defaultUpdater).update(item);
        }
    }
}
