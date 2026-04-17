package com.gildedrose;

class AgedBrieUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
        if (item.sellIn < 0 && item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }
}
