# MOGGRAM

An independent, unofficial Android Telegram client project with MOGGRAM branding and an optional **local-only** customization sandbox.

## Current project status

The current APK is an early Compose prototype. It contains a navigation shell and local demo Stars, demo Premium label, gift collection, and admin controls. It does **not** yet sign in to Telegram, display real chats, or send and receive messages.

The next engineering milestone is importing and building the complete upstream Telegram Android source, including its required submodules. This is a substantial integration, not a Gradle library dependency.

## Roadmap

1. Preserve the prototype as a visual and local-feature sandbox.
2. Import the upstream Android client with all required submodules and license notices.
3. Establish a clean upstream build before applying MOGGRAM branding.
4. Configure MOGGRAM's own API credentials and optional Firebase project securely.
5. Test authentication, chats, groups, channels, media, notifications, and logout.
6. Reapply the MOGGRAM Android-style visual design and customization features.

See [the upstream integration plan](docs/UPSTREAM_INTEGRATION.md) and [the roadmap](docs/ROADMAP.md).

## Important boundaries

- Demo Stars, Premium labels, and gifts are app-local examples. They do not alter Telegram server balances, subscriptions, purchases, or account entitlements.
- MOGGRAM is an unofficial third-party client and must be clearly presented as such.
- The upstream Telegram Android source is GPL-2.0. Preserve its license and notices, and meet the applicable source-publication obligations when distributing a derivative.
- Protect account data, login codes, session credentials, and message content. Never commit API hashes, signing passwords, or private keys.

## Prototype build

The current Compose prototype can be opened in Android Studio with JDK 17 and Android SDK 35. The upstream Telegram client has its own build requirements; follow the current upstream README after source integration.

## Package

Current prototype application ID: `org.moggram.android`
