package com.gildedrose.updaters;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DefaultItemUpdaterTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    @Test
    void normalItem_qualityDecreasesBy1() {
        Item item = runUpdateQuality("Normal Item", 10, 5);
        assertEquals(9, item.sellIn);
        assertEquals(4, item.quality);
    }

    @Test
    void normalItem_qualityFloorIsZero() {
        Item item = runUpdateQuality("Normal Item", 5, 0);
        assertEquals(0, item.quality);
    }

    @Test
    void normalItem_pastSellIn_qualityDecreasesBy2() {
        Item item = runUpdateQuality("Normal Item", 0, 5);
        assertEquals(-1, item.sellIn);
        assertEquals(3, item.quality);
    }

    @Test
    void normalItem_pastSellIn_qualityFloorIsZero() {
        Item item = runUpdateQuality("Normal Item", 0, 1);
        assertEquals(0, item.quality);
    }
}
