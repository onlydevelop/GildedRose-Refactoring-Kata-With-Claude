package com.gildedrose.updaters;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BackstagePassUpdaterTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    @Test
    void backstagePass_moreThan10Days_qualityIncreasesBy1() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 15, 20);
        assertEquals(21, item.quality);
    }

    @Test
    void backstagePass_10DaysOrLess_qualityIncreasesBy2() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 10, 20);
        assertEquals(22, item.quality);
    }

    @Test
    void backstagePass_5DaysOrLess_qualityIncreasesBy3() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 5, 20);
        assertEquals(23, item.quality);
    }

    @Test
    void backstagePass_afterConcert_qualityDropsTo0() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 0, 20);
        assertEquals(0, item.quality);
    }

    @Test
    void backstagePass_qualityAlreadyAt50() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 15, 50);
        assertEquals(50, item.quality);
    }

    @Test
    void backstagePass_near10Days_qualityCappedAt50() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 10, 49);
        assertEquals(50, item.quality);
    }

    @Test
    void backstagePass_near5Days_qualityCappedAt50() {
        Item item = runUpdateQuality("Backstage passes to a TAFKAL80ETC concert", 5, 49);
        assertEquals(50, item.quality);
    }
}
