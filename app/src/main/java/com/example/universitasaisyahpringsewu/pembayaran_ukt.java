package com.example.universitasaisyahpringsewu;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.universitasaisyahpringsewu.api.ApiClient;
import com.example.universitasaisyahpringsewu.api.ApiInterface;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class pembayaran_ukt extends AppCompatActivity {

    Spinner spinnerMetode;
    TextView tvInfoRekening;
    Button btnSubmit;
    TextView txtNpm, txtNama, txtSemester, txtTahunAkademik;

    String[] metodePembayaran = {
            "Pilih Metode Pembayaran",
            "Bank BRI - 1234 5678 9012",
            "Bank BNI - 9876 5432 1098",
            "Bank Mandiri - 1111 2222 3333",
            "DANA - 0812-3456-7890",
            "OVO - 0813-9876-5432"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pembayaran_ukt);

        spinnerMetode = findViewById(R.id.spinnerMetode);
        tvInfoRekening = findViewById(R.id.tvInfoRekening);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtNama = findViewById(R.id.txtNama);
        txtNpm = findViewById(R.id.txtNpm);
        txtSemester = findViewById(R.id.txtSemester);
        txtTahunAkademik = findViewById(R.id.txtTahunAkademik);

        // Adapter Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                metodePembayaran
        );
        spinnerMetode.setAdapter(adapter);

        // Listener Spinner
        spinnerMetode.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position == 0) {
                    tvInfoRekening.setText("Silakan pilih metode pembayaran");
                } else {
                    tvInfoRekening.setText("Silakan transfer ke:\n" + metodePembayaran[position]);
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        // Tombol Submit
        btnSubmit.setOnClickListener(v -> {

            // Validasi Spinner
            if (spinnerMetode.getSelectedItemPosition() == 0) {
                Toast.makeText(this,
                        "Pilih metode pembayaran terlebih dahulu",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            //==============================
            // DATA PEMBAYARAN
            //==============================

            String npm = txtNpm.getText().toString();
            String nama = txtNama.getText().toString();

            int nominal = 3500000;

            String semester = txtSemester.getText().toString();

            String tahunAkademik = txtTahunAkademik.getText().toString();

            String metode = spinnerMetode.getSelectedItem().toString();

            String status = "Lunas";

            //==============================
            // KIRIM KE DATABASE
            //==============================

            ApiInterface api = ApiClient.getClient().create(ApiInterface.class);

            Call<Object> call = api.simpanPembayaran(
                    npm,
                    nama,
                    nominal,
                    semester,
                    tahunAkademik,
                    metode,
                    status
            );

            call.enqueue(new Callback<Object>() {

                @Override
                public void onResponse(Call<Object> call, Response<Object> response) {

                    if (response.isSuccessful()) {

                        // Simpan status UKT
                        SharedPreferences prefs =
                                getSharedPreferences("UKT_PREF", MODE_PRIVATE);

                        prefs.edit()
                                .putBoolean("status_ukt", true)
                                .apply();

                        // Tampilkan Notifikasi
                        NotifikasiFragment fragment =
                                NotifikasiFragment.newInstance(
                                        "Pembayaran UKT berhasil dikonfirmasi!"
                                );

                        fragment.setCancelable(false);

                        fragment.show(getSupportFragmentManager(), "notifikasi");

                    } else {

                        Toast.makeText(pembayaran_ukt.this,
                                "Gagal menyimpan pembayaran",
                                Toast.LENGTH_SHORT).show();

                    }

                }

                @Override
                public void onFailure(Call<Object> call, Throwable t) {

                    Toast.makeText(pembayaran_ukt.this,
                            "Error : " + t.getMessage(),
                            Toast.LENGTH_LONG).show();

                }

            });

        });
    }
}