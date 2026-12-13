# MOGGRAM

An Android Telegram client project with a distinct MOGGRAM identity and an optional **local-only** customization/privilege sandbox.

## Project status

This repository currently contains the early Android UI prototype with a local-only demo privileges panel. It is **not yet a complete Telegram client** and does not yet connect to Telegram's production services.

## Planned milestones

1. Establish a reproducible Android build and MOGGRAM visual identity.
2. Integrate the upstream Telegram Android client while preserving required license notices and attribution.
3. Add a clearly separated local sandbox for UI experiments such as demo Stars, demo Premium labels, and a local gift collection.
4. Test authentication, chats, media, calls, notifications, and upgrades against the supported Telegram APIs.

## Important boundaries

- Demo Stars, Premium labels, and gifts in the local sandbox are illustrative app-local data. They do not alter Telegram server balances, subscriptions, purchases, or account entitlements.
- Real Telegram functionality must use documented Telegram APIs and must not impersonate official purchases or deceive other users.
- The upstream Telegram Android source is separately licensed. Before importing or distributing modified upstream code, preserve its license, copyright notices, and required source-code obligations. Review the current upstream license and Telegram API terms.

## Build

Open this project in Android Studio with JDK 17 and Android SDK 35 installed, then sync Gradle and run the `:app` configuration.

## Package

Initial application ID: `org.moggram.android`
