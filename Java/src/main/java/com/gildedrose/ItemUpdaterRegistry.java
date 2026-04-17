package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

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
