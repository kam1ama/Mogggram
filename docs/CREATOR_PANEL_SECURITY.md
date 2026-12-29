# MOGGRAM Creator Panel — owner authorization contract

## Owner account
The only configured owner Telegram user ID is provisioned as a server-side secret/configuration value. It must never be embedded in the Android APK, checked into source, or exposed in client logs.

## Authentication flow
1. The Android client obtains the current Telegram account identity from the authenticated Telegram session using a supported, trusted integration point.
2. The client requests a short-lived Creator Panel authorization assertion from the MOGGRAM backend over TLS.
3. The backend validates the session/assertion and compares the authenticated Telegram user ID with the server-side owner ID.
4. The backend returns a short-lived, scoped token only for the owner. Non-owner, logged-out, unverifiable, and error states are denied.
5. Every privileged backend action revalidates the token and owner authorization. The client never decides ownership by a local boolean, preference, hidden gesture, PIN, package name, or editable setting.

## API contract (proposed; not implemented)
- `POST /v1/creator/session`: accepts a verifiable authenticated-session proof; returns a short-lived scoped token or 403.
- `GET /v1/creator/overview`: requires creator token; returns app diagnostics and feature-flag state.
- `PATCH /v1/creator/features/{key}`: requires creator token; changes MOGGRAM-only feature flags and writes an audit event.
- `GET /v1/creator/audit`: requires creator token; returns owner action history.

No endpoint may modify Telegram's real Stars balance, Premium entitlement, gift inventory, payments, or other Telegram-side state. Those are controlled by Telegram's official services. Demo Stars and demo gifts remain local, visibly labelled test data.

## Android UI requirements
- Do not show Creator Panel in ordinary navigation.
- A private entry point may be added only after the backend has returned a valid creator authorization assertion.
- On logout, token expiry, account switch, network failure, or verification error, immediately close the panel and clear privileged state.
- Never store creator passwords or long-lived bearer tokens in plain SharedPreferences.
- Use Android Keystore-backed storage for any short-lived credential that must persist.
- Include tests for owner success, non-owner denial, logout, account switch, token expiry, and backend failure.

## Current implementation status
The Compose app under `app/` is a demo shell and does not have a trusted Telegram session identity provider or MOGGRAM backend. Therefore the Creator Panel remains locked for every account. This is intentional; do not replace it with a client-only owner ID check and do not claim owner-only access is implemented until the trusted identity and server authorization are integrated.
