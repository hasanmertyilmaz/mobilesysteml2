package com.mertyilmaz.lab2;

import android.util.Log;

import java.util.Locale;

/**
 * In-app test mechanism for Lamp and Bulb.
 *
 * Every mandatory scenario is verified with assertions; each assertion is
 * reported as PASS/FAIL both in the returned report (shown in the UI inside
 * a scrollable view) and in Logcat under the tag "LampTests".
 */
public class LampTestRunner {

    private static final String TAG = "LampTests";

    private final StringBuilder report = new StringBuilder();
    private int passed;
    private int failed;

    public String runAll() {
        report.setLength(0);
        passed = 0;
        failed = 0;

        line("=== Lamp & Bulb test report ===");

        scenario1TurnOnAndOff();
        scenario2BrightenTo10();
        scenario3BrightenAbove10();
        scenario4DimTo0();
        scenario5ReplaceWhileOff();
        scenario6ReplaceWhileOn();
        scenario7TurnOnWithBurnedBulb();

        line("");
        line(String.format(Locale.US, "=== RESULT: %d/%d checks passed, %d failed ===",
                passed, passed + failed, failed));
        line(failed == 0 ? "ALL TESTS PASSED" : "SOME TESTS FAILED");
        return report.toString();
    }

    // --- mandatory scenarios ---------------------------------------------

    private void scenario1TurnOnAndOff() {
        section("[1] Turn lamp on and off");
        Lamp lamp = new Lamp();
        check("new lamp is off", !lamp.isOn());
        check("new lamp has intensity 0", lamp.getIntensity() == 0);
        check("new lamp is not shining", !lamp.isShining());

        lamp.turnOn();
        check("after turnOn() lamp is on", lamp.isOn());
        check("after turnOn() intensity is 1", lamp.getIntensity() == 1);
        check("after turnOn() lamp is shining", lamp.isShining());

        lamp.turnOff();
        check("after turnOff() lamp is off", !lamp.isOn());
        check("after turnOff() intensity is 0", lamp.getIntensity() == 0);
        check("after turnOff() lamp is not shining", !lamp.isShining());
    }

    private void scenario2BrightenTo10() {
        section("[2] Brighten to 10");
        Lamp lamp = new Lamp();
        lamp.brighten();
        check("brighten() on an off lamp does nothing",
                !lamp.isOn() && lamp.getIntensity() == 0);

        lamp.turnOn();                                // intensity 1
        for (int i = 0; i < 9; i++) lamp.brighten();  // 1 -> 10
        check("intensity reached 10", lamp.getIntensity() == 10);
        check("lamp is still on", lamp.isOn());
        check("lamp is shining at intensity 10", lamp.isShining());
        check("bulb is not burned at intensity 10", !lamp.isBulbBurned());
    }

    private void scenario3BrightenAbove10() {
        section("[3] Brighten above 10 -> bulb burns, lamp turns off");
        Lamp lamp = lampAtIntensity10();
        lamp.brighten(); // would become 11 -> bulb burns
        check("bulb is burned", lamp.isBulbBurned());
        check("lamp turned off", !lamp.isOn());
        check("intensity reset to 0", lamp.getIntensity() == 0);
        check("lamp is not shining", !lamp.isShining());
    }

    private void scenario4DimTo0() {
        section("[4] Dim to 0 -> lamp turns off");
        Lamp lamp = new Lamp();
        lamp.dim();
        check("dim() on an off lamp does nothing",
                !lamp.isOn() && lamp.getIntensity() == 0);

        lamp.turnOn();   // intensity 1
        lamp.brighten(); // 2
        lamp.dim();      // 1
        check("dim 2 -> 1 keeps the lamp on", lamp.isOn() && lamp.getIntensity() == 1);
        lamp.dim();      // 0 -> off
        check("dim to 0 turns the lamp off", !lamp.isOn());
        check("intensity is 0", lamp.getIntensity() == 0);
        check("lamp is not shining", !lamp.isShining());
    }

    private void scenario5ReplaceWhileOff() {
        section("[5] Replace bulb while lamp is off -> success");
        Lamp lamp = new Lamp();
        check("replaceBulb() on an off lamp returns true", lamp.replaceBulb());

        Lamp burned = burnedLamp();
        check("replaceBulb() succeeds for an off lamp with a burned bulb",
                burned.replaceBulb());
        check("bulb is no longer burned after replacement", !burned.isBulbBurned());
        burned.turnOn();
        check("lamp shines again with the new bulb", burned.isShining());
    }

    private void scenario6ReplaceWhileOn() {
        section("[6] Replace bulb while lamp is on -> failure");
        Lamp lamp = new Lamp();
        lamp.turnOn();
        check("replaceBulb() on an on lamp returns false", !lamp.replaceBulb());
        check("lamp stays on and keeps shining", lamp.isOn() && lamp.isShining());
    }

    private void scenario7TurnOnWithBurnedBulb() {
        section("[7] Turn on lamp with burned bulb -> no light");
        Lamp lamp = burnedLamp();
        lamp.turnOn();
        check("bulb is burned", lamp.isBulbBurned());
        check("lamp produces no light", !lamp.isShining());
        check("lamp did not turn on", !lamp.isOn());
        check("intensity stayed 0", lamp.getIntensity() == 0);
    }

    // --- helpers ----------------------------------------------------------

    /** Returns a lamp turned on and brightened to exactly 10. */
    private Lamp lampAtIntensity10() {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        for (int i = 0; i < 9; i++) lamp.brighten();
        return lamp;
    }

    /** Returns an off lamp whose bulb was burned by exceeding the maximum intensity. */
    private Lamp burnedLamp() {
        Lamp lamp = lampAtIntensity10();
        lamp.brighten(); // burns the bulb, lamp turns off
        return lamp;
    }

    private void section(String title) {
        line("");
        line(title);
    }

    private void check(String description, boolean condition) {
        if (condition) passed++; else failed++;
        line((condition ? "  PASS  " : "  FAIL  ") + description);
    }

    private void line(String text) {
        report.append(text).append('\n');
        if (!text.isEmpty()) {
            Log.d(TAG, text);
        }
    }
}
