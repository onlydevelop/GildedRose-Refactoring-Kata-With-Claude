# Gilded Rose Requirements

## Context

The Gilded Rose is a small inn with an inventory management system that updates item quality and sell-by dates daily. The system was originally written by Leeroy and must be extended to support a new category of items (Conjured) without breaking existing behaviour.

---

## Constraints

- **C-1**: The `Item` class must not be modified.
- **C-2**: The `Items` property must not be modified.
- **C-3**: `UpdateQuality` and `Items` may be made static.
- **C-4**: Item Quality is never negative.
- **C-5**: Item Quality never exceeds 50, except for legendary items (see F-5).

---

## Features

### General Inventory Rules

- **F-1**: Every item has a `SellIn` value representing the number of days left to sell it.
- **F-2**: Every item has a `Quality` value representing its worth.
- **F-3**: At the end of each day, both `SellIn` and `Quality` are lowered by 1 for normal items.
- **F-4**: Once the sell-by date has passed (`SellIn < 0`), `Quality` degrades twice as fast.

### Aged Brie

- **F-5**: *Aged Brie* increases in `Quality` by 1 each day instead of decreasing.
- **F-6**: *Aged Brie* `Quality` increases by 2 per day after the sell-by date has passed.

### Sulfuras

- **F-7**: *Sulfuras, Hand of Ragnaros* is a legendary item — its `SellIn` never changes.
- **F-8**: *Sulfuras* `Quality` is always 80 and never alters.

### Backstage Passes

- **F-9**: *Backstage passes to a TAFKAL80ETC concert* increase in `Quality` by 1 per day when `SellIn > 10`.
- **F-10**: `Quality` increases by 2 per day when `SellIn` is 10 days or fewer.
- **F-11**: `Quality` increases by 3 per day when `SellIn` is 5 days or fewer.
- **F-12**: `Quality` drops to 0 after the concert (`SellIn < 0`).

### Conjured Items

- **F-13**: *Conjured* items degrade in `Quality` twice as fast as normal items (2 per day before sell-by, 4 per day after).
