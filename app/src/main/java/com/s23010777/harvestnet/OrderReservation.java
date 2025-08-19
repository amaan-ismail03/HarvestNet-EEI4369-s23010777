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

public class OrderReservation extends AppCompatActivity {
    DatabaseHelper orderDb;  // Database helper instance for orders

    EditText editOrderType, editAmount, editBuyerName;
    Button btnPlaceReservation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order_reservation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize the order database helper
        orderDb = new DatabaseHelper(this);

        // Link UI elements
        editOrderType = findViewById(R.id.editOrderType);
        editAmount = findViewById(R.id.editAmount);
        editBuyerName = findViewById(R.id.editBuyerName);

        btnPlaceReservation = findViewById(R.id.btnPlaceReservation);

        addOrder();        // Insert new order
    }

    // Adds a new order record to the database
    public void addOrder() {
        btnPlaceReservation.setOnClickListener(v -> {
            String orderType = editOrderType.getText().toString().trim();
            String amount = editAmount.getText().toString().trim();
            String buyerName = editBuyerName.getText().toString().trim();

            if (orderType.isEmpty() || amount.isEmpty() || buyerName.isEmpty()) {
                Toast.makeText(OrderReservation.this, "Please fill all fields before placing an order", Toast.LENGTH_LONG).show();
                return;
            }

            boolean isInserted = orderDb.insertOrder(orderType, amount, buyerName);

            if (isInserted) {
                Toast.makeText(OrderReservation.this, "Order Placed Successfully", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(OrderReservation.this, "Order Placement Failed", Toast.LENGTH_LONG).show();
            }
        });
    }
}