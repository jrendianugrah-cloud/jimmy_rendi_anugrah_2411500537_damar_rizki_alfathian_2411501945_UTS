package com.ubl.gacoan_order_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvHasil;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvHasil = findViewById(R.id.tvHasil);
        btnShare = findViewById(R.id.btnShare);

        Intent intent = getIntent();

        String nama = intent.getStringExtra("nama");
        String hp = intent.getStringExtra("hp");
        String menu = intent.getStringExtra("menu");
        String level = intent.getStringExtra("level");
        String topping = intent.getStringExtra("topping");

        String hasil =
                "===== DETAIL PESANAN =====" +
                        "\n\nNama : " + nama +
                        "\nNomor HP : " + hp +
                        "\nMenu : " + menu +
                        "\nLevel : " + level +
                        "\nTopping : " + topping;

        tvHasil.setText(hasil);

        btnShare.setOnClickListener(v -> {

            Intent shareIntent =
                    new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    hasil
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Bagikan Pesanan"
            ));

        });

    }
}