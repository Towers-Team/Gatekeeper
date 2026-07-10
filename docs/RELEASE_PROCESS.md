# Gatekeeper — release process

This process is provisional until the first playable alpha.

## 1. Preconditions

- Target branch is clean and up to date.
- CI passes.
- Relevant manual tests from `TEST_PLAN.md` pass on client and dedicated server.
- No known release-blocker issue remains.
- `CHANGELOG.md`, supported versions and metadata are updated.
- The tested artifact is built by the documented Gradle Wrapper command.

## 2. Versioning

Initial planned version: `0.1.0-alpha`.

Later examples:

- `0.1.0-alpha.2` for an additional public alpha when exact build distinction is required;
- `0.1.0-beta` when feature scope is substantially complete;
- `0.1.0-rc.1` for a release candidate;
- `0.1.0` for the first stable release.

Do not change the version for every development commit.

## 3. Release branch and tag

- Release from the branch corresponding to the Minecraft line.
- Create an annotated tag after the final artifact is verified.
- Recommended tag form: `v0.1.0-alpha+mc1.21.1-neoforge`.
- Do not move an already published tag to different code.

## 4. Artifacts

The release file name should identify mod, loader, Minecraft and mod version, for example:

`gatekeeper-neoforge-1.21.1-0.1.0-alpha.jar`

Publish the same verified artifact to all official distribution platforms rather than rebuilding separately.

## 5. Release notes

Include:

- Minecraft and loader versions;
- Java requirement;
- alpha/beta stability warning;
- major features;
- known limitations;
- breaking datapack changes;
- upgrade notes;
- link to issues and source.

## 6. Post-release

- Verify that the downloaded public artifact matches the tested checksum.
- Create Issues for known regressions.
- Do not hot-replace an existing release file silently; publish a new version.
