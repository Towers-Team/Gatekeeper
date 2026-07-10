# Gatekeeper — support matrix

| Minecraft | Loader | Java | Branch/module strategy | Status |
|---|---|---:|---|---|
| 1.21.1 | NeoForge | 21 | `main` during MVP | Primary development |
| 1.20.1 | NeoForge | 17 | future `release/1.20.1` | MVP planned after 1.21.1 vertical slice |
| 1.20.1 | Forge | 17 | future loader module or separate evaluated line | Post-MVP, not committed |
| 1.20.1 | Fabric | 17 | future loader module | Post-MVP |
| Later current versions | NeoForge / Forge / Fabric | version-dependent | new primary line plus modules | Future |

## Policy

- `main` follows the current primary development line.
- A `release/<version>` branch exists only while that older Minecraft line is actively maintained.
- Tags and GitHub Releases preserve historical builds after active maintenance ends.
- Loader differences should eventually live in loader modules around shared code, not in a permanent branch for every loader/version combination.
- No compatibility claim is made until the corresponding build and manual test checklist pass.
