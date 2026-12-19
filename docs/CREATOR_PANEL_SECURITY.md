# MOGGRAM Creator Panel

## Product rule
The Creator Panel is a private owner-only area. It is not a public admin console and must not appear in ordinary navigation.

## Access requirements
- Identify the owner by the Telegram account ID returned by the authenticated MOGGRAM/Telegram session.
- Compare that ID against an owner ID provisioned outside the client source (server-side configuration).
- Require a second factor for sensitive actions.
- Deny access by default when the owner ID is missing, the account is logged out, or identity cannot be verified.
- Never trust a hidden button, local preference, editable app setting, or a client-side role flag as proof of ownership.
- Do not provide controls that alter real Telegram Stars, gifts, Premium, purchases, or other server-side balances. Those remain governed by Telegram's services.
- Clearly separate local demo data from real Telegram account data.

## Planned sections
1. Creator overview and app diagnostics.
2. Feature flags for MOGGRAM-only client features.
3. Theme and appearance preview.
4. Local demo Stars and demo gifts, visibly labelled as test data.
5. Build/version information and diagnostic export.

## Implementation sequence
1. Add an owner identity provider to the real Telegram-backed application.
2. Add a server-verified owner authorization check; fail closed.
3. Remove the current public Admin navigation item from the demo shell.
4. Add a private entry point that is shown only after owner authorization.
5. Add audit logging for privileged actions and tests for non-owner denial.

## Current repository limitation
The Compose shell under `app/` is a demo UI and is not the authenticated Telegram client. It cannot safely determine the signed-in Telegram account. The real client is brought in through the `telegram-upstream` submodule/build workflow. Do not claim owner-only security until the identity check is integrated with that authenticated client.
