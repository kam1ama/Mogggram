# Telegram Android upstream integration

## Decision

MOGGRAM will be an independent, clearly unofficial Telegram client based on the public Telegram Android source. The existing Compose prototype is a temporary shell and must not be presented as a working messenger.

Upstream source: https://github.com/DrKLO/Telegram

## Important project constraints

- Review and preserve the upstream GPL-2.0 license, copyright notices, and attribution.
- If distributing a derivative build, publish the corresponding source and comply with GPL-2.0 obligations.
- Use MOGGRAM branding and original visual assets. Do not use Telegram's standard logo or imply that MOGGRAM is the official Telegram app.
- Use a separate Telegram API ID and API hash for this client. Never commit credentials or paste secrets into source files.
- Keep local demo Stars, demo Premium labels, and demo gifts clearly marked as local-only. They must never claim to modify Telegram server balances, subscriptions, purchases, or entitlements.
- Treat account data and message content as sensitive. Do not add analytics or logging that captures message contents, login codes, passwords, or session secrets.

## Upstream build environment

The current upstream build documentation specifies:
- Android Studio 2025.1.4
- Android SDK 36 (platform 36 / build-tools 36.0.0 in the upstream Docker build)
- Android NDK 27.2.12479018
- JDK 17 / the Gradle version pinned by upstream
- A recursive clone with submodules, using the upstream instructions

The upstream project also documents Firebase configuration for push notifications, a project-specific `BuildVars.java`, and signing configuration. These must be configured for MOGGRAM rather than reusing production credentials or signing keys. The upstream Docker build also pins Gradle 8.13 and CMake 3.22.1. Requirements can change, so re-check the upstream README and Dockerfile against the exact commit before pinning it.

## Integration sequence

1. Pin and record the upstream commit used as the MOGGRAM base. The first verified Docker build used upstream commit `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7`; the manual CI workflow is now pinned to this exact revision.
2. Import the complete source tree and all required submodules; do not copy isolated UI classes.
3. Preserve upstream license and notice files.
4. Establish a clean upstream build before making branding changes.
5. Change application identity, package IDs, app label, launcher artwork, and client-specific configuration in a dedicated MOGGRAM patch.
6. Configure MOGGRAM's own API credentials and optional Firebase project through protected build secrets or local ignored configuration.
7. Build and test login, chat list, one-to-one messaging, groups, channels, media transfer, notifications, and account logout.
8. Reapply the MOGGRAM visual design incrementally and keep upstream changes reviewable.
9. Publish the corresponding source and notices with any distributed derivative build.

## Credentials and secrets

Required before a real Telegram login can be tested:
- MOGGRAM's own `api_id` and `api_hash`, obtained by the project owner through Telegram's developer process.
- Firebase configuration if push notifications are to be enabled.
- A release signing key only when preparing a distributable release.

Never place any of these values in a public commit. Use GitHub Actions secrets or local untracked configuration. Do not send API hashes, signing passwords, login codes, or private keys in chat.

## Current status

The repository has not yet imported the upstream source. The existing Compose app is still a prototype. This document is an integration plan, not a claim that Telegram login or messaging already works.
