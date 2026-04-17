package com.gildedrose.updaters;

import com.gildedrose.Item;

class ConjuredItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        adjustQuality(item, -2);
        if (item.sellIn < 0) {
            adjustQuality(item, -2);
        }
    }
}
