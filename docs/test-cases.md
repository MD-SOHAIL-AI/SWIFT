# SWIFT test cases

Priority: H = High, M = Medium, L = Low. "Automated" names the test that covers the case.

## Mobile UI

| ID | Title | Steps | Expected result | Priority | Automated |
|---|---|---|---|---|---|
| TC-UI-01 | Book a ride | 1. Open app. 2. Enter pickup "Gandhipuram". 3. Enter drop "Coimbatore Airport". 4. Tap Book ride. | Ride confirmed screen shows "Pickup: Gandhipuram" and "Drop: Coimbatore Airport". | H | `BookRideTest.bookRide_showsConfirmation` |
| TC-UI-02 | Empty pickup | 1. Leave pickup empty. 2. Enter drop. 3. Tap Book ride. | Error "Enter a pickup location"; stays on home screen. | H | `BookRideTest.emptyPickup_showsError` |
| TC-UI-03 | Empty drop | 1. Enter pickup. 2. Leave drop empty. 3. Tap Book ride. | Error "Enter a drop location". | H | Manual |
| TC-UI-04 | Same pickup and drop | 1. Enter "Airport" and "airport". 2. Tap Book ride. | Error "Pickup and drop can't be the same". | M | Manual |
| TC-UI-05 | Cancel ride | 1. Book a ride. 2. Tap Cancel ride. | Back on home screen with Book ride button visible. | H | `BookRideTest.cancelRide_returnsHome` |
| TC-UI-06 | Error clears after fixing input | 1. Trigger the empty pickup error. 2. Type a pickup. | Error text disappears. | L | Manual (fails, see BUG-001) |
| TC-UI-07 | Rotate on confirmed screen | 1. Book a ride. 2. Rotate the phone. | Pickup and drop still shown. | L | Manual |
| TC-UI-08 | Long location | 1. Paste 150 characters into pickup. 2. Enter drop. 3. Tap Book ride. | Error, same as the API's 100-character limit. | M | Manual (fails, see BUG-003) |

## Validation (unit)

| ID | Title | Input | Expected result | Priority | Automated |
|---|---|---|---|---|---|
| TC-VAL-01 | Valid ride | "Gandhipuram", "Airport" | No error | H | `RideValidatorTest.validRide_hasNoError` |
| TC-VAL-02 | Empty pickup | "", "Airport" | "Enter a pickup location" | H | `RideValidatorTest.emptyPickup_isRejected` |
| TC-VAL-03 | Blank drop | "Gandhipuram", " " | "Enter a drop location" | H | `RideValidatorTest.emptyDrop_isRejected` |
| TC-VAL-04 | Same place, other case | "Airport", "airport" | "Pickup and drop can't be the same" | M | `RideValidatorTest.samePickupAndDrop_isRejected` |

## API

| ID | Title | Request | Expected result | Priority | Automated |
|---|---|---|---|---|---|
| TC-API-01 | Book a ride | `POST /rides` valid body | 201, body matches ride schema, status CONFIRMED | H | Postman API-01 |
| TC-API-02 | Get a ride | `GET /rides/{id}` | 200, same ride | H | Postman API-02 |
| TC-API-03 | List rides | `GET /rides` | 200, array includes the ride | M | Postman API-03 |
| TC-API-04 | Trim spaces | `POST /rides` with spaces around names | 201, names trimmed | L | Postman API-04 |
| TC-API-05 | Empty pickup | `POST /rides` pickup "" | 422 "Enter a pickup location" | H | Postman API-05 |
| TC-API-06 | Blank drop | `POST /rides` drop "   " | 422 "Enter a drop location" | H | Postman API-06 |
| TC-API-07 | Same pickup and drop | `POST /rides` "Airport", "airport" | 422 "Pickup and drop can't be the same" | M | Postman API-07 |
| TC-API-08 | Location too long | `POST /rides` pickup 101 chars | 422 length message | M | Postman API-08 |
| TC-API-09 | Missing fields | `POST /rides` with `{}` | 422 "Enter a pickup location" | M | Postman API-09 |
| TC-API-10 | Unknown ride | `GET /rides/999999` | 404 "Ride not found" | M | Postman API-10 |
| TC-API-11 | Cancel ride | `DELETE /rides/{id}` | 200, status CANCELLED | H | Postman API-11 |
| TC-API-12 | Cancel twice | `DELETE /rides/{id}` again | 409 "Ride is already cancelled" | M | Postman API-12 |
| TC-API-13 | Cancel unknown ride | `DELETE /rides/999999` | 404 | L | Postman API-13 |
| TC-API-14 | Health and response time | `GET /health` | 200 "ok" in under 1 second | L | Postman "API is up" |

## Regression suite

Run before every release, and automatically in GitHub Actions on every push:

1. Unit tests (TC-VAL-01 to 04): `./gradlew testDebugUnitTest`
2. API tests (TC-API-01 to 14): Newman run of `postman/`
3. Mobile UI smoke (TC-UI-01, 02, 05): `mvn test` in `qa-tests/` with an emulator running (local only)
