# Telegram Android integration plan

MOGGRAM is an unofficial third-party Android client. This file records the integration path; it does not claim that Telegram connectivity is already implemented.

## Upstream source

- Official source: https://github.com/DrKLO/Telegram
- API documentation: https://core.telegram.org/api
- API credentials: https://my.telegram.org

The upstream project currently has its own Gradle structure, Android SDK/NDK requirements, native dependencies, build variables, Firebase setup, and Git submodules. It is not a drop-in Gradle dependency for this Compose prototype.

## Integration strategy

1. Pin a reviewed upstream commit or release tag.
2. Import the upstream Android project and all required submodules.
3. Preserve upstream copyright and GPL license notices.
4. Keep MOGGRAM's package/application identity and branding distinct.
5. Apply MOGGRAM UI and local-only demo features as a small, reviewable patch set.
6. Build upstream baseline before applying custom changes; then build the combined client.
7. Test login, chat sync, media, notifications, calls, deep links, and upgrade paths.

## Required developer configuration

The app owner must obtain a dedicated Telegram api_id and api_hash for MOGGRAM. Never commit credentials, release signing keys, Firebase configuration, or other secrets. Use CI secrets or a local untracked configuration file. Do not send credentials in chat.

## Release requirements

- Clearly identify MOGGRAM as an unofficial client.
- Use original app name, icon, and branding; do not imply endorsement by Telegram.
- Review Telegram API terms and current upstream license requirements before distributing.
- Publish corresponding source and notices as required by the applicable GPL license.
- Do not claim compatibility or successful builds until verified in CI and on devices.
