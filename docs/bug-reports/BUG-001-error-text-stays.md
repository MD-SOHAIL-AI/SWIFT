# BUG-001: Error message stays after the input is fixed

Practice bug report (real issue, found in code review).

- **Severity:** Low  **Priority:** P3  **Status:** Open
- **Environment:** SWIFT 1.0 debug, Android emulator API 34
- **Related test case:** TC-UI-06

## Steps to reproduce

1. Open SWIFT.
2. Leave pickup empty, enter drop "Coimbatore Airport", tap **Book ride**.
3. Type "Gandhipuram" in pickup.

## Expected result

The error "Enter a pickup location" disappears once a pickup is typed.

## Actual result

The error stays on screen until **Book ride** is tapped again.

## Evidence

`MainActivity.bookRide()` hides `errorText` only after validation passes; nothing listens for text changes.

## Suggested fix

Add a `TextWatcher` to `pickupInput` and `dropInput` that hides `errorText`.
