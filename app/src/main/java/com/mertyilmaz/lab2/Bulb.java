package com.mertyilmaz.lab2;

/**
 * A light bulb. A burned bulb can never shine: turnOn() has no effect on it.
 */
public class Bulb {

    private boolean isOn;
    private boolean isBurned;

    public void turnOn() {
        if (isBurned) {
            return; // a burned bulb stays off
        }
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean isBurned() {
        return isBurned;
    }

    /**
     * Burns the bulb out (called by Lamp when intensity would exceed 10).
     * Package-private on purpose: the required public API of Bulb stays
     * exactly as specified, but Lamp needs a way to burn the bulb.
     */
    void burnOut() {
        isBurned = true;
        isOn = false;
    }
}
