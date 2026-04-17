package com.gildedrose.updaters;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AgedBrieUpdaterTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    @Test
    void agedBrie_qualityIncreasesBy1() {
        Item item = runUpdateQuality("Aged Brie", 5, 10);
        assertEquals(11, item.quality);
    }

    @Test
    void agedBrie_qualityCappedAt50() {
        Item item = runUpdateQuality("Aged Brie", 5, 50);
        assertEquals(50, item.quality);
    }

    @Test
    void agedBrie_pastSellIn_qualityIncreasesBy2() {
        Item item = runUpdateQuality("Aged Brie", 0, 10);
        assertEquals(12, item.quality);
    }

    @Test
    void agedBrie_pastSellIn_qualityCapAt50() {
        Item item = runUpdateQuality("Aged Brie", 0, 49);
        assertEquals(50, item.quality);
    }

    @Test
    void agedBrie_pastSellIn_qualityAlreadyAt50() {
        Item item = runUpdateQuality("Aged Brie", 0, 50);
        assertEquals(50, item.quality);
    }
}
