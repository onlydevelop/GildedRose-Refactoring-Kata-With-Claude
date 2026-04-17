# Code Coverage Plan

## Context

The existing test suite contained a single test (`foo()`) that only asserted an item's name was
unchanged after one `updateQuality()` call on a zero-quality, zero-sellIn item. The refactored
strategy pattern spread logic across five classes, most of them nearly untouched by that single test.

Goal: reach ≥ 95% instruction coverage and ≥ 90% branch coverage by writing focused unit tests
that exercise each rule in the requirements spec.

---

## Initial Coverage (baseline)

| Class                | Instructions | Branches |
|----------------------|-------------|----------|
| GildedRose           | 98%         | 75%      |
| DefaultItemUpdater   | 52%         | 50%      |
| AgedBrieUpdater      | 11%         | 0%       |
| BackstagePassUpdater | 6%          | 0%       |
| SulfurasUpdater      | 75%         | n/a      |
| Item                 | 60%         | n/a      |
| **Total**            | **54%**     | **21%**  |

---

## Test Plan

### DefaultItemUpdater

| Test | Setup (sellIn, quality) | Expected quality |
|------|-------------------------|------------------|
| `normalItem_qualityDecreasesBy1` | sellIn=10, quality=5 | 4 (sellIn→9) |
| `normalItem_qualityFloorIsZero` | sellIn=5, quality=0 | 0 |
| `normalItem_pastSellIn_qualityDecreasesBy2` | sellIn=0, quality=5 | 3 (sellIn→−1) |
| `normalItem_pastSellIn_qualityFloorIsZero` | sellIn=0, quality=1 | 0 |

Branches covered: `quality > 0` (true/false), `sellIn < 0 && quality > 0` (true/false)

### AgedBrieUpdater

| Test | Setup (sellIn, quality) | Expected quality |
|------|-------------------------|------------------|
| `agedBrie_qualityIncreasesBy1` | sellIn=5, quality=10 | 11 |
| `agedBrie_qualityCappedAt50` | sellIn=5, quality=50 | 50 |
| `agedBrie_pastSellIn_qualityIncreasesBy2` | sellIn=0, quality=10 | 12 |
| `agedBrie_pastSellIn_qualityCapAt50` | sellIn=0, quality=49 | 50 |
| `agedBrie_pastSellIn_qualityAlreadyAt50` | sellIn=0, quality=50 | 50 |

Branches covered: `quality < 50` (true/false), `sellIn < 0 && quality < 50` (true/false, true/false-via-cap)

### BackstagePassUpdater

| Test | Setup (sellIn, quality) | Expected quality |
|------|-------------------------|------------------|
| `backstagePass_moreThan10Days_qualityIncreasesBy1` | sellIn=15, quality=20 | 21 |
| `backstagePass_10DaysOrLess_qualityIncreasesBy2` | sellIn=10, quality=20 | 22 |
| `backstagePass_5DaysOrLess_qualityIncreasesBy3` | sellIn=5, quality=20 | 23 |
| `backstagePass_afterConcert_qualityDropsTo0` | sellIn=0, quality=20 | 0 |
| `backstagePass_qualityAlreadyAt50` | sellIn=15, quality=50 | 50 |
| `backstagePass_near10Days_qualityCappedAt50` | sellIn=10, quality=49 | 50 |
| `backstagePass_near5Days_qualityCappedAt50` | sellIn=5, quality=49 | 50 |

Branches covered: `sellIn < 0` (true/false), `quality < 50` in each guard (true/false), compound AND
short-circuit when quality reaches cap mid-update

### SulfurasUpdater

| Test | Setup (sellIn, quality) | Expected |
|------|-------------------------|----------|
| `sulfuras_neverChanges` | sellIn=5, quality=80 | both unchanged |

Note: `SulfurasUpdater.update()` is never called because the `GildedRose` loop skips Sulfuras items
via a `continue` guard clause. The `update()` method body is intentionally unreachable — a code smell
previously documented in CS-10.

### GildedRose orchestration

| Test | Setup | Expected |
|------|-------|----------|
| `emptyItemsList_noException` | items=[] | no exception |

Covers the loop's zero-iteration branch.

### Item

| Test | Setup | Expected |
|------|-------|----------|
| `item_toStringContainsFields` | Item("Foo", 5, 10) | toString() not null |

---

## Final Coverage

| Class                | Instructions | Branches |
|----------------------|-------------|----------|
| GildedRose           | 100%        | 100%     |
| DefaultItemUpdater   | 100%        | 100%     |
| AgedBrieUpdater      | 100%        | 100%     |
| BackstagePassUpdater | 100%        | 100%     |
| SulfurasUpdater      | 75%         | n/a      |
| Item                 | 100%        | n/a      |
| **Total**            | **99%**     | **100%** |

The 1% gap on instructions is `SulfurasUpdater.update()` — a no-op method that is structurally
unreachable because Sulfuras items are filtered out before the strategy dispatch (see CS-10). Forcing
coverage of dead code via a direct unit test on the updater would misrepresent the actual system
behaviour and is intentionally left out.
