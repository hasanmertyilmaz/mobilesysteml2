package com.mertyilmaz.lab2;

/*
 * Name: Hasan Yilmaz
 * Student ID: 56505
 * Lab: 2
 * Course: Introduction to Mobile Systems
 */

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Interactive demo of the Lamp/Bulb classes. The buttons call the public API
 * of Lamp and the status panel always reflects the current state, so every
 * rule (burning, dimming to zero, replace rules) can be tried by hand.
 * "Run tests" opens the scrollable PASS/FAIL report of all mandatory scenarios.
 */
public class MainActivity extends AppCompatActivity {

    private final Lamp lamp = new Lamp();

    private TextView textBulbIcon;
    private TextView textStatus;
    private TextView textMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textBulbIcon = findViewById(R.id.textBulbIcon);
        textStatus = findViewById(R.id.textStatus);
        textMessage = findViewById(R.id.textMessage);

        findViewById(R.id.buttonTurnOn).setOnClickListener(v -> {
            boolean burned = lamp.isBulbBurned();
            lamp.turnOn();
            render(burned ? getString(R.string.msg_burned_no_light)
                          : getString(R.string.msg_turned_on));
        });

        findViewById(R.id.buttonTurnOff).setOnClickListener(v -> {
            lamp.turnOff();
            render(getString(R.string.msg_turned_off));
        });

        findViewById(R.id.buttonBrighten).setOnClickListener(v -> {
            if (!lamp.isOn()) {
                lamp.brighten(); // has no effect, demonstrated on purpose
                render(getString(R.string.msg_needs_on));
                return;
            }
            boolean burnedBefore = lamp.isBulbBurned();
            lamp.brighten();
            if (!burnedBefore && lamp.isBulbBurned()) {
                render(getString(R.string.msg_bulb_burned_out));
            } else {
                render(getString(R.string.msg_intensity_now, lamp.getIntensity()));
            }
        });

        findViewById(R.id.buttonDim).setOnClickListener(v -> {
            if (!lamp.isOn()) {
                lamp.dim(); // has no effect, demonstrated on purpose
                render(getString(R.string.msg_needs_on));
                return;
            }
            lamp.dim();
            render(lamp.isOn()
                    ? getString(R.string.msg_intensity_now, lamp.getIntensity())
                    : getString(R.string.msg_dimmed_off));
        });

        findViewById(R.id.buttonReplace).setOnClickListener(v -> {
            boolean ok = lamp.replaceBulb();
            render(ok ? getString(R.string.msg_replaced)
                      : getString(R.string.msg_replace_failed));
        });

        findViewById(R.id.buttonRunTests).setOnClickListener(v ->
                startActivity(new Intent(this, TestActivity.class)));

        render(getString(R.string.msg_welcome));
    }

    /** Refreshes the bulb icon, the status panel and the feedback message. */
    private void render(String message) {
        textBulbIcon.setAlpha(lamp.isShining()
                ? 0.25f + 0.075f * lamp.getIntensity()
                : 0.12f);

        String status = getString(R.string.status_lamp,
                        getString(lamp.isOn() ? R.string.state_on : R.string.state_off))
                + "\n" + getString(R.string.status_intensity, lamp.getIntensity())
                + "\n" + getString(R.string.status_bulb,
                        getString(lamp.isBulbBurned() ? R.string.state_burned : R.string.state_ok))
                + "\n" + getString(R.string.status_shining,
                        getString(lamp.isShining() ? R.string.state_yes : R.string.state_no));
        textStatus.setText(status);
        textMessage.setText(message);
    }
}
