package com.s23010777.harvestnet;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// This class represents the dashboard screen for Farmers.
public class FarmersDashboard extends AppCompatActivity implements SensorEventListener {

    private TextView textView;              // Displays the ambient temperature
    private SensorManager sensorManager;    // Manages device sensors
    private Sensor temperature;             // Ambient temperature sensor
    private boolean temperatureSensorAvailable; // Flag to check if temperature sensor is available

    // Buttons for navigation
    private Button btnActivityLogging, btnLocateResourceSuppliers, btnReviewReservations, btnSignOut;

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_farmers_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Initialize database
        dbHelper = new DatabaseHelper(this);

        // Initialize temperature display
        textView = findViewById(R.id.txtTempLevel);

        // Set up sensor manager and check for ambient temperature sensor
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if(sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE) !=null){
            temperature = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
            temperatureSensorAvailable = true;
        }
        else {
            textView.setText("AMBIENT_TEMPERATURE is not available");
            temperatureSensorAvailable = false;
        }

        // Initialize and handle click for Activity Logging button
        btnActivityLogging = findViewById(R.id.btnActivityLogging);
        btnActivityLogging.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FarmersDashboard.this, ActivityLogging.class);
                startActivity(intent);
            }
        });

        // Initialize and handle click for Locate Resource Suppliers button
        btnLocateResourceSuppliers = findViewById(R.id.btnLocateResourceSuppliers);
        btnLocateResourceSuppliers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FarmersDashboard.this, LocateResourceSuppliers.class);
                startActivity(intent);
            }
        });

        // Initialize and handle click for Review Reservations button
        btnReviewReservations = findViewById(R.id.btnReviewReservations);
        btnReviewReservations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor results = dbHelper.getAllOrders();

                if (results.getCount() == 0) {
                    showAlert("Error", "No order data found");
                    return;
                }

                StringBuilder buffer = new StringBuilder();
                while (results.moveToNext()) {
                    buffer.append("Order ID: ").append(results.getString(0)).append("\n");
                    buffer.append("Order Type: ").append(results.getString(1)).append("\n");
                    buffer.append("Amount (kg): ").append(results.getString(2)).append("\n");
                    buffer.append("Buyer Name: ").append(results.getString(3)).append("\n");
                    buffer.append("Order Date: ").append(results.getString(4)).append("\n\n");
                }

                results.close();

                showAlert("Order Reservations", buffer.toString());
            }
        });

        btnSignOut = findViewById(R.id.btnSignOut);
        btnSignOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FarmersDashboard.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void showAlert(String title, String message) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setCancelable(true)
                .setPositiveButton("OK", null)
                .show();
    }

    // Called when the temperature sensor detects a new value
    @Override
    public void onSensorChanged(SensorEvent event) {
        textView.setText(event.values[0] + " °C");
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    // Register the temperature sensor listener when activity is in the foreground
    @Override
    protected void onResume() {
        super.onResume();
        if (temperatureSensorAvailable){
            sensorManager.registerListener(this, temperature, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    // Unregister the sensor listener when activity goes to the background
    @Override
    protected void onPause() {
        super.onPause();
        if (temperatureSensorAvailable){
            sensorManager.unregisterListener(this);
        }
    }
}