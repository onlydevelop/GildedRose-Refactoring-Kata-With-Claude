package com.gildedrose.updaters;

import com.gildedrose.Item;

class DefaultItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        adjustQuality(item, -1);
        if (item.sellIn < 0) {
            adjustQuality(item, -1);
        }
    }
}
