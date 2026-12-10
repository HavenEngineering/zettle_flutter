## 0.5.0

* Requires Flutter 3.50.2 / Dart 3.14 or later
* Android: build with AGP 9 and Kotlin 2.4. The plugin no longer applies
  `kotlin-android` (AGP 9 compiles Kotlin itself), and the JVM target moves
  from `kotlinOptions` to `kotlin { compilerOptions { ... } }`
* Android: target Java 21 (was 17). Host apps must build with JDK 21
* Example app: Gradle 9.5.0, AGP 9.3.1, Kotlin 2.4.20, Java 21
* Android: fix the `IllegalArgumentException: Receiver not registered` crash
  when the Activity is destroyed. The Zettle SDK is now configured with the
  application context instead of the Activity, so its Bluetooth receivers are
  not removed along with the Activity
* Android: stop the SDK only once when the plugin detaches from the Activity

## 0.4.0

* Bump Zettle Android SDK version to 2.66.3
* Android apps must now compile against SDK 36 or higher (Flutter's default
  `flutter.compileSdkVersion` already is); raise plugin `compileSdk` to 36
* Android apps must now exclude `META-INF/versions/9/OSGI-INF/MANIFEST.MF` in
  their `packaging` block (see README, Android setup)
* Raise the example app's Gradle heap to 4 GB
* Android: build card payments with the non-deprecated `CardReaderAction.Payment`
  constructor, passing `OnlineOnly` explicitly. No behaviour change: still no
  tipping, installments still enabled

## 0.3.5

* Bump Zettle Android SDK version to 2.52.1

## 0.3.4

* Bump Flutter SDK minimum to 3.44.6
* Bump Dart SDK minimum to 3.12.0

## 0.3.3

* Bump Zettle Android SDK version to 2.52.0

## 0.3.2

* Bump Zettle Android SDK version to 2.42.6

## 0.3.1

* Bump Flutter SDK minimum to 3.41.4
* Raise iOS deployment target to 16.0
* Raise Android minSdkVersion to 23
* Migrate example Android build scripts to Kotlin DSL
* Remove duplicate Groovy build scripts from example
* Fail fast with a clear error when GITHUB_TOKEN is missing
* Replace project-specific identifiers in example app config
* Add mounted guards to prevent setState-after-dispose
* Update widget tests for the new example app UI
* Update README prerequisites to match actual minimum versions

## 0.2.15

* Bump Zettle SDK version to 2.42.5
* Fix deprecated APIs in Android plugin (replace `ActivityCompat.startActivityForResult`, remove unsafe `FlutterActivity` cast)
* Fix deprecated APIs and improve safety in iOS plugin (replace deprecated `UIApplication.shared.keyWindow`, remove force unwraps)
* Fix incorrect field labels in refund response `toString()`
* Remove deprecated `package` attribute from AndroidManifest files
* Handle non-OK result codes and Settings task in Android `onActivityResult`
* Include failure reason and error details in payment and refund failed results
* Fix authState observer not registering due to failed `AppCompatActivity` cast
* Remove authState observer on plugin detachment to prevent leaks
* Handle Settings and cancellation flows before null-data guard in `onActivityResult`
* Configure example app via environment variables (no local file edits required)
* Update README testing docs with environment variable setup

## 0.2.12

* Bump zettle SDK version 2.24.2

## 0.2.11

* Bump zettle SDK version 2.6.5

## 0.2.10

* Support flutter SDK version 3.10.1

## 0.2.9

* Fix crash resulted from operating on null refund amount

## 0.2.8

* Add support for specifying refund amount

## 0.2.7

* Introduce session management with login/logout functionalities

## 0.2.6

* Fix failing refund issue resulted from outdated RefundActivity intent builder implementation

## 0.2.5

* Fix payment result amount and instalment mismatch types

## 0.2.4

* SDK update

## 0.2.3

* Expose isInitialized property to check if the SDK is already initialized.

## 0.2.2

* Throw dart exception if already initialised to prevent it being thrown in native code.

## 0.2.1

* Keep the static analyser happy

## 0.2.0

* Gradle updates for github maven authentication
* Update README

## 0.1.1

* Update README

## 0.1.0

* Initial release with Android and iOS support
