# Feature Documentation

This directory contains TDD implementation plans for each feature in the Gilded Rose inventory system. Each feature is characterized by red/green test steps and documented in `docs/features/` alongside detailed refactoring guidance in `docs/refactor/`.

## Constraints

All features must respect these hard constraints:

- **C-1**: The `Item` class must not be modified.
- **C-2**: The `Items` property must not be modified.
- **C-3**: `UpdateQuality` and `Items` may be made static.
- **C-4**: Item Quality is never negative.
- **C-5**: Item Quality never exceeds 50, except for legendary items (Sulfuras: always 80).

---

## Feature Index

| ID | Feature | Item Type | Status | Doc |
|:--:|---------|-----------|--------|-----|
| F-1 | Every item has a SellIn value | All | Implemented | [F-1-F4](features/F-1-F4-NormalItem-Degradation.md) |
| F-2 | Every item has a Quality value | All | Implemented | [F-1-F4](features/F-1-F4-NormalItem-Degradation.md) |
| F-3 | Normal items: -1/-1 per day | Normal | Implemented | [F-1-F4](features/F-1-F4-NormalItem-Degradation.md) |
| F-4 | Normal items: -2 Quality after sell-by | Normal | Implemented | [F-1-F4](features/F-1-F4-NormalItem-Degradation.md) |
| F-5 | Aged Brie: +1 Quality per day | Aged Brie | Implemented | [F-5-F6](features/F-5-F6-AgedBrie-QualityIncrease.md) |
| F-6 | Aged Brie: +2 Quality after sell-by | Aged Brie | Implemented | [F-5-F6](features/F-5-F6-AgedBrie-QualityIncrease.md) |
| F-7 | Sulfuras: SellIn never changes | Sulfuras | Implemented | [F-7-F8](features/F-7-F8-Sulfuras-LegendaryItem.md) |
| F-8 | Sulfuras: Quality always 80 | Sulfuras | Implemented | [F-7-F8](features/F-7-F8-Sulfuras-LegendaryItem.md) |
| F-9 | Backstage Pass: +1 Quality when SellIn > 10 | Backstage Pass | Implemented | [F-9-F12](features/F-9-F12-BackstagePasses-QualityIncrease.md) |
| F-10 | Backstage Pass: +2 Quality when SellIn ≤ 10 | Backstage Pass | Implemented | [F-9-F12](features/F-9-F12-BackstagePasses-QualityIncrease.md) |
| F-11 | Backstage Pass: +3 Quality when SellIn ≤ 5 | Backstage Pass | Implemented | [F-9-F12](features/F-9-F12-BackstagePasses-QualityIncrease.md) |
| F-12 | Backstage Pass: Quality → 0 after concert | Backstage Pass | Implemented | [F-9-F12](features/F-9-F12-BackstagePasses-QualityIncrease.md) |
| F-13 | Conjured: -2/-4 Quality (2× normal) | Conjured | Pending | [F-13](features/F-13-ConjuredItem-DoubleDegradation.md) |

---

## Related Documentation

- [Requirements.md](Requirements.md) — source of truth for all business rules (F-1 through F-13)
- [docs/refactor/](refactor/) — code smells and refactoring guidance
- [docs/features/](features/) — detailed TDD implementation plans per feature
