package com.gildedrose.updaters;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SulfurasUpdaterTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    @Test
    void sulfuras_neverChanges() {
        Item item = runUpdateQuality("Sulfuras, Hand of Ragnaros", 5, 80);
        assertEquals(5, item.sellIn);
        assertEquals(80, item.quality);
    }
}
