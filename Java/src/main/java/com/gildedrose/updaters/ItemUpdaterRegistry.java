package com.gildedrose.updaters;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import java.util.HashMap;
import java.util.Map;

public class ItemUpdaterRegistry {
    private static final ItemUpdater DEFAULT = new DefaultItemUpdater();
    private static final ItemUpdater CONJURED = new ConjuredItemUpdater();
    private final Map<String, ItemUpdater> map;

    public ItemUpdaterRegistry() {
        map = new HashMap<>();
        map.put(GildedRose.AGED_BRIE, new AgedBrieUpdater());
        map.put(GildedRose.BACKSTAGE_PASS, new BackstagePassUpdater());
    }

    public ItemUpdater forItem(Item item) {
        if (item.name.startsWith(GildedRose.CONJURED_PREFIX)) {
            return CONJURED;
        }
        return map.getOrDefault(item.name, DEFAULT);
    }
}
