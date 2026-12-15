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
- [x] Apply MOGGRAM application ID, app label, and original launcher artwork in fork PR #1 (merged)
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

The repository pins the MOGGRAM-owned Telegram fork at branding commit `2fb2c47efcf0ef5076f61a338effc153b61225da`. The first branding patch changes the app label, application ID, and standalone launcher icon. GitHub Actions runs `49557965027` and `49557965025` are validating the branded source. Real login and messaging are not yet verified; MOGGRAM's own Telegram API credentials and project-specific Firebase/signing configuration remain outstanding.
