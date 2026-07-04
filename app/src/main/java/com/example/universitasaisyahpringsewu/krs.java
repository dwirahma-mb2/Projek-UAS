package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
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

public class krs extends AppCompatActivity {

    Button btnsimpankrs;
    TextView txtTotalSks;
    TextView txtNama, txtNpm, txtProdi, txtSemester;

    CheckBox cbMobile, cbWeb, cbExpert, cbDigital;

    int totalSks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_krs);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //INIT VIEW
        btnsimpankrs = findViewById(R.id.btnsimpankrs);
        txtTotalSks = findViewById(R.id.txtTotalSks);


        txtNama = findViewById(R.id.txtNama);
        txtNpm = findViewById(R.id.txtNpm);
        txtProdi = findViewById(R.id.txtProdi);
        txtSemester = findViewById(R.id.txtSemester);
        cbMobile = findViewById(R.id.cbMobile);
        cbWeb = findViewById(R.id.cbWeb);
        cbExpert = findViewById(R.id.cbExpert);
        cbDigital = findViewById(R.id.cbDigital);

        // LISTENER CHECKBOX
        setupCheckbox(cbMobile, 3);
        setupCheckbox(cbWeb, 3);
        setupCheckbox(cbExpert, 3);
        setupCheckbox(cbDigital, 3);


        SharedPreferences prefs =
                getSharedPreferences("USER_LOGIN", MODE_PRIVATE);

        txtNama.setText(prefs.getString("nama", ""));
        txtNpm.setText(prefs.getString("npm", ""));
        txtProdi.setText(prefs.getString("prodi", ""));
        txtSemester.setText(prefs.getString("semester", ""));
        // SIMPAN KRS
        btnsimpankrs.setOnClickListener(v -> {

            ApiInterface api = ApiClient.getClient().create(ApiInterface.class);

            // contoh sederhana dulu (1 mata kuliah dari checkbox Mobile)
            String npm = txtNpm.getText().toString();

            // cek checkbox Mobile
            if (cbMobile.isChecked()) {

                Call<Object> call = api.simpanKRS(

                        npm,
                        "Lulu Anjeli",
                        "Mobile Programming 1",
                        3,
                        "Ratna Sari, M.Kom",
                        "Diambil"
                );


                call.enqueue(new retrofit2.Callback<Object>() {
                    @Override
                    public void onResponse(Call<Object> call, retrofit2.Response<Object> response) {

                        if (response.isSuccessful()) {
                            Toast.makeText(krs.this,
                                    "KRS berhasil disimpan ke database",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(krs.this,
                                    "Gagal simpan KRS",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Object> call, Throwable t) {
                        Toast.makeText(krs.this,
                                "Error: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(krs.this,
                        "Pilih mata kuliah dulu",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
    // METHOD HITUNG SKS

    private void setupCheckbox(CheckBox checkBox, int sks) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                totalSks += sks;
            } else {
                totalSks -= sks;
            }
            txtTotalSks.setText("Total SKS Diambil : " + totalSks);
        });
    }
}
