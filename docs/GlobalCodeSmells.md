# Global Code Smells

Analysis of the full production codebase: [GildedRose.java](../Java/src/main/java/com/gildedrose/GildedRose.java), [DefaultItemUpdater.java](../Java/src/main/java/com/gildedrose/DefaultItemUpdater.java), [AgedBrieUpdater.java](../Java/src/main/java/com/gildedrose/AgedBrieUpdater.java), [BackstagePassUpdater.java](../Java/src/main/java/com/gildedrose/BackstagePassUpdater.java), [SulfurasUpdater.java](../Java/src/main/java/com/gildedrose/SulfurasUpdater.java), [ItemUpdater.java](../Java/src/main/java/com/gildedrose/ItemUpdater.java).

---

## Summary Table

| # | Code Smell | Description | Priority | Refactoring Pattern |
|---|---|---|---|---|
| GCS-1 | Duplicate Quality Bounds Enforcement | The quality cap (`< 50`) and floor (`> 0`) guards are independently repeated in each `*Updater` class with no shared utility | High | Extract Helper / Introduce Constant |
| GCS-2 | Shotgun Surgery | Adding a new item type requires coordinated edits in two files: new constant + new class + map registration in `GildedRose` | High | Self-Registration / Extract Factory |
| GCS-3 | Dead Code (SulfurasUpdater) | `SulfurasUpdater` is registered in the map but is never invoked — the `continue` guard in `updateQuality()` exits before the map lookup | Medium | Remove Dead Code |
| GCS-4 | Inappropriate Intimacy | All `ItemUpdater` implementations mutate `item.quality` and `item.sellIn` as raw public fields; encapsulating `Item` would cascade changes to every strategy class | Medium | Encapsulate Field (blocked by C-1) |
| GCS-5 | Divergent Change in GildedRose | `GildedRose` changes for two unrelated reasons: orchestration-loop changes and item-type registry changes | Low | Extract Class (ItemUpdaterRegistry) |

---

## Detail

### GCS-1: Duplicate Quality Bounds Enforcement

The quality ceiling (`50`) and floor (`0`) are business rules enforced redundantly across the strategy layer:

- `DefaultItemUpdater`: `quality > 0` checked twice (lines 6, 9)
- `AgedBrieUpdater`: `quality < 50` checked twice (lines 6, 9)
- `BackstagePassUpdater`: `quality < 50` checked three times (lines 10, 13, 16)

The literal `50` appears seven times across the codebase with no shared constant. If the cap changed (e.g. for a new item category), every class would need editing. A shared `MAX_QUALITY` / `MIN_QUALITY` constant — or a helper `clampQuality()` — would centralise the invariant.

Moving enforcement inside `Item` (the cleanest fix) is blocked by **C-1**.

### GCS-2: Shotgun Surgery for New Item Types

Adding "Conjured" items (the kata's stated goal) requires touching two files in three places:

1. Add `static final String CONJURED = "Conjured Mana Cake"` to `GildedRose`
2. Create `ConjuredUpdater implements ItemUpdater`
3. Add `updaters.put(CONJURED, new ConjuredUpdater())` in the `GildedRose` constructor

The type catalogue is fragmented across a constant declaration, a class file, and a constructor call. A self-registration pattern (each updater declares the name it handles) or a factory would let a new type be added by creating one file with no changes to `GildedRose`.

### GCS-3: Dead Code — SulfurasUpdater

`GildedRose.updateQuality()` guards against Sulfuras at line 27:

```java
if (item.name.equals(SULFURAS)) {
    continue;  // exits loop iteration before map lookup
}
```

Control never reaches `updaters.getOrDefault(...).update(item)` for a Sulfuras item. `SulfurasUpdater` is instantiated and registered in the map but its `update()` method is never called — it is dead code.

Two consistent resolutions exist:
- **Option A (simpler):** remove `SulfurasUpdater` and its map entry; the guard clause already handles Sulfuras completely.
- **Option B (uniform):** remove the guard clause, move the `sellIn` decrement inside each updater, and let `SulfurasUpdater` override to be a true no-op — but this is a larger structural change.

### GCS-4: Inappropriate Intimacy

Every `ItemUpdater` implementation reaches directly into `Item`'s public fields:

```java
item.quality = item.quality + 1;   // in AgedBrieUpdater
item.quality = item.quality - 1;   // in DefaultItemUpdater
item.sellIn ...                    // read in every updater
```

`Item` exposes all state as public fields with no encapsulation. Any structural change to `Item` (field rename, type change, access restriction) would propagate to all strategy classes simultaneously. This is the cross-class manifestation of **CS-10 (Feature Envy)**, and the same constraint applies: the root fix requires modifying `Item.java`, which is **blocked by C-1**.

### GCS-5: Divergent Change in GildedRose

`GildedRose` is modified for two independent reasons:

1. **Orchestration changes** — e.g., altering how `sellIn` is decremented, loop structure, or dispatch mechanism → modify `updateQuality()`
2. **Registry changes** — e.g., adding or removing an item type → modify the constructor

Single Responsibility Principle calls for separating these. Extracting an `ItemUpdaterRegistry` class (owning the `HashMap` and its initialisation) would let `GildedRose` focus solely on the update loop. Given the current scale (3 item types, 5 lines of init), the benefit is modest; this is the lowest-priority global smell.
