# Mobile Apps II - Assignment 3

Sebastian Lopez

An Android app built with Kotlin and Jetpack Compose. The Customers page saves customer details to Firebase Firestore and calculates their total balance. The Sensor page reads the accelerometer, captures readings and shows their average.

## Customers

The form takes a customer ID, name, location and balance. The balance must be numeric, greater than zero and no more than 1,000,000,000. Existing customer IDs are rejected so a new entry cannot overwrite a saved customer.

The **Calculate total balance** button reads all saved customers from Firestore and displays their combined balance and the number of customers.

The assignment specifies these four records:

| ID | Name | Location | Balance |
| --- | --- | --- | ---: |
| 1 | ABC | Dublin | 100.00 |
| 2 | XYZ | Dublin | 200.00 |
| 3 | DEF | Cork | 50.00 |
| 4 | HIJ | Limerick | 500.00 |

These records total **€850.00**. The screenshot below shows the demonstration database with **five customers and a total of €1,350.00**.

## Sensor

The Sensor page displays live X-axis acceleration, including gravity, in m/s². **Capture reading** adds the current value to a collection and updates its average. **Clear captured readings** empties the collection.

Captured readings are kept for the current app session. They are not saved to Firestore.

## Run the project

1. Clone this repository and open its folder in Android Studio.
2. Allow Gradle to sync and install any requested Android SDK components.
3. Select an Android device and run the `app` configuration.

The app needs internet access for Firebase anonymous sign-in and Firestore. The Sensor page needs an accelerometer. There is no email or password login form.

To build the debug APK from the project folder in PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```

The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## JUnit

[BalanceValidatorTest.kt](app/src/test/java/com/example/mobileappsca3/BalanceValidatorTest.kt) contains eight tests covering positive balances, zero, negative values, nonnumeric input, blank input, nonfinite numbers, the maximum balance and surrounding spaces.

The recorded local run on 10 December 2026 completed with **8 tests, 0 failures, 0 errors and 0 skipped**.

Run the tests from the project folder:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

The HTML report is generated at `app/build/reports/tests/testDebugUnitTest/index.html`.

## Customer screenshots

### Customer entry form

The Customers page ready for a new entry.

<img src="docs/screenshots/customer-form.webp" alt="Customers page with empty ID, name, location and balance fields" width="320">

### Save in progress

The form displays a progress message while a save request is being processed.

<img src="docs/screenshots/customer-saving.webp" alt="Customer form displaying Saving customer while the request is in progress" width="320">

### Duplicate customer ID

The form rejects an ID that already exists.

<img src="docs/screenshots/customer-duplicate-id.webp" alt="Customer ID 004 rejected with This customer ID already exists" width="320">

### Negative balance validation

A balance of -300 is rejected with a validation message.

<img src="docs/screenshots/customer-negative-balance.webp" alt="Customer form rejecting a negative balance of -300" width="320">

### Total balance

The calculation returns €1,350.00 across five customers in the demonstration database.

<img src="docs/screenshots/customer-total.webp" alt="Calculated total balance of 1350 euros across five saved customers" width="320">

## Sensor screenshots

### Live reading

The accelerometer displays a live reading before any values have been captured.

<img src="docs/screenshots/sensor-live.webp" alt="Live X-axis accelerometer reading of 9.58 metres per second squared with no captured readings" width="320">

### Captured readings and average

Four captured values are listed, with an average of 9.59 m/s².

<img src="docs/screenshots/sensor-captured-average.webp" alt="Four captured accelerometer readings and their displayed average of 9.59 metres per second squared" width="320">

### Clear captured readings

After clearing the collection, the captured count returns to zero and the live reading remains visible.

<img src="docs/screenshots/sensor-cleared.webp" alt="Sensor page after clearing the captured readings, showing zero captures and a live value" width="320">

## Implementation notes and sources

File responsibilities, source references and the AI assistance record are in [docs/AI_ASSISTANCE.md](docs/AI_ASSISTANCE.md).
