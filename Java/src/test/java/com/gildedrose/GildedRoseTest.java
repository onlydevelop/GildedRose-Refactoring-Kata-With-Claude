package com.gildedrose;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseTest {

    private Item runUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        new GildedRose(items).updateQuality();
        return items[0];
    }

    @Nested
    class DefaultItemUpdaterTests {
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

    @Nested
    class AgedBrieUpdaterTests {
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

    @Nested
    class BackstagePassUpdaterTests {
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

    @Nested
    class SulfurasUpdaterTests {
        @Test
        void sulfuras_neverChanges() {
            Item item = runUpdateQuality("Sulfuras, Hand of Ragnaros", 5, 80);
            assertEquals(5, item.sellIn);
            assertEquals(80, item.quality);
        }
    }

    @Nested
    class GildedRoseOrchestrationTests {
        @Test
        void emptyItemsList_noException() {
            assertDoesNotThrow(() -> new GildedRose(new Item[]{}).updateQuality());
        }
    }

    @Nested
    class ItemTests {
        @Test
        void item_toStringContainsFields() {
            String s = new Item("Foo", 5, 10).toString();
            assertTrue(s.contains("Foo"));
        }
    }
}
