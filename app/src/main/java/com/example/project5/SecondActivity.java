package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textHitung, textHasil;
    private String hitung;
    private double hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        // Initialize Views
        textHitung = findViewById(R.id.textHitung);
        textHasil  = findViewById(R.id.textHasil);

        // Ambil intent
        Intent intent = getIntent();

        // Ambil String operator & angka
        if (intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
            hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            textHitung.setText(hitung + " =");
        }

        // Ambil hasil perhitungan
        if (intent.hasExtra(MainActivity.EXTRA_HASIL)) {
            hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);

            // Jika pembagian, tampilkan double
            if (hitung != null && hitung.contains("/")) {
                textHasil.setText(String.valueOf(hasil));
            }
            // Selain pembagian, tampilkan sebagai integer (tanpa koma)
            else {
                textHasil.setText(String.valueOf((int) hasil));
            }
        }
    }
}