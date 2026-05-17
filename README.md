# Gilded Rose Refactoring: Using Claude

This is a forked repo from one of [Emily Bache's](https://github.com/emilybache) famous refactoring kata.

The purpose of this repo is to evaluate and learn on refactoring exercise by Claude. I have cleaned up the directories for all other langugaes but kept Java for my exploration.

## Refactoring Steps

Claude did a good job in step-by-step refactoring. 
See the commit history with specific suffix for RED/GREEN/REFACTOR:
```
* 7519be3 (HEAD -> main) docs: add feature index and TDD implementation plans
* 7318208 [REFACTOR] GLOBAL: replace magic string "Conjured" with CONJURED_PREFIX constant
* 34de7c5 [REFACTOR] LOCAL: extract adjustQuality default method on ItemUpdater
* 730c123 [GREEN] test: F-13 conjured items quality never goes negative
* 87033b0 [RED] test: F-13 conjured item quality degrades by four after sell-by date
* a516d0e [GREEN] feat: F-13 conjured items degrade quality by 2 per day
* ee6d156 [RED] test: F-13 conjured item quality degrades by two each day
* e4e2f5d [RED] test: F-9-F12 characterize backstage passes tiered quality increase
* 999d129 [RED] test: F-7-F8 characterize sulfuras legendary item
* d60e064 [RED] test: F-5-F6 characterize aged brie quality increase
* e867f5d [RED] test: F-1-F4 characterize normal item degradation
* c044542 [REFACTOR] Move Updaters to com.gildedrose.updaters package
* 08ebcf0 [REFACTOR] Extract @Nested updater test classes to separate files
* 99b84c7 [REFACTOR] TS-3 — replace comment-based grouping with @Nested inner classes
* 3021733 [REFACTOR] TS-2 — replace vacuous assertNotNull with meaningful toString assertion
* 7ff7a8e [REFACTOR] TS-1 — remove obscure placeholder test foo()
* d0e03fc [REFACTOR] TS-1..3 — add TestSmell catalog and per-smell refactoring plans
* 598be3b [REFACTOR] GCS-5 — extract ItemUpdaterRegistry class, separate registry from orchestration
* ec62bc4 [REFACTOR] GCS-3 — remove dead SulfurasUpdater class and its registry entry
* 46e44e7 [REFACTOR] GCS-2 — extract buildRegistry() factory method, consolidate item-type registration
* 6ecb657 [REFACTOR] GCS-1 — introduce MAX_QUALITY/MIN_QUALITY constants on ItemUpdater, replace raw 50/0 literals
* 11fb12b [REFACTOR] GCS-1..5 — add GlobalCodeSmells catalog and per-smell refactoring plans
* 767b526 [GREEN] CS-11 — expand test suite from 54% to 99% instruction / 100% branch coverage
* 3e15c6c [REFACTOR] CS-10 — document Feature Envy smell (blocked by constraint C-1)
* c6a8c02 [REFACTOR] CS-9 — restore positive Sulfuras guard clause (continue), remove negative inline check
* 1eb14d0 [REFACTOR] CS-9 — plan doc for Missing Guard Clause (mostly resolved, Option C recommended)
* e666ba4 [REFACTOR] CS-8 — document Inconsistent Abstraction Level smell (resolved via CS-1/CS-3)
* 5381fe4 [REFACTOR] CS-7 Step 6 — wire strategy map in GildedRose, remove private update methods
* edd22de [REFACTOR] CS-7 Steps 3-5 — implement AgedBrieUpdater, BackstagePassUpdater, SulfurasUpdater strategies
* 1e0b119 [REFACTOR] CS-7 Step 2 — implement DefaultItemUpdater strategy
* 3f6a378 [REFACTOR] CS-7 Step 1 — introduce ItemUpdater interface
* 37bba79 [REFACTOR] CS-7 — plan doc for Primitive Obsession (Replace Conditional with Polymorphism)
* 63a6b31 [REFACTOR] CS-6 — document Repeated Array Access smell (resolved via CS-1)
* 8ecb51b [REFACTOR] CS-5 — document Oddball Solution smell (resolved via CS-1)
* 318173d [REFACTOR] CS-4 — document Duplicate Conditional smell (resolved via CS-1/CS-3)
* b516401 [REFACTOR] CS-3 Step 4: absorb post-expiry into updateBackstagePassQuality(), add guard clause
* 7d7567a [REFACTOR] CS-3 Step 3: absorb post-expiry logic into updateAgedBrieQuality()
* 18e7729 [REFACTOR] CS-3 Step 2: absorb post-expiry logic into updateRegularItemQuality()
* 0cbd0ff [REFACTOR] CS-3 Step 1: move sellIn decrement first, consolidate to single dispatch
* d563ef0 Add refactoring plan for CS-3 Nested Conditionals (Guard Clauses)
* ca3dedb [REFACTOR] CS-2 Step 2: replace all magic string literals with named constants
* cd5f110 [REFACTOR] CS-2 Step 1: declare AGED_BRIE, SULFURAS, BACKSTAGE_PASS constants
* 7d848e8 Add refactoring plan for CS-2 Magic Strings (Replace with Constant)
* 2db6b04 [REFACTOR] CS-1 Step 5: simplify updateQuality() with guard clause and clean dispatch
* 541e951 [REFACTOR] CS-1 Step 4: extract updateRegularItemQuality()
* 3b800ad [REFACTOR] CS-1 Step 3: extract updateBackstagePassQuality(), fix CS-5 oddball
* 7231b64 [REFACTOR] CS-1 Step 2: extract updateAgedBrieQuality()
* c37bad9 [REFACTOR] CS-1 Step 1: introduce local item variable in loop
* 19bbb20 Add refactoring plan for CS-1 Long Method (Extract Method)
* 8c1deb0 Move Requirements.md to docs/
* bb8da82 Add docs/CodeSmells.md with analysis of updateQuality()
* 88e1b62 Integrate JaCoCo code coverage
* 7382aef [GREEN] Fix assertion to match actual item name
* 82c9cfc Initial cleanup
* 5401903 A new start
```

## Documentation

The documentation is also well structured.

![docs folder screenshot](docs/docs_screenshot.png)

# ======= Below is the content of original README file ========

# Gilded Rose Refactoring Kata

This Kata was originally created by Terry Hughes (http://twitter.com/TerryHughes). It is already on GitHub [here](https://github.com/NotMyself/GildedRose). See also [Bobby Johnson's description of the kata](http://iamnotmyself.com/2011/02/13/refactor-this-the-gilded-rose-kata/).

I translated the original C# into a few other languages, (with a little help from my friends!), and slightly changed the starting position. This means I've actually done a small amount of refactoring already compared with the original form of the kata, and made it easier to get going with writing tests by giving you one failing unit test to start with. I also added test fixtures for Text-Based approval testing with TextTest (see [the TextTests](https://github.com/emilybache/GildedRose-Refactoring-Kata/tree/master/texttests))

As Bobby Johnson points out in his article ["Why Most Solutions to Gilded Rose Miss The Bigger Picture"](http://iamnotmyself.com/2012/12/07/why-most-solutions-to-gilded-rose-miss-the-bigger-picture), it'll actually give you
better practice at handling a legacy code situation if you do this Kata in the original C#. However, I think this kata
is also really useful for practicing writing good tests using different frameworks and approaches, and the small changes I've made help with that. I think it's also interesting to compare what the refactored code and tests look like in different programming languages.

I use this kata as part of my work as a technical coach. I wrote a lot about the coaching method I use in this book [Technical Agile Coaching with the Samman method](https://leanpub.com/techagilecoach). A while back I wrote this article ["Writing Good Tests for the Gilded Rose Kata"](http://coding-is-like-cooking.info/2013/03/writing-good-tests-for-the-gilded-rose-kata/) about how you could use this kata in a [coding dojo](https://leanpub.com/codingdojohandbook).

## How to use this Kata

The simplest way is to just clone the code and start hacking away improving the design. You'll want to look at the ["Gilded Rose Requirements"](https://github.com/emilybache/GildedRose-Refactoring-Kata/tree/master/GildedRoseRequirements.txt) which explains what the code is for. I strongly advise you that you'll also need some tests if you want to make sure you don't break the code while you refactor.

You could write some unit tests yourself, using the requirements to identify suitable test cases. I've provided a failing unit test in a popular test framework as a starting point for most languages.

Alternatively, use the "Text-Based" tests provided in this repository. (Read more about that in the next section)

Whichever testing approach you choose, the idea of the exercise is to do some deliberate practice, and improve your skills at designing test cases and refactoring. The idea is not to re-write the code from scratch, but rather to practice designing tests, taking small steps, running the tests often, and incrementally improving the design. 

### Gilded Rose Requirements in other languages 

- [English](GildedRoseRequirements.txt)
- [Español](GildedRoseRequirements_es.md)
- [Français](GildedRoseRequirements_fr.md)
- [日本語](GildedRoseRequirements_jp.md)
- [Português](GildedRoseRequirements_pt-BR.md)
- [Русский](GildedRoseRequirements_ru.txt)
- [ไทย](GildedRoseRequirements_th.md)
- [中文](GildedRoseRequirements_zh.txt)
- [한국어](GildedRoseRequirements_kr.md)

## Text-Based Approval Testing

This code comes with comprehensive tests that use this approach. For information about how to run them, see the [texttests README](https://github.com/emilybache/GildedRose-Refactoring-Kata/tree/master/texttests)

## Translating this code

More translations are most welcome! I'm very open for pull requests that translate the starting position into additional languages. 

Please note a translation should ideally include:

- a translation of the production code for 'update_quality' and Item
- one failing unit test complaining that "fixme" != "foo"
- a TextTest fixture, ie a command-line program that runs update_quality on the sample data for the number of days specified.

Please don't write too much code in the starting position or add too many unit tests. The idea with the one failing unit test is to tempt people to work out how to fix it, discover it wasn't that hard, and now they understand what this test is doing they realize they can improve it.  

If your programming language doesn't have an easy way to add a command-line interface, then the TextTest fixture is probably not necessary.

## Better Code Hub

I analysed this repo according to the clean code standards on [Better Code Hub](https://bettercodehub.com) just to get an independent opinion of how bad the code is. Perhaps unsurprisingly, the compliance score is low!

[![BCH compliance](https://bettercodehub.com/edge/badge/emilybache/GildedRose-Refactoring-Kata?branch=master)](https://bettercodehub.com/) 
