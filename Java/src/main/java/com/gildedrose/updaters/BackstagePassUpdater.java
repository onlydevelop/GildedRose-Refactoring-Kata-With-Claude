package com.gildedrose.updaters;

import com.gildedrose.Item;

class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn < 0) {
            item.quality = 0;
            return;
        }
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 10 && item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 5 && item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }
}
