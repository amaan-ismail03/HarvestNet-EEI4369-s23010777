package com.s23010777.harvestnet;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ManageOrderReservation extends AppCompatActivity {

    DatabaseHelper orderDb;
    Button btnViewReservation, btnUpdateReservation, btnDeleteReservation;
    EditText editOrderId, editOrderType, editAmount, editBuyerName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_order_reservations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.manage_order_reservation), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        orderDb = new DatabaseHelper(this);

        editOrderId = findViewById(R.id.editOrderId);
        editOrderType = findViewById(R.id.editOrderType);
        editAmount = findViewById(R.id.editAmount);
        editBuyerName = findViewById(R.id.editBuyerName);

        btnViewReservation = findViewById(R.id.btnViewReservation);
        btnUpdateReservation = findViewById(R.id.btnUpdateReservation);
        btnDeleteReservation = findViewById(R.id.btnDeleteReservation);

        viewOrders();      // View all orders
        updateOrder();     // Update existing order
        deleteOrder();     // Delete an order

    }

    public void viewOrders() {
        btnViewReservation.setOnClickListener(v -> {
            Cursor results = orderDb.getAllOrders();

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
        });
    }

    // Updates an order record based on Order ID
    public void updateOrder() {
        btnUpdateReservation.setOnClickListener(v -> {
            String orderId = editOrderId.getText().toString().trim();
            String orderType = editOrderType.getText().toString().trim();
            String amount = editAmount.getText().toString().trim();
            String buyerName = editBuyerName.getText().toString().trim();

            if (orderId.isEmpty()) {
                editOrderId.setError("Order ID required");
                return;
            }
            if (orderType.isEmpty()) {
                editOrderType.setError("Order Type required");
                return;
            }
            if (amount.isEmpty()) {
                editAmount.setError("Amount required");
                return;
            }
            if (buyerName.isEmpty()) {
                editBuyerName.setError("Buyer Name required");
                return;
            }

            boolean isUpdated = orderDb.updateOrder(orderId, orderType, amount, buyerName);

            if (isUpdated) {
                Toast.makeText(ManageOrderReservation.this, "Order Updated Successfully", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ManageOrderReservation.this, "Order Update Failed", Toast.LENGTH_LONG).show();
            }
        });
    }

    // Deletes an order record based on Order ID
    public void deleteOrder() {
        btnDeleteReservation.setOnClickListener(v -> {
            String orderId = editOrderId.getText().toString().trim();

            if (orderId.isEmpty()) {
                editOrderId.setError("Order ID required");
                return;
            }

            int deletedRows = orderDb.deleteOrder(orderId);

            if (deletedRows > 0) {
                Toast.makeText(ManageOrderReservation.this, "Order Deleted Successfully", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ManageOrderReservation.this, "No matching order found to delete", Toast.LENGTH_LONG).show();
            }
        });
    }

    // Shows an alert dialog with a title and message
    public void showAlert(String title, String message) {
        new AlertDialog.Builder(this)
                .setCancelable(true)
                .setTitle(title)
                .setMessage(message)
                .show();
    }
}