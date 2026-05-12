package com.ubl.gacoan_order_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnPesanan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPesanan = findViewById(R.id.btnPesanan);

        btnPesanan.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            OrderActivity.class);

            startActivity(intent);

        });

    }
}