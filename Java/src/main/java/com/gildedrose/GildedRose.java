package com.gildedrose;

import com.gildedrose.updaters.ItemUpdaterRegistry;

public class GildedRose {
    public static final String AGED_BRIE = "Aged Brie";
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    public static final String CONJURED_PREFIX = "Conjured";

    Item[] items;

    private final ItemUpdaterRegistry registry;

    public GildedRose(Item[] items) {
        this.items = items;
        registry = new ItemUpdaterRegistry();
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (item.name.equals(SULFURAS)) {
                continue;
            }
            item.sellIn = item.sellIn - 1;
            registry.forItem(item).update(item);
        }
    }
}
