package com.gildedrose;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseTest {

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

    @Nested
    class NormalItemTests {
        @Test
        void normalItem_qualityAndSellInDecreaseByOneEachDay() {
            Item item = new Item("Normal Item", 10, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(9, item.sellIn);
            assertEquals(19, item.quality);
        }

        @Test
        void normalItem_qualityDegradesTwiceAsFastAfterSellByDate() {
            Item item = new Item("Normal Item", 0, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(-1, item.sellIn);
            assertEquals(18, item.quality);
        }

        @Test
        void normalItem_qualityNeverGoesNegative() {
            Item item = new Item("Normal Item", 0, 1);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertTrue(item.quality >= 0);
        }

        @Test
        void normalItem_qualityNeverExceedsFifty() {
            Item item = new Item("Normal Item", 10, 50);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertTrue(item.quality <= 50);
        }
    }

    @Nested
    class AgedBrieTests {
        @Test
        void agedBrie_qualityIncreasesByOneEachDay() {
            Item item = new Item("Aged Brie", 10, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(9, item.sellIn);
            assertEquals(21, item.quality);
        }

        @Test
        void agedBrie_qualityIncreasesByTwoAfterSellByDate() {
            Item item = new Item("Aged Brie", 0, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(-1, item.sellIn);
            assertEquals(22, item.quality);
        }

        @Test
        void agedBrie_qualityNeverExceedsFifty() {
            Item item = new Item("Aged Brie", 10, 50);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertTrue(item.quality <= 50);
        }
    }

    @Nested
    class SulfurasTests {
        @Test
        void sulfuras_sellInNeverChanges() {
            Item item = new Item("Sulfuras, Hand of Ragnaros", 5, 80);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(5, item.sellIn);
        }

        @Test
        void sulfuras_qualityIsAlways80() {
            Item item = new Item("Sulfuras, Hand of Ragnaros", 5, 80);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(80, item.quality);
        }
    }

    @Nested
    class BackstagePassTests {
        @Test
        void backstagePass_qualityIncreasesByOneWhenSellInAboveTen() {
            Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(14, item.sellIn);
            assertEquals(21, item.quality);
        }

        @Test
        void backstagePass_qualityIncreasesByTwoWhenSellInTenOrLess() {
            Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(9, item.sellIn);
            assertEquals(22, item.quality);
        }

        @Test
        void backstagePass_qualityIncreasesByThreeWhenSellInFiveOrLess() {
            Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(4, item.sellIn);
            assertEquals(23, item.quality);
        }

        @Test
        void backstagePass_qualityDropsToZeroAfterConcert() {
            Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(-1, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void backstagePass_qualityNeverExceedsFifty() {
            Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertTrue(item.quality <= 50);
        }
    }

    @Nested
    class ConjuredItemTests {
        @Test
        void conjuredItem_qualityDegradesByTwoEachDay() {
            Item item = new Item("Conjured Mana Cake", 10, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(9, item.sellIn);
            assertEquals(18, item.quality);
        }

        @Test
        void conjuredItem_qualityDegradesByFourAfterSellByDate() {
            Item item = new Item("Conjured Mana Cake", 0, 20);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertEquals(-1, item.sellIn);
            assertEquals(16, item.quality);
        }

        @Test
        void conjuredItem_qualityNeverGoesNegative() {
            Item item = new Item("Conjured Mana Cake", 0, 1);
            GildedRose app = new GildedRose(new Item[]{item});
            app.updateQuality();
            assertTrue(item.quality >= 0);
        }
    }
}
