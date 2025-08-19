package com.s23010777.harvestnet;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.database.Cursor;
import android.app.AlertDialog;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityLogging extends AppCompatActivity {
    DatabaseHelper myDb;  // Unified database helper instance

    EditText editHarvestName, editHarvestAmount, editHarvestId;
    Button btnInsertHarvest, btnViewHarvests, btnUpdateHarvest, btnDeleteHarvest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_logging);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize database
        myDb = new DatabaseHelper(this);

        // Link UI
        editHarvestName = findViewById(R.id.editHarvestName);
        editHarvestAmount = findViewById(R.id.editHarvestAmount);
        editHarvestId = findViewById(R.id.editHarvestId);

        btnInsertHarvest = findViewById(R.id.btnInsertHarvest);
        btnViewHarvests = findViewById(R.id.btnViewHarvests);
        btnUpdateHarvest = findViewById(R.id.btnUpdateHarvest);
        btnDeleteHarvest = findViewById(R.id.btnDeleteHarvest);

        insertHarvest();
        viewHarvests();
        updateHarvest();
        deleteHarvest();
    }

    // Insert new harvest record
    public void insertHarvest() {
        btnInsertHarvest.setOnClickListener(v -> {
            String name = editHarvestName.getText().toString().trim();
            String amount = editHarvestAmount.getText().toString().trim();

            if (name.isEmpty() || amount.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_LONG).show();
                if (name.isEmpty()) editHarvestName.setError("Required");
                if (amount.isEmpty()) editHarvestAmount.setError("Required");
                return;
            }

            boolean inserted = myDb.insertHarvest(name, amount);

            if (inserted) {
                Toast.makeText(ActivityLogging.this, "Harvest Logged Successfully", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ActivityLogging.this, "Failed to Log Harvest", Toast.LENGTH_LONG).show();
            }
        });
    }

    // View all harvest records
    public void viewHarvests() {
        btnViewHarvests.setOnClickListener(v -> {
            Cursor results = myDb.getAllHarvests();

            if (results.getCount() == 0) {
                showAlert("Error", "No harvest data found");
                return;
            }

            StringBuilder buffer = new StringBuilder();
            while (results.moveToNext()) {
                buffer.append("Harvest ID: ").append(results.getString(0)).append("\n");
                buffer.append("Harvest Name: ").append(results.getString(1)).append("\n");
                buffer.append("Harvest Amount (kg): ").append(results.getString(2)).append("\n");
                buffer.append("Date Logged: ").append(results.getString(3)).append("\n\n");
            }

            results.close();

            showAlert("Harvest Logs", buffer.toString());
        });
    }

    // Update harvest record
    public void updateHarvest() {
        btnUpdateHarvest.setOnClickListener(v -> {
            String id = editHarvestId.getText().toString().trim();
            String name = editHarvestName.getText().toString().trim();
            String amount = editHarvestAmount.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || amount.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_LONG).show();
                if (id.isEmpty()) editHarvestId.setError("Required");
                if (name.isEmpty()) editHarvestName.setError("Required");
                if (amount.isEmpty()) editHarvestAmount.setError("Required");
                return;
            }

            boolean updated = myDb.updateHarvest(id, name, amount);

            if (updated) {
                Toast.makeText(ActivityLogging.this, "Harvest Updated Successfully", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ActivityLogging.this, "Update Failed", Toast.LENGTH_LONG).show();
            }
        });
    }

    // Delete harvest record
    public void deleteHarvest() {
        btnDeleteHarvest.setOnClickListener(v -> {
            String id = editHarvestId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Please enter a Harvest ID to delete", Toast.LENGTH_LONG).show();
                editHarvestId.setError("Required");
                return;
            }

            int deletedRows = myDb.deleteHarvest(id);

            if (deletedRows > 0) {
                Toast.makeText(ActivityLogging.this, "Harvest Deleted", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ActivityLogging.this, "No record found with that ID", Toast.LENGTH_LONG).show();
            }
        });
    }

    // Show alert dialog
    public void showAlert(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setCancelable(true)
                .show();
    }
}