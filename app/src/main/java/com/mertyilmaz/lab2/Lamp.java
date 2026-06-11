package com.mertyilmaz.lab2;

/**
 * A lamp with a replaceable bulb and light intensity in range 0..10.
 *
 * State consistency invariants (kept by every method):
 * - lamp off  => intensity == 0 and bulb off
 * - intensity == 0 => lamp off
 * - a burned bulb never shines
 */
public class Lamp {

    private static final int MAX_INTENSITY = 10;

    private boolean isOn;
    private int intensity; // 0..10
    private Bulb bulb;

    public Lamp() {
        bulb = new Bulb();
    }

    public void turnOn() {
        if (bulb.isBurned()) {
            // The lamp must not produce light and the bulb remains off,
            // so the lamp stays off and intensity stays 0.
            return;
        }
        isOn = true;
        if (intensity == 0) {
            intensity = 1;
        }
        bulb.turnOn();
    }

    public void turnOff() {
        isOn = false;
        intensity = 0;
        bulb.turnOff();
    }

    public void brighten() {
        if (!isOn) {
            return; // works only if the lamp is on
        }
        if (intensity + 1 > MAX_INTENSITY) {
            // Exceeding the maximum burns the bulb and shuts everything down.
            bulb.burnOut();
            isOn = false;
            intensity = 0;
        } else {
            intensity++;
        }
    }

    public void dim() {
        if (!isOn) {
            return; // works only if the lamp is on
        }
        intensity--;
        if (intensity <= 0) {
            intensity = 0;
            isOn = false;
            bulb.turnOff();
        }
    }

    public boolean replaceBulb() {
        if (isOn) {
            return false; // allowed only if the lamp is off
        }
        bulb = new Bulb();
        return true;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean isShining() {
        return isOn && intensity > 0 && bulb.isOn();
    }

    public boolean isBulbBurned() {
        return bulb.isBurned();
    }

    public int getIntensity() {
        return intensity;
    }
}
