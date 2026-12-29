# MOGGRAM roadmap — pre-own-server milestone

MOGGRAM is an unofficial Telegram Android client. Until MOGGRAM operates its own backend, Telegram account data, chats, messages, gifts, and Stars continue to be provided by Telegram's infrastructure. Client-side demo values must never be represented as real Telegram entitlements.

## Phase A — branded Android client
- [x] Maintain a separate MOGGRAM Android repository and app namespace.
- [x] Keep Telegram Android source as a pinned, reviewable submodule.
- [x] Set the app label to MOGGRAM in the base and Russian resources.
- [x] Keep the upstream GPL notices and source lineage.
- [ ] Verify the exact branded APK on a physical Android device (launcher label, icon, login screen, chat list).
- [ ] Replace any remaining user-facing first-party Telegram app-name branding with MOGGRAM where legally and technically appropriate, while retaining accurate references to Telegram as the service/network.
- [ ] Confirm package ID, deep links, notifications, file sharing, and app updates.

## Phase B — complete client experience before MOGGRAM servers
- [ ] Integrate the MOGGRAM visual design into the real Telegram client, not the standalone Compose prototype.
- [ ] Apply a consistent dark/light theme, typography, spacing, navigation, icons, and original MOGGRAM artwork.
- [ ] Add local customization settings: theme, accent, chat list density, message appearance, animations, and haptics.
- [ ] Add a private Creator Panel UI, hidden from normal navigation. Until owner verification exists, privileged actions stay disabled.
- [x] Define the server-side, fail-closed owner authorization contract and audit requirements (implementation remains pending).
- [ ] Keep local demo Stars, Premium labels, and gifts isolated, persistent only on-device, and explicitly labelled DEMO.
- [ ] Add a demo gift collection with original placeholder assets; do not counterfeit real Telegram gifts or alter Telegram balances.
- [ ] Add diagnostics and privacy controls without logging message contents, login codes, or session secrets.

## Phase C — test and release readiness
- [ ] Build debug APK from the exact pinned MOGGRAM fork commit.
- [ ] Test fresh install, login, account switching, chats, groups, channels, media, notifications, permissions, and logout on device.
- [ ] Test offline/error states and migration/update behavior.
- [ ] Verify no API secrets, signing keys, or Firebase private configuration are committed.
- [ ] Prepare release signing and publish required GPL-2.0 corresponding source and notices.

## Current implementation status
- The Creator Panel security contract is documented in `docs/CREATOR_PANEL_SECURITY.md`.
- The current Compose app under `app/` remains a demo shell; it is not the authenticated Telegram client.
- The real Telegram-based APK must be built and tested separately through `telegram-upstream-build.yml`.

## Explicitly deferred until MOGGRAM backend exists
- Owner-only server authorization and audited privileged actions.
- Server-synced MOGGRAM profile, settings, inventory, and demo economy.
- Any MOGGRAM-native Stars, paid gifts, purchases, or premium entitlements.
- Multi-device synchronization of MOGGRAM-only data.

## Important distinction
The Telegram client can connect to Telegram's existing servers before MOGGRAM's own servers exist. The MOGGRAM backend is only needed for MOGGRAM-specific server-side features. No local UI or client-side switch can create real Telegram Stars, Premium, or gift entitlements.
