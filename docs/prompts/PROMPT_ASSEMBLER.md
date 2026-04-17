# PROMPT ASSEMBLER TEMPLATE

## Purpose
Assemble minimal prompt using CORE + selected policies.

---

## Step 1: Always Include
- CORE_CONSTITUTION

---

## Step 2: Select Task Type

| Task Type | Policies |
|----------|---------|
| Feature Development | TDD_POLICY, WORKFLOW_POLICY |
| Refactoring | REFACTORING_POLICY, TDD_POLICY |
| Long Session | MEMORY_STRATEGY |

---

## Step 3: Decision Tree

IF task involves writing/modifying code:
    INCLUDE TDD_POLICY

IF task involves workflow/process:
    INCLUDE WORKFLOW_POLICY

IF task involves improving existing code:
    INCLUDE REFACTORING_POLICY

IF session is long or iterative:
    INCLUDE MEMORY_STRATEGY

---

## Step 4: Assemble Prompt

[CORE_CONSTITUTION]

Task: <Describe task>

Include:
- <Selected Policies>

---

## Step 5: Constraints
- Do NOT include unnecessary policies
- Keep prompt minimal
- Enforce strict rules from included policies
