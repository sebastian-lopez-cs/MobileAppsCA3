# AI assistance and implementation notes

## Scope

The student confirmed that the lecturer approved more extensive AI assistance.
ChatGPT assisted with the customer, sensor and balance-validation test drafts on 10 December 2026.
Keep screenshots of the relevant interactions with the assignment documentation.

## Files

| File | Responsibility |
| --- | --- |
| MainActivity.kt | Obtains the ViewModels and starts/stops the sensor with the activity lifecycle. |
| AppScreen.kt | Switches between the Customers and Sensor tabs. |
| Customer.kt | Holds a customer's ID, name, location and balance. |
| BalanceValidator.kt | Checks that balance input is numeric, finite and positive. |
| CustomerRepository.kt | Handles anonymous sign-in and Firestore reads and writes. |
| CustomersViewModel.kt | Holds screen state and handles save and total actions. |
| CustomersScreen.kt | Displays the form, validation errors and calculated total. |
| AccelerometerReader.kt | Receives X-axis accelerometer events from Android. |
| SensorViewModel.kt | Holds the live reading, captured collection and average. |
| SensorScreen.kt | Displays the sensor value and provides Capture and Clear buttons. |

## Customer behaviour

- The ViewModel is scoped to the activity so typed values survive a rotation.
- Authentication completes before save and total actions become available.
- Customer IDs must be positive whole numbers; name and location require 1-100 characters.
- Balance must be positive and numeric. The one-billion upper limit matches the existing Firestore rules.
- Saving uses the customer's numeric ID as the document ID. A transaction checks for an existing document before creating a new one.
- The total button reads every document in `customers` from the server and sums its numeric balance.
- Adding a customer clears the previous displayed total because that value is now outdated.
- Existing customers are not edited or deleted by this feature.

## Sensor behaviour

- Section 2 uses Android's accelerometer sensor option.
- The live value is `SensorEvent.values[0]`: X-axis acceleration including gravity, measured in metres per second squared.
- Pressing Capture adds the current value to a Kotlin collection in SensorViewModel.
- The displayed average is the arithmetic mean of the captured values, recalculated after each capture.
- The capture collection survives a screen rotation through the activity-scoped ViewModel.
- Captures are local session data. They are cleared with the Clear button or when the app's process is recreated.
- The listener is registered when the activity resumes and unregistered when it pauses.
- A device without an accelerometer shows an availability message and has Capture disabled.

## Status

Local JUnit and debug APK build: PASSED, recorded on 2026-12-10 12:19.
Balance validation: 8 tests, 0 failures, 0 errors, 0 skipped.

Test file: app/src/test/java/com/example/mobileappsca3/BalanceValidatorTest.kt

Manual customer and sensor checks remain pending.

## References

- Course slides: State Management, especially state hoisting and ViewModels.
- https://developer.android.com/develop/ui/compose/state
- https://developer.android.com/topic/libraries/architecture/viewmodel/viewmodel-apis
- https://firebase.google.com/docs/auth/android/anonymous-auth
- https://firebase.google.com/docs/firestore/manage-data/transactions
- https://firebase.google.com/docs/firestore/query-data/get-data
- https://developer.android.com/develop/sensors-and-location/sensors/sensors_overview
- https://developer.android.com/develop/sensors-and-location/sensors/sensors_motion
- https://developer.android.com/develop/ui/compose/components/tabs
