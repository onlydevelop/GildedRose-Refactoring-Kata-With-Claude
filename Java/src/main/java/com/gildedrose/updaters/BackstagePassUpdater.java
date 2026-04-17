package com.gildedrose.updaters;

import com.gildedrose.Item;

class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn < 0) {
            item.quality = MIN_QUALITY;
            return;
        }
        adjustQuality(item, +1);
        if (item.sellIn < 10) adjustQuality(item, +1);
        if (item.sellIn < 5)  adjustQuality(item, +1);
    }
}
