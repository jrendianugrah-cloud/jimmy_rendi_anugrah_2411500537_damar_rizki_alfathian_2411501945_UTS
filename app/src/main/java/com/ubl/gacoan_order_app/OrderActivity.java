package com.ubl.gacoan_order_app;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    EditText etNama, etHp;

    RadioGroup rgLevel;

    Button btnPesan;

    // MENU

    CheckBox cbMieGacoan, cbMieHompimpa, cbMieSuit;

    CheckBox cbPangsit, cbLumpia,
            cbUdangKeju, cbUdangRambutan;

    CheckBox cbGobak, cbTea,
            cbLemon, cbMilo, cbAir;

    // TOPPING

    CheckBox cbBakso, cbKeju;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etNama = findViewById(R.id.etNama);
        etHp = findViewById(R.id.etHp);

        rgLevel = findViewById(R.id.rgLevel);

        btnPesan = findViewById(R.id.btnPesan);

        // MENU MIE

        cbMieGacoan =
                findViewById(R.id.cbMieGacoan);

        cbMieHompimpa =
                findViewById(R.id.cbMieHompimpa);

        cbMieSuit =
                findViewById(R.id.cbMieSuit);

        // DIMSUM

        cbPangsit =
                findViewById(R.id.cbPangsit);

        cbLumpia =
                findViewById(R.id.cbLumpia);

        cbUdangKeju =
                findViewById(R.id.cbUdangKeju);

        cbUdangRambutan =
                findViewById(R.id.cbUdangRambutan);

        // MINUMAN

        cbGobak =
                findViewById(R.id.cbGobak);

        cbTea =
                findViewById(R.id.cbTea);

        cbLemon =
                findViewById(R.id.cbLemon);

        cbMilo =
                findViewById(R.id.cbMilo);

        cbAir =
                findViewById(R.id.cbAir);

        // TOPPING

        cbBakso =
                findViewById(R.id.cbBakso);

        cbKeju =
                findViewById(R.id.cbKeju);

        btnPesan.setOnClickListener(v -> {

            String nama =
                    etNama.getText().toString().trim();

            String hp =
                    etHp.getText().toString().trim();

            if (nama.isEmpty()) {

                etNama.setError("Nama wajib diisi");

                return;
            }

            if (hp.isEmpty()) {

                etHp.setError("Nomor HP wajib diisi");

                return;
            }

            int selectedId =
                    rgLevel.getCheckedRadioButtonId();

            if (selectedId == -1) {
                return;
            }

            RadioButton rbLevel =
                    findViewById(selectedId);

            String level =
                    rbLevel.getText().toString();

            // MENU

            String menu = "";

            if (cbMieGacoan.isChecked()) {
                menu += "Mie Gacoan\n";
            }

            if (cbMieHompimpa.isChecked()) {
                menu += "Mie Hompimpa\n";
            }

            if (cbMieSuit.isChecked()) {
                menu += "Mie Suit\n";
            }

            if (cbPangsit.isChecked()) {
                menu += "Pangsit Goreng\n";
            }

            if (cbLumpia.isChecked()) {
                menu += "Lumpia Udang\n";
            }

            if (cbUdangKeju.isChecked()) {
                menu += "Udang Keju\n";
            }

            if (cbUdangRambutan.isChecked()) {
                menu += "Udang Rambutan\n";
            }

            if (cbGobak.isChecked()) {
                menu += "Es Gobak Sodor\n";
            }

            if (cbTea.isChecked()) {
                menu += "Tea\n";
            }

            if (cbLemon.isChecked()) {
                menu += "Lemon Tea\n";
            }

            if (cbMilo.isChecked()) {
                menu += "Milo\n";
            }

            if (cbAir.isChecked()) {
                menu += "Air Mineral\n";
            }

            // TOPPING

            String topping = "";

            if (cbBakso.isChecked()) {
                topping += "Bakso ";
            }

            if (cbKeju.isChecked()) {
                topping += "Keju ";
            }

            SharedPreferences preferences =
                    getSharedPreferences(
                            "DATA_PESANAN",
                            MODE_PRIVATE
                    );

            SharedPreferences.Editor editor =
                    preferences.edit();

            editor.putString("nama", nama);

            editor.putString("menu", menu);

            editor.apply();

            Intent intent =
                    new Intent(
                            OrderActivity.this,
                            ResultActivity.class
                    );

            intent.putExtra("nama", nama);

            intent.putExtra("hp", hp);

            intent.putExtra("menu", menu);

            intent.putExtra("level", level);

            intent.putExtra("topping", topping);

            startActivity(intent);

        });

    }
}