package com.example.universitasaisyahpringsewu;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.universitasaisyahpringsewu.api.ApiClient;
import com.example.universitasaisyahpringsewu.api.ApiInterface;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class absensi extends AppCompatActivity {

    Spinner spinnerDosen;
    EditText etPertemuan;
    RadioGroup rgKehadiran;
    Button btnSimpan;
    TextView tvMatkul, tvSks, tvHasilAbsensi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_absensi);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ===== INISIALISASI =====
        spinnerDosen = findViewById(R.id.spinnerDosen);
        etPertemuan = findViewById(R.id.etPertemuan);
        rgKehadiran = findViewById(R.id.rgKehadiran);
        btnSimpan = findViewById(R.id.SimpanAbsensi);

        tvMatkul = findViewById(R.id.tvMatkul);
        tvSks = findViewById(R.id.tvSks);
        tvHasilAbsensi = findViewById(R.id.tvHasilAbsensi);

        // ===== DATA DOSEN =====
        String[] dosen = {
                "Pilih Dosen",
                "Ratna Sari, M.Kom",
                "Dr. Ir. Zulkifli, S.T., M.Kom",
                "Dr. Sc. Ir. Agus Wantoro, S.Kom., M.Kom.",
                "Tahta Herdian Andika, S.Kom., M.T.I"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, dosen);
        spinnerDosen.setAdapter(adapter);

        // ===== EVENT PILIH DOSEN =====
        spinnerDosen.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                if (position == 0) {
                    tvMatkul.setText("Mata Kuliah : -");
                    tvSks.setText("SKS : -");
                } else if (position == 1) {
                    tvMatkul.setText("Mata Kuliah : Mobile Programming");
                    tvSks.setText("SKS : 3");
                } else if (position == 2) {
                    tvMatkul.setText("Mata Kuliah : Pemrograman Web");
                    tvSks.setText("SKS : 3");
                } else if (position == 3) {
                    tvMatkul.setText("Mata Kuliah : Expert System");
                    tvSks.setText("SKS : 3");
                } else {
                    tvMatkul.setText("Mata Kuliah : Kecerdasan Digital");
                    tvSks.setText("SKS : 3");
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        // ===== SIMPAN ABSENSI =====
        btnSimpan.setOnClickListener(v -> {

            if (spinnerDosen.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Pilih dosen terlebih dahulu", Toast.LENGTH_SHORT).show();
                return;
            }

            if (etPertemuan.getText().toString().isEmpty()) {
                Toast.makeText(this, "Isi pertemuan ke-", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedId = rgKehadiran.getCheckedRadioButtonId();
            if (checkedId == -1) {
                Toast.makeText(this, "Pilih status kehadiran", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rb = findViewById(checkedId);

            //============================
            // DATA YANG AKAN DIKIRIM
            //============================

            String npm = "221150001";
            String nama = "Lulu Anjeli";

            String namadosen = spinnerDosen.getSelectedItem().toString();

            String mk = "";

            switch (spinnerDosen.getSelectedItemPosition()) {

                case 1:
                    mk = "Mobile Programming";
                    break;

                case 2:
                    mk = "Pemrograman Web";
                    break;

                case 3:
                    mk = "Expert System";
                    break;

                case 4:
                    mk = "Kecerdasan Digital";
                    break;
            }

            final String mataKuliah = mk;
            final int sks = 3;

            int pertemuan = Integer.parseInt(etPertemuan.getText().toString());

            String status = rb.getText().toString();

            //============================
            // PANGGIL API
            //============================

            ApiInterface api = ApiClient.getClient().create(ApiInterface.class);

            Call<Object> call = api.simpanAbsensi(
                    npm,
                    nama,
                    mataKuliah,
                    namadosen,
                    sks,
                    pertemuan,
                    status
            );

            call.enqueue(new Callback<Object>() {

                @Override
                public void onResponse(Call<Object> call, Response<Object> response) {

                    if (response.isSuccessful()) {

                        Toast.makeText(absensi.this,
                                "Absensi berhasil disimpan",
                                Toast.LENGTH_SHORT).show();

                        String hasil =
                                "Absensi Berhasil Disimpan\n\n" +
                                        "Dosen : " + namadosen + "\n" +
                                        "Mata Kuliah : " + mataKuliah + "\n" +
                                        "SKS : " + sks + "\n" +
                                        "Pertemuan : " + pertemuan + "\n" +
                                        "Status : " + status;

                        tvHasilAbsensi.setText(hasil);
                        tvHasilAbsensi.setVisibility(View.VISIBLE);

                    } else {

                        Toast.makeText(absensi.this,
                                "Gagal menyimpan ke database",
                                Toast.LENGTH_SHORT).show();

                    }

                }

                @Override
                public void onFailure(Call<Object> call, Throwable t) {

                    Toast.makeText(absensi.this,
                            "Error : " + t.getMessage(),
                            Toast.LENGTH_LONG).show();

                }

            });

        });
    }
}
