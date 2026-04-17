package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];

            if (item.name.equals(SULFURAS)) {
                continue;
            }

            item.sellIn = item.sellIn - 1;

            if (item.name.equals(AGED_BRIE)) {
                updateAgedBrieQuality(item);
            } else if (item.name.equals(BACKSTAGE_PASS)) {
                updateBackstagePassQuality(item);
            } else {
                updateRegularItemQuality(item);
            }
        }
    }

    private void updateAgedBrieQuality(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    private void updateRegularItemQuality(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
        if (item.sellIn < 0 && item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }

    private void updateBackstagePassQuality(Item item) {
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