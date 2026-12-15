# Telegram Android upstream integration

## Decision

MOGGRAM is an independent, clearly unofficial Telegram client based on the public Telegram Android source. The existing Compose prototype is a temporary shell and must not be presented as a working messenger.

Fork maintained for MOGGRAM: https://github.com/kam1ama/Telegram-Android

Original fork parent: https://github.com/TelegramMessenger/Telegram-Android

The fork is a separate repository under the MOGGRAM owner's account. The selected pinned commit is verified to exist in the fork.

## Imported source

- Git submodule path: `telegram-upstream`
- MOGGRAM fork repository: `https://github.com/kam1ama/Telegram-Android.git`
- Original source lineage: `TelegramMessenger/Telegram-Android`
- Pinned upstream revision: `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7`
- The submodule is pinned to a specific commit, not a moving branch.
- CI checks out the submodule recursively so upstream nested dependencies are included.

## Important project constraints

- Review and preserve the upstream GPL-2.0 license, copyright notices, and attribution.
- If distributing a derivative build, publish the corresponding source and comply with GPL-2.0 obligations.
- Use MOGGRAM branding and original visual assets. Do not use Telegram's standard logo or imply that MOGGRAM is the official Telegram app.
- Use a separate Telegram API ID and API hash for this client. Never commit credentials or paste secrets into source files.
- Keep local demo Stars, demo Premium labels, and demo gifts clearly marked as local-only. They must never claim to modify Telegram server balances, subscriptions, purchases, or entitlements.
- Treat account data and message content as sensitive. Do not add analytics or logging that captures message contents, login codes, passwords, or session secrets.

## Upstream build environment

The upstream Docker build using the MOGGRAM-owned fork, pinned revision, and recursive Git submodule checkout completed successfully in GitHub Actions run `49154773104` on 2026-12-13. The workflow verifies the exact pinned commit before building. It produced two upstream APK artifacts (Huawei and standalone); these are not yet MOGGRAM-branded builds. The upstream build environment currently specifies Android SDK 36, NDK 27.2.12479018, JDK 17, Gradle 8.13, and CMake 3.22.1 in its Docker build. Re-check the files at the pinned revision before changing these requirements.

The upstream project also documents Firebase configuration for push notifications, a project-specific `BuildVars.java`, and signing configuration. These must be configured for MOGGRAM rather than reusing production credentials or signing keys.

## Integration sequence

1. [x] Pin and record the upstream commit.
2. [x] Add the complete upstream repository as a Git submodule.
3. [x] Configure recursive submodule checkout in the upstream CI workflow.
4. [x] Verify a clean build using the MOGGRAM-fork submodule workflow (GitHub Actions run `49154773104`).
5. [ ] Apply MOGGRAM application identity, package IDs, app label, and original launcher artwork in a dedicated patch.
6. [ ] Configure MOGGRAM's own API credentials and optional Firebase project through protected build secrets or local ignored configuration.
7. [ ] Build and test login, chat list, one-to-one messaging, groups, channels, media transfer, notifications, and account logout.
8. [ ] Reapply the MOGGRAM visual design incrementally and keep upstream changes reviewable.
9. [ ] Publish the corresponding source and notices with any distributed derivative build.

## Credentials and secrets

Required before a real Telegram login can be tested:
- MOGGRAM's own `api_id` and `api_hash`, obtained by the project owner through Telegram's developer process.
- Firebase configuration if push notifications are to be enabled.
- A release signing key only when preparing a distributable release.

Never place any of these values in a public commit. Use GitHub Actions secrets or local untracked configuration. Do not send API hashes, signing passwords, login codes, or private keys in chat.

## Current status

The pinned Telegram source is present in the repository as a Git submodule, now configured to use the MOGGRAM-owned fork `kam1ama/Telegram-Android`. The pinned commit `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7` was verified to exist in that fork. The recursive CI build has succeeded against the previous source URL; a new run is required to verify the MOGGRAM fork URL. This verifies the upstream build foundation only; it is not yet a MOGGRAM-branded Telegram client. The separate Compose APK still does not authenticate with Telegram or send and receive messages. The next code change must inspect the pinned upstream Gradle, manifest, and build-configuration files before creating a small, reviewable MOGGRAM branding patch.
