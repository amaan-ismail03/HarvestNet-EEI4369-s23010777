package com.s23010777.harvestnet;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

// This activity allows the user to input a starting and ending location
// and opens Google Maps to show the path between them.
public class SearchResourceSuppliers  extends AppCompatActivity {

    // UI components
    private EditText editTextStart;
    private EditText editTextEnd;
    private Button btnGetPath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_resource_suppliers);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.search_resource_suppliers), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI elements
        editTextStart = findViewById(R.id.editTextStart);
        editTextEnd = findViewById(R.id.editTextEnd);
        btnGetPath = findViewById(R.id.btnGetPath);

        // Button click listener to get directions
        btnGetPath.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String startingPoint = editTextStart.getText().toString();
                String endPoint = editTextEnd.getText().toString();

                // Validate that both fields are filled
                if (startingPoint.equals("") || endPoint.equals("")) {
                    Toast.makeText(SearchResourceSuppliers.this, "Please enter a starting location & destination", Toast.LENGTH_SHORT).show();
                } else {
                    // Call method to launch Google Maps with directions
                    getPath(startingPoint, endPoint);
                }
            }
        });
    }

    // Method to build the URI and launch Google Maps with directions
    public void getPath(String startingPoint, String endPoint) {
        try {
            Uri uri = Uri.parse("https://www.google.com/maps/dir/"+ startingPoint + "/" + endPoint);
            Intent intent = new Intent(Intent.ACTION_VIEW,uri);
            intent.setPackage("com.google.android.apps.maps");
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
        catch (ActivityNotFoundException exception) {
            // If Google Maps app isn't installed, redirect to Play Store
            Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps&hl=en");
            Intent intent = new Intent(Intent.ACTION_VIEW,uri);
            intent.setPackage("com.google.android.apps.maps");
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
    }
}