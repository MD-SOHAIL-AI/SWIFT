# BUG-003: App accepts locations the API rejects

Practice bug report (real issue, found while writing TC-UI-08 and TC-API-08).

- **Severity:** Medium  **Priority:** P2  **Status:** Open
- **Environment:** SWIFT 1.0 debug on Android emulator API 34; SWIFT Ride API 1.0 on `http://127.0.0.1:8000`
- **Related test cases:** TC-UI-08, TC-API-08

## Steps to reproduce

1. In the app, paste 150 characters into pickup, enter drop "Coimbatore Airport", tap **Book ride**.
2. Send the same pickup to `POST /rides`.

## Expected result

Both reject it with "Locations must be 100 characters or fewer".

## Actual result

The app books the ride; the API returns 422.

## Evidence

`RideValidator` has no length check; `backend/main.py` limits locations to 100 characters. Postman API-08 passes, TC-UI-08 fails.

## Suggested fix

Add the 100-character check to `RideValidator` with a unit test, and set `android:maxLength="100"` on both fields.
