# BUG-002: Cancel ride doesn't update the ride in Firestore

Practice bug report (real issue, found in code review).

- **Severity:** Medium  **Priority:** P2  **Status:** Open
- **Environment:** SWIFT 1.0 debug with `google-services.json`, Android emulator API 34, Firestore
- **Related test case:** TC-UI-05

## Steps to reproduce

1. Book a ride from Gandhipuram to Coimbatore Airport.
2. On Ride confirmed, tap **Cancel ride**.
3. Open the `rides` collection in the Firebase console.

## Expected result

The ride's `status` is `CANCELLED`, like the API's `DELETE /rides/{id}`.

## Actual result

The ride stays `CONFIRMED`. The app only closes the screen.

## Evidence

`RideConfirmedActivity` calls `finish()` on Cancel ride; `RideRepository` has no update method, and the Firestore document id isn't passed to the screen.

## Suggested fix

Return the document id from `saveRide`, pass it to `RideConfirmedActivity`, and set `status` to `CANCELLED` on cancel.
