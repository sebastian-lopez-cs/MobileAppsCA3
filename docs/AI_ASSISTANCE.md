# AI assistance and implementation notes

## Scope

The student confirmed that the lecturer approved more extensive AI assistance.
ChatGPT assisted with this customer-feature draft on 10 December 2026.
Keep screenshots of the relevant interactions with the assignment documentation.

## Files

| File | Responsibility |
| --- | --- |
| MainActivity.kt | Opens the customer screen and obtains its ViewModel. |
| Customer.kt | Holds a customer's ID, name, location and balance. |
| BalanceValidator.kt | Checks that balance input is numeric, finite and positive. |
| CustomerRepository.kt | Handles anonymous sign-in and Firestore reads and writes. |
| CustomersViewModel.kt | Holds screen state and handles save and total actions. |
| CustomersScreen.kt | Displays the form, validation errors and calculated total. |

## Behaviour

- The ViewModel is scoped to the activity so typed values survive a rotation.
- Authentication completes before save and total actions become available.
- Customer IDs must be positive whole numbers; name and location require 1-100 characters.
- Balance must be positive and numeric. The one-billion upper limit matches the existing Firestore rules.
- Saving uses the customer's numeric ID as the document ID. A transaction checks for an existing document before creating a new one.
- The total button reads every document in `customers` from the server and sums its numeric balance.
- Adding a customer clears the previous displayed total because that value is now outdated.
- Existing customers are not edited or deleted by this feature.

## Status

Implementation prepared. Build, emulator, runtime and JUnit checks are deferred
until the remaining assignment functionality is implemented, as requested.
The API/sensor feature and required JUnit test are not part of this update.

## References

- Course slides: State Management, especially state hoisting and ViewModels.
- https://developer.android.com/develop/ui/compose/state
- https://developer.android.com/topic/libraries/architecture/viewmodel/viewmodel-apis
- https://firebase.google.com/docs/auth/android/anonymous-auth
- https://firebase.google.com/docs/firestore/manage-data/transactions
- https://firebase.google.com/docs/firestore/query-data/get-data
