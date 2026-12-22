# Freedive on Android 9 (ARMv7)

## Which build works?

Use **Typed** on Android 9. The project's Gradle configuration sets the base minimum SDK to API 26 (Android 8), while the `assistant` and `control` flavors explicitly require API 31 (Android 12).

Typed includes text-based commands, app previews, shortcuts, conversions and timers. It does **not** include the floating Pip agent, Accessibility-based screen control, or Control's model-driven navigation. Those features are in Control, which requires Android 12+ in this project.

## Download the Android 9 APK

1. Open the repository's **Actions** tab.
2. Select **Android 9 ARMv7 APK**.
3. Open the latest successful run on the `main` branch.
4. Under **Artifacts**, download `freedive-android9-armv7`.
5. Extract the ZIP and install the included APK.

This workflow builds the Typed debug APK. It checks that the APK declares minimum SDK 26 and contains no native shared libraries (`.so`), so the app package is not restricted to ARM64 by native code. The GitHub Actions build is an emulator/packaging check, not a physical Galaxy J7 Prime 2 test.

## Installation notes

- Allow installation from the browser or file manager only for the APK you intentionally downloaded, then turn that permission off again.
- If an older Freedive Typed build is already installed with a different signing key, Android may refuse an in-place update. Uninstalling the old build removes its local app data; back up anything important first.
- This is the Typed edition. It cannot be converted into full Control merely by changing the Android version number or APK name.
