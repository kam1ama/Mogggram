# MOGGRAM roadmap

## Milestone 0 — prototype shell
- [x] Establish repository and Android project structure
- [x] Add Compose-based Android entry point
- [x] Add local-only demo Stars, Premium label, gifts, and admin controls
- [x] Verify prototype APK build in GitHub Actions

## Milestone 1 — Telegram Android foundation
- [x] Identify the upstream Telegram Android source and review its build requirements
- [x] Document GPL-2.0, attribution, branding, and source-publication constraints
- [x] Document the required API and Firebase configuration
- [x] Pin upstream commit `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7`
- [x] Add the complete upstream repository as a Git submodule, with recursive submodule support
- [x] Create the MOGGRAM-owned fork `kam1ama/Telegram-Android` and point the submodule URL to it
- [x] Add a reproducible CI workflow that builds the pinned upstream source
- [x] Re-run the upstream build through the submodule-based workflow (GitHub Actions run `49128801726`, successful)
- [ ] Apply MOGGRAM application identity and branding
- [ ] Verify Telegram authentication and basic messaging

## Milestone 2 — MOGGRAM experience
- [ ] Replace the temporary Compose shell with the integrated client navigation
- [ ] Apply the Material You / Android-style MOGGRAM design system
- [ ] Add customization settings, themes, animations, and chat appearance controls
- [ ] Integrate the local-only demo sandbox without misrepresenting Telegram entitlements

## Milestone 3 — quality and release
- [ ] Test chats, groups, channels, media, notifications, and logout
- [ ] Add accessibility and localization checks
- [ ] Verify privacy and secure handling of credentials/session data
- [ ] Publish required source and license notices for distributed builds
- [ ] Create a signed release build using project-owned signing credentials

## Current state

The repository contains the pinned Telegram Android source as a Git submodule, and the recursive submodule-based workflow has completed successfully (run `49128801726`). This verifies that CI can check out the pinned upstream source and build its Android packages. The current MOGGRAM APK is still the separate Compose prototype; Telegram login and messaging are not yet integrated into that APK.
