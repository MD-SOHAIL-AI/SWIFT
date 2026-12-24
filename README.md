# SWIFT

**Smart Way In For Transit**: a mini ride-booking Android app in Java, built in Android Studio, with Firebase Firestore for ride records and a TestNG, Selenium and Appium test suite. It's a practice target for mobile and web test automation.

## Open it

1. In Android Studio: **File > Open** and pick this folder.
2. Let Gradle sync, then run the `app` configuration on an emulator or phone.

## What the app does

1. **Home screen** (`MainActivity`): type a pickup and a drop, tap **Book ride**.
   - Empty pickup, empty drop, or the same place twice shows an error.
2. **Ride confirmed screen** (`RideConfirmedActivity`): shows the pickup and drop, with a **Cancel ride** button that goes back.

## For Appium

- `appPackage`: `com.mdsohail.ridebooking`
- `appActivity`: `com.mdsohail.ridebooking.MainActivity`

Element IDs (use `By.id("com.mdsohail.ridebooking:id/<id>")`):

| Screen | id | What it is |
|---|---|---|
| Home | `pickupInput` | Pickup field |
| Home | `dropInput` | Drop field |
| Home | `bookRideButton` | Book ride button |
| Home | `errorText` | Validation error (hidden until needed) |
| Confirmed | `confirmedTitleText` | "Ride confirmed" |
| Confirmed | `confirmedPickupText` | "Pickup: ..." |
| Confirmed | `confirmedDropText` | "Drop: ..." |
| Confirmed | `cancelRideButton` | Cancel ride button |

## Test ideas

- Happy path: book a ride, check the confirmed screen shows both places.
- Negative: empty pickup, empty drop, same pickup and drop.
- Cancel ride returns to the home screen with the fields still filled.

Unit tests for the validation rules are in `app/src/test` (`./gradlew test`).

## Firebase

The app saves each booked ride to a Firestore collection called `rides`. Your Firebase config isn't in the repo, so set it up once:

1. In the Firebase console, create a project and add an Android app with package name `com.mdsohail.ridebooking`.
2. Download `google-services.json` and put it in the `app/` folder (it's in `.gitignore`, so it won't be committed).
3. In the console, turn on Cloud Firestore (test mode is fine for practice).

Without the file the app still builds and runs; rides just aren't saved.

## QA tests (`qa-tests/`)

A separate Maven project with TestNG, Selenium WebDriver 4 and the Appium java-client.

- `base/BaseMobileTest`: starts an Appium UiAutomator2 session per test
- `mobile/BookRideTest`: book a ride, empty pickup error, cancel ride
- `web/WebSmokeTest`: a sample Selenium test on Selenium's practice form
- `testng.xml`: runs both; settings in `src/test/resources/config.properties`

Run them:

1. Build the app: `./gradlew assembleDebug` (or Build > Build APK in Android Studio).
2. Start an emulator, then the Appium server: `npm i -g appium`, `appium driver install uiautomator2`, `appium`.
3. In `qa-tests/`: `mvn test`. Override any setting with `-D`, for example `mvn test -Ddevice.name=emulator-5556 -Dheadless=false`.

## Versions

minSdk 24, targetSdk 35, Java 11 source level, Gradle 8.9, AGP 8.7.3.
