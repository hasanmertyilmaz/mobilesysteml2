package com.mertyilmaz.lab2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Runs all mandatory test scenarios and shows the PASS/FAIL report in a
 * scrollable view. The same report is written to Logcat (tag "LampTests").
 */
public class TestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        TextView textReport = findViewById(R.id.textReport);
        textReport.setText(new LampTestRunner().runAll());
    }
}
