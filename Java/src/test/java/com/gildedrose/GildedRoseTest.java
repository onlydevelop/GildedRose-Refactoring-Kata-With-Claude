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
}
