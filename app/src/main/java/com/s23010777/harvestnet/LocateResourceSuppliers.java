package com.s23010777.harvestnet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

// This activity displays a map and lets users view resource suppliers in different regions
public class LocateResourceSuppliers extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;
    private SupportMapFragment mapFragment;
    private Button btnSearchSuppliers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_locate_resource_suppliers);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.locate_resource_suppliers), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize TextViews
        TextView textLocation1 = findViewById(R.id.textLocation1);
        TextView textLocation2 = findViewById(R.id.textLocation2);
        TextView textLocation3 = findViewById(R.id.textLocation3);

        // Initialize Map Fragment
        mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        View mapView = findViewById(R.id.map);
        if (mapView != null) {
            mapView.setVisibility(View.GONE); // Hide map initially
        }

        // Text click handlers to show different locations
        textLocation1.setOnClickListener(v ->
                showMap(6.773696499166042, 79.92418220904158, "Golden Harvest"));

        textLocation2.setOnClickListener(v ->
                showMap(6.8957396482217, 79.92374932253576, "Agro Mart - Fertilizer"));

        textLocation3.setOnClickListener(v ->
                showMap(6.827777316276034, 79.95410369554892, "CS Agro - Garden Center"));

        // Search Suppliers button
        btnSearchSuppliers = findViewById(R.id.btnSearchSuppliers);
        btnSearchSuppliers.setOnClickListener(v -> {
            Intent intent = new Intent(LocateResourceSuppliers.this, SearchResourceSuppliers.class);
            startActivity(intent);
        });
    }

    private void showMap(double lat, double lng, String label) {
        findViewById(R.id.map).setVisibility(View.VISIBLE);
        mapFragment.getMapAsync(googleMap -> {
            myMap = googleMap;
            LatLng location = new LatLng(lat, lng);
            myMap.clear(); // Clear previous markers
            myMap.addMarker(new MarkerOptions().position(location).title(label));
            myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 18f));
            myMap.getUiSettings().setZoomControlsEnabled(true);
        });
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        // Optional: first-time setup when map is loaded
        myMap = googleMap;
    }
}