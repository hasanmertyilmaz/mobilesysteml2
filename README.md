# Lab 2 — Lamp & Bulb (Android, Java)

- **Course:** Introduction to Mobile Systems
- **Lab number:** 2
- **Student:** Hasan Yilmaz
- **Student ID:** 56505

**Description:** An Android app (Java) implementing the `Lamp` and `Bulb` classes with the exact required API and full state-consistency rules (a burned bulb never shines, dimming to zero turns everything off, exceeding intensity 10 burns the bulb). It also includes an in-app test mechanism that checks all 7 mandatory scenarios and reports PASS/FAIL both in a scrollable screen and in Logcat. An interactive demo screen lets the user try every rule by hand.

Android Studio project (Java) implementing **Task 1** (`Lamp` and `Bulb` classes with the exact required API) and **Task 2** (an in-app test mechanism that verifies all mandatory scenarios and reports PASS/FAIL both in the UI and in Logcat).

## Task 1 — classes

Both classes live in [app/src/main/java/com/mertyilmaz/lab2](app/src/main/java/com/mertyilmaz/lab2):

- **`Bulb`** — `turnOn()` (no effect when burned), `turnOff()`, `isOn()`, `isBurned()`. All fields private.
- **`Lamp`** — `turnOn()`, `turnOff()`, `brighten()`, `dim()`, `replaceBulb()`, `isOn()`, `isShining()`, `isBulbBurned()`, `getIntensity()`. Intensity range 0–10.

State consistency rules are kept by every method: lamp off ⇒ intensity 0 and bulb off; intensity 0 ⇒ lamp off; a burned bulb never shines.

Design note: the required public API of `Bulb` has no way to burn the bulb, so `Bulb` has one additional **package-private** method `burnOut()` used by `Lamp` when intensity would exceed 10. The required public API stays exactly as specified.

## Task 2 — test mechanism

`LampTestRunner` runs all 7 mandatory scenarios with assertions:

1. Turn lamp on and off
2. Brighten to 10
3. Brighten above 10 → bulb burns → lamp turns off
4. Dim to 0 → lamp turns off
5. Replace bulb while lamp is off → success
6. Replace bulb while lamp is on → failure
7. Turn on lamp with burned bulb → no light

Every assertion is shown as a PASS/FAIL line in a scrollable report (**Run tests** button) and is also written to **Logcat** (tag `LampTests`). Current result: **33/33 checks passed**.

The main screen is an interactive demo: Turn on/off, Brighten +, Dim −, Replace bulb buttons with a live status panel (lamp state, intensity, bulb state, shining), so every rule can also be tried by hand.

## Screenshots

| Shining (5/10) | Burned at >10 | Burned bulb → no light |
|---|---|---|
| ![Shining](screenshots/01_lamp_shining.png) | ![Burned](screenshots/02_lamp_burned.png) | ![No light](screenshots/03_burned_no_light.png) |

| Bulb replaced | Test report | Test report (end) |
|---|---|---|
| ![Replaced](screenshots/04_replaced.png) | ![Report](screenshots/05_test_report.png) | ![Report end](screenshots/06_test_report_end.png) |

## Build & run

Open in Android Studio and press **Run**, or:

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

compileSdk/targetSdk 36, minSdk 26, Java 11 source level, AGP 8.11, Gradle 8.14.3. No third-party dependencies (AndroidX AppCompat only).
