# AUTO RETRIEVAL RULES

## Purpose
Map task intent → policies using tags.

---

## Rules

IF prompt contains:
- "implement", "feature", "code":
    → TDD + FLOW

IF prompt contains:
- "refactor", "improve", "clean":
    → REFACTOR

IF prompt contains:
- "review", "validate":
    → QUALITY

IF prompt contains:
- "long session", "memory", "context":
    → MEMORY

---

## Priority Order
1. CORE (always)
2. Task-specific policies
3. MEMORY (if long session)

---

## Conflict Rule
- Prefer minimal policy set
- Avoid overlapping policies unless necessary
