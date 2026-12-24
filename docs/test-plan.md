# SWIFT test plan

Version 1.0, December 2026. Author: Mohamed Sohail H.

## 1. Purpose

SWIFT (Smart Way In For Transit) is a mini ride-booking app. This plan covers how its Android app and its ride API are tested before a release.

## 2. Scope

**In scope**

- Android app: home screen (pickup, drop, Book ride), Ride confirmed screen, Cancel ride
- Input validation: empty pickup, empty drop, same pickup and drop, location length
- Ride API (`backend/`): book, get, list and cancel rides, error responses
- Regression of the booking flow on every push (GitHub Actions)

**Out of scope**

- Payments, maps, driver matching, sign-in (not built)
- iOS
- Load and security testing (noted under Risks)

## 3. Approach

| Level | What | Tool | Where |
|---|---|---|---|
| Unit | Validation rules | JUnit 4 | `app/src/test` |
| API | Status codes, response schema, error messages, negative cases | Postman + Newman | `postman/` |
| Mobile UI | Book ride, empty pickup error, cancel ride | Appium (UiAutomator2) + TestNG | `qa-tests/.../mobile` |
| Web UI | Sample form test to practise Selenium | Selenium WebDriver + TestNG | `qa-tests/.../web` |
| Manual | Exploratory checks and test cases in `test-cases.md` | Emulator or phone | `docs/` |

Automated in CI on every push: unit tests, APK build, Newman API run, compile of the Appium and Selenium suite. Appium tests need an emulator, so they run locally.

## 4. Test environments

| Item | Value |
|---|---|
| Android | Emulator, Android 14 (API 34) or phone with Android 7.0+ (minSdk 24) |
| Appium | Appium 2 server with the UiAutomator2 driver, `http://127.0.0.1:4723` |
| API | FastAPI on `http://127.0.0.1:8000` (in-memory data, resets on restart) |
| Browser | Chrome (headless in CI) |
| Java | JDK 17 |

## 5. Entry criteria

- The app builds (`./gradlew assembleDebug`) and unit tests pass
- The API starts and `GET /health` returns `ok`
- Test cases for the feature are written and reviewed

## 6. Exit criteria

- All High priority test cases pass
- No open Critical or High bugs
- GitHub Actions build is green on `main`
- Known Medium and Low bugs are written up in `docs/bug-reports/`

## 7. Defect management

Bugs use the template in `docs/bug-reports/`. Severity: Critical (crash or data loss), High (main flow broken), Medium (wrong behaviour with a workaround), Low (cosmetic).

## 8. Risks

| Risk | Impact | Mitigation |
|---|---|---|
| Firestore rules left open | Anyone with the project details could read or change rides | Lock rules before sharing the app |
| Appium tests not in CI | UI regressions can slip in | Run `mvn test` locally before each release |
| API data is in memory | Data is lost on restart | Fine for practice; a real release needs a database |
| App and API rules drift apart | Same input accepted in one, rejected in the other | Shared test cases for both (see BUG-003) |

## 9. Deliverables

Test plan (this file), test cases (`test-cases.md`), bug reports (`bug-reports/`), automated suites (`app/src/test`, `postman/`, `qa-tests/`), CI results (GitHub Actions).
