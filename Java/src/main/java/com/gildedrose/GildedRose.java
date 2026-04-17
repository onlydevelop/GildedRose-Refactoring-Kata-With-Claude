package com.gildedrose;

class GildedRose {
    static final String AGED_BRIE = "Aged Brie";
    static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";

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
