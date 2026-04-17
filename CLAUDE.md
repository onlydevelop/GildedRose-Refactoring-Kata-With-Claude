# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview

This is a Java-only fork of Emily Bache's Gilded Rose Refactoring Kata, used for deliberate practice in refactoring legacy code under strict TDD discipline. The goal is to refactor the tangled `updateQuality()` method without rewriting it from scratch, then add support for "Conjured" items.

Business rules are defined in [GildedRoseRequirements.txt](GildedRoseRequirements.txt).

## Build & Test Commands

All commands run from the [Java/](Java/) directory.

**Gradle (preferred):**
```bash
cd Java
./gradlew test          # run all tests
./gradlew build         # compile + test
./gradlew clean build   # clean build
```

**Maven:**
```bash
cd Java
mvn test                # run all tests
mvn clean install       # clean + build + test
```

**Text-based approval testing:**
```bash
cd Java
./gradlew run --args="2"   # or: java TexttestFixture [number_of_days]
```

## Architecture

**Production code:**
- [Java/src/main/java/com/gildedrose/GildedRose.java](Java/src/main/java/com/gildedrose/GildedRose.java) — the `updateQuality()` method; this is the primary refactoring target
- [Java/src/main/java/com/gildedrose/Item.java](Java/src/main/java/com/gildedrose/Item.java) — simple POJO with `name`, `sellIn`, `quality` fields; **must not be modified** (kata constraint)

**Tests:**
- [Java/src/test/java/com/gildedrose/GildedRoseTest.java](Java/src/test/java/com/gildedrose/GildedRoseTest.java) — JUnit 5 test file; starts with one intentionally failing test
- [Java/src/test/java/com/gildedrose/TexttestFixture.java](Java/src/test/java/com/gildedrose/TexttestFixture.java) — CLI fixture for text-based approval testing

## Development Policies (Mandatory)

Detailed policies live in [Java/constitutions/](Java/constitutions/). Read them before proceeding. Summary:

### TDD Cycle: RED → GREEN → PAUSE → REFACTOR

- **RED**: Write a failing test. Changes in test files only. Commit with `[RED]` prefix.
- **GREEN**: Make it pass with the minimal implementation. Changes in production code only. Commit with `[GREEN]` prefix.
- **PAUSE**: Stop. Do not refactor without explicit user approval.
- **REFACTOR**: Only after user approves. Production code only, behavior unchanged. Commit with `[REFACTOR]` prefix.

### Key Constraints

- **No auto-refactoring** — always ask: local scope or global scope?
- **Smallest possible change** at each step; no multi-feature commits
- **`Item.java` is off-limits** — never modify it
- **No over-engineering** — no patterns, abstractions, or optimizations unless explicitly requested
- Before any cross-file refactoring, present rationale, impact, and pros/cons and wait for approval

### Refactoring Gate (from REFACTORING_POLICY.md)

1. Only enter REFACTOR after GREEN and with user approval
2. Identify code smells, present a prioritized list, wait for confirmation
3. Make micro-step changes, run tests after each step
