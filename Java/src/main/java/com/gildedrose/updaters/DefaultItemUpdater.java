package com.gildedrose.updaters;

import com.gildedrose.Item;

class DefaultItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.quality > MIN_QUALITY) {
            item.quality = item.quality - 1;
        }
        if (item.sellIn < 0 && item.quality > MIN_QUALITY) {
            item.quality = item.quality - 1;
        }
    }
}
