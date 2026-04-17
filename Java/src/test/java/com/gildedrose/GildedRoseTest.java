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
}
