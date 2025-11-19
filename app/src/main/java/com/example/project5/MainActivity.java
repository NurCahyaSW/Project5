package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editBil1, editBil2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editBil1 = findViewById(R.id.editBil1);
        editBil2 = findViewById(R.id.editBil2);
    }

    public void tambah(View view) {
        int bil1 = Integer.parseInt(editBil1.getText().toString());
        int bil2 = Integer.parseInt(editBil2.getText().toString());
        int hasil = bil1 + bil2;

        String operasi = bil1 + " + " + bil2;
        openSecond(operasi, hasil);
    }

    public void kurang(View view) {
        int bil1 = Integer.parseInt(editBil1.getText().toString());
        int bil2 = Integer.parseInt(editBil2.getText().toString());
        int hasil = bil1 - bil2;

        String operasi = bil1 + " - " + bil2;
        openSecond(operasi, hasil);
    }

    public void kali(View view) {
        int bil1 = Integer.parseInt(editBil1.getText().toString());
        int bil2 = Integer.parseInt(editBil2.getText().toString());
        int hasil = bil1 * bil2;

        String operasi = bil1 + " × " + bil2;
        openSecond(operasi, hasil);
    }

    public void bagi(View view) {
        int bil1 = Integer.parseInt(editBil1.getText().toString());
        int bil2 = Integer.parseInt(editBil2.getText().toString());

        if (bil2 == 0) {
            editBil2.setError("Tidak bisa bagi dengan 0");
            return;
        }

        int hasil = bil1 / bil2;
        String operasi = bil1 + " ÷ " + bil2;
        openSecond(operasi, hasil);
    }

    private void openSecond(String hitung, int hasil) {
        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, (double) hasil);
        startActivity(intent);
    }
}