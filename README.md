# Autopilot

Autopilot is an Android accessibility and notification assistant for **Rapido Captain**. It watches incoming ride offers and accepts an offer only when its detected price meets the configured minimum.

## What changed

- Renamed the app to **Autopilot**
- Android application ID: `Com.autopilot.driver`
- Targeted the Rapido Captain driver app: `com.rapido.rider`
- Removed Canada/USA location filtering
- Removed pickup-time filtering
- Kept one matching rule: minimum offer price
- Added these accepted button labels:
  - Accept
  - स्वीकार करें
  - ಸ್ವೀಕರಿಸಿ
  - అంగీకరించండి
  - ஏற்றுக்கொள்
  - গ্রহণ করুন
  - स्वीकारा
  - സ്വീകരിക്കുക

## How it works

1. Rapido Captain posts a new ride notification.
2. Autopilot opens the notification and scans the visible offers.
3. Autopilot extracts the fare from a currency value or a labeled fare/price/earning value.
4. If the fare is at least the saved minimum, Autopilot taps the matching Accept button.

The price parser supports common currency symbols and codes, including `₹`, `Rs`, `INR`, `$`, `CAD`, `€`, and `£`.

## Build

Open the project in Android Studio and build the `app` module.

Requirements:

- Android 8.0 or newer
- Rapido Captain installed and signed in
- Notification access enabled for Autopilot
- Accessibility service enabled for Autopilot

## First-time setup

1. Install and open **Autopilot**.
2. Set **Minimum price to accept**. Use `0` to accept every offer where a price can be detected.
3. Enable Notification Access.
4. Enable the Accessibility Service.
5. Confirm the status shows that Autopilot is active.

## Notes

- Autopilot does not use location or pickup-time rules.
- If Rapido Captain changes its screen structure or button labels, the accessibility node matching may need to be updated.
- The app does not store or transmit account credentials.