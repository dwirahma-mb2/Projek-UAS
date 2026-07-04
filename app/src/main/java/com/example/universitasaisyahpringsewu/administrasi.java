package com.example.universitasaisyahpringsewu;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class administrasi extends AppCompatActivity {

    TextView tvStatusUkt;
    Button btnBayarUkt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_administrasi);

        tvStatusUkt = findViewById(R.id.StatusUkt);
        btnBayarUkt = findViewById(R.id.btnBayarUkt);

        updateStatusUkt();

        btnBayarUkt.setOnClickListener(v -> {
            startActivity(new android.content.Intent(administrasi.this, pembayaran_ukt.class));
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatusUkt();
    }

    private void updateStatusUkt() {
        SharedPreferences prefs = getSharedPreferences("UKT_PREF", MODE_PRIVATE);
        boolean statusLunas = prefs.getBoolean("status_ukt", false);

        if (statusLunas) {
            tvStatusUkt.setText(": LUNAS");
            tvStatusUkt.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            btnBayarUkt.setEnabled(false);
            btnBayarUkt.setText("Pembayaran Lunas");
        } else {
            tvStatusUkt.setText(": BELUM LUNAS");
            btnBayarUkt.setEnabled(true);
            btnBayarUkt.setText("Bayar UKT");
        }
    }
}
