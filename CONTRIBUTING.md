# Contributing to Gatekeeper

Gatekeeper is in early development. Contributions should remain narrowly scoped and consistent with the approved MVP.

## Before starting

Read:

- `AGENTS.md`;
- `docs/Gatekeeper_TZ_RU.md`;
- `docs/DECISIONS.md`;
- the relevant section of `docs/TEST_PLAN.md`.

For a new feature or a behavior change, open an Issue before writing a large implementation. Small documentation corrections and clearly isolated bug fixes may be submitted directly.

## Branches

Use a short-lived branch:

- `feature/<name>`;
- `fix/<name>`;
- `docs/<name>`;
- `chore/<name>`.

Do not develop directly in `main` after branch protection is enabled.

## Pull requests

A pull request should:

- solve one coherent task;
- explain user-visible behavior;
- list tests performed;
- identify untested cases;
- avoid unrelated formatting or refactoring;
- update documentation when behavior changes.

## Code and data quality

- Server state must remain authoritative.
- Datapack errors must be reported without crashing the world.
- Inventory and container changes must be reviewed for item loss and duplication.
- A successful build is not a replacement for a dedicated-server test.
- Do not add dependencies without prior discussion.

## Licensing contributions

By submitting code, you agree that it may be distributed under the repository's MIT License. Do not submit third-party assets or code unless their license is compatible and clearly documented.

Official assets remain subject to `LICENSE-ASSETS`.
