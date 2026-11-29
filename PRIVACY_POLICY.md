# Privacy Policy - Zen Button

**Last updated:** March 2026

## Overview

Zen Button is a simple utility app that allows you to temporarily block WhatsApp's internet access on your Android device. The app operates entirely on your device and does not collect, store, transmit, or share any personal data.

## Data Collection

**Zen Button does not collect any data.** Specifically:

- No personal information is collected
- No usage analytics or telemetry
- No crash reports sent externally
- No advertising or tracking SDKs
- No network requests to external servers
- No user accounts or registration

## VPN Service

Zen Button uses Android's VpnService API to create a **local VPN** on your device. This VPN:

- Operates entirely on your device
- Does not route traffic through any external server
- Only affects WhatsApp's network access
- Does not inspect, log, modify, or store any network traffic
- Is used solely to block WhatsApp from connecting to the internet when activated by the user

No data passes through any server. The VPN tunnel is local and discards all traffic routed through it.

## Foreground Service

The app uses a foreground service (with a visible notification) solely to maintain the local VPN while WhatsApp blocking is active. This notification allows the user to see the current status and disable the block at any time.

## Permissions

| Permission | Purpose |
|---|---|
| `FOREGROUND_SERVICE` | Required to run the VPN as a foreground service |
| `FOREGROUND_SERVICE_SPECIAL_USE` | Required by Android 14+ for VPN foreground services |
| `POST_NOTIFICATIONS` | Required by Android 13+ to show the VPN status notification |

## Data Storage

The only data stored on your device is a single boolean preference (`whatsapp_blocked`) indicating whether blocking is currently active. This is stored in the app's private SharedPreferences and is not accessible to other apps.

## Third-Party Services

Zen Button does not use any third-party services, SDKs, or libraries that collect data. The only dependencies are standard Android libraries (AndroidX, Material Components).

## Children's Privacy

Zen Button does not collect any data from anyone, including children.

## Changes to This Policy

If this policy is updated, the changes will be posted here with an updated date.

## Contact

If you have questions about this privacy policy, contact:

- **Developer:** MetaBee
- **Email:** contato@metabee.tec.br

---

*This app is open source and its code can be inspected to verify these claims.*
