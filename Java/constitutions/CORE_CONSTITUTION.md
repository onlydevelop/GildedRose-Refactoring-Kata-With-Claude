# CORE CONSTITUTION

## Purpose
Minimal always-loaded ruleset. All extended policies are fetched on-demand.

## Core Rules
- Follow strict TDD: RED → GREEN → PAUSE → REFACTOR (only if approved)
- Smallest possible changes only
- No over-engineering or premature abstraction
- No optimization/patterns unless explicitly requested
- Maintain strict file-scope discipline:
  - RED: test files only
  - GREEN/REFACTOR: production code only

## Commit Discipline
- [RED], [GREEN], [REFACTOR] mandatory
- Atomic, small commits only

## Refactoring Gate
- Never auto-refactor
- Always ask: Local vs Global

## On-Demand Policies
- TDD_POLICY.md
- REFACTORING_POLICY.md
- WORKFLOW_POLICY.md

## Memory Control
- Summarize periodically
- Retain only active context
