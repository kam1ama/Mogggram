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
- [x] Add a manual CI workflow that clones upstream with recursive submodules and attempts its Docker build (not yet run)
- [ ] Pin an upstream commit and import the complete source tree with submodules
- [ ] Build the unmodified upstream client successfully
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

The current APK is a UI prototype only. It does not yet authenticate with Telegram or send and receive messages. The upstream source has not yet been imported.
