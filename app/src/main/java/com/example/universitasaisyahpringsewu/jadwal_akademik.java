package com.example.universitasaisyahpringsewu;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.example.universitasaisyahpringsewu.api.ApiClient;
import com.example.universitasaisyahpringsewu.api.ApiInterface;

public class jadwal_akademik extends AppCompatActivity {

    Spinner spinnerHari;
    TableLayout tableLayout;
    HashMap<String, String[][]> jadwalMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal_akademik);

        // Inisialisasi View
        spinnerHari = findViewById(R.id.spinnerHari);
        tableLayout = findViewById(R.id.tableLayout);

        //DATA JADWAL
        jadwalMap = new HashMap<>();

        jadwalMap.put("Senin", new String[][]{
                {"Mobile Programming 1", "Ratna Sari, M.Kom", "3", "08.00 - 10.30", "Lab Komputer 1"}

        });

        jadwalMap.put("Selasa", new String[][]{
                {"Expert System", "Dr. Sc. Ir. Agus Wantoro, S.Kom., M.Kom.", "3", "10.00 - 11.30", "Lab Komputer 1"}

        });

        jadwalMap.put("Rabu", new String[][]{
                {"Pemograman Web", "Dr. Ir. Zulkifli, S.T., M.Kom", "3", "08.00 - 11.30", "Lab Komputer 2"}
        });

        jadwalMap.put("Kamis", new String[][]{
                {"Kecerdasan Digital", "Tahta Herdian Andika, S.Kom., M.T.I", "3", "08.00 - 10.30", "Lab Komputer 1"}
        });

        jadwalMap.put("Jumat", new String[][]{
                {"Rpl : Rekayasa Perangkat Lunak", "Budi Santoso", "3", "08.00 - 10.30", "Lab Komputer 1"}
        });

        // LISTENER SPINNER
        spinnerHari.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                // POSISI 0 = "Pilih Hari" → TABEL KOSONG
                if (position == 0) {
                    tableLayout.removeAllViews();
                    tambahRow("Info", "Silakan pilih hari terlebih dahulu");
                    return;
                }

                String hari = spinnerHari.getSelectedItem().toString();
                tampilkanJadwal(hari);
                String npm = "230201018";
                String nama = "Lulu Anjeli";

                String mataKuliah = "";
                String dosen = "";
                int sks = 0;
                String jam = "";
                String ruang = "";

                switch (position){

                    case 1:
                        mataKuliah = "Mobile Programming 1";
                        dosen = "Ratna Sari, M.Kom";
                        sks = 3;
                        jam = "08.00-10.30";
                        ruang = "Lab Komputer 1";
                        break;

                    case 2:
                        mataKuliah = "Pemrograman Web";
                        dosen = "Dr. Ir. Zulkifli, S.T., M.Kom";
                        sks = 3;
                        jam = "10.30-13.00";
                        ruang = "Lab Komputer 2";
                        break;

                    case 3:
                        mataKuliah = "Expert System";
                        dosen = "Dr. Sc. Ir. Agus Wantoro, S.Kom., M.Kom.";
                        sks = 3;
                        jam = "13.00-15.30";
                        ruang = "Ruang 201";
                        break;

                    case 4:
                        mataKuliah = "Kecerdasan Digital";
                        dosen = "Tahta Herdian Andika, S.Kom., M.T.I";
                        sks = 3;
                        jam = "08.00-10.30";
                        ruang = "Ruang 301";
                        break;
                }

                ApiInterface api = ApiClient.getClient().create(ApiInterface.class);

                Call<Object> call = api.simpanJadwal(
                        npm,
                        nama,
                        hari,
                        mataKuliah,
                        dosen,
                        sks,
                        jam,
                        ruang
                );

                call.enqueue(new Callback<Object>() {
                    @Override
                    public void onResponse(Call<Object> call, Response<Object> response) {

                        if(response.isSuccessful()){
                            Toast.makeText(jadwal_akademik.this,
                                    "Jadwal berhasil disimpan",
                                    Toast.LENGTH_SHORT).show();
                        }

                    }

                    @Override
                    public void onFailure(Call<Object> call, Throwable t) {

                        Toast.makeText(jadwal_akademik.this,
                                t.getMessage(),
                                Toast.LENGTH_SHORT).show();

                    }
                });
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    // TAMPILKAN JADWAL
    private void tampilkanJadwal(String hari) {
        tableLayout.removeAllViews();

        String[][] jadwalHariIni = jadwalMap.get(hari);

        if (jadwalHariIni == null || jadwalHariIni.length == 0) {
            tambahRow("Info", "Tidak ada jadwal");
            return;
        }

        for (String[] matkul : jadwalHariIni) {
            tambahRow("Mata Kuliah", matkul[0]);
            tambahRow("Dosen", matkul[1]);
            tambahRow("SKS", matkul[2]);
            tambahRow("Jam", matkul[3]);
            tambahRow("Ruang", matkul[4]);
        }
    }

    //TAMBAH BARIS TABLE
    private void tambahRow(String label, String value) {
        TableRow row = new TableRow(this);

        TextView tvLabel = new TextView(this);
        tvLabel.setText(label);
        tvLabel.setTextColor(getResources().getColor(R.color.lilac));
        tvLabel.setPadding(6, 6, 6, 6);

        TextView tvColon = new TextView(this);
        tvColon.setText(" : ");
        tvColon.setTextColor(getResources().getColor(R.color.lilac));

        TextView tvValue = new TextView(this);
        tvValue.setText(value);
        tvValue.setTextColor(getResources().getColor(R.color.lilac));
        tvValue.setPadding(6, 6, 6, 6);

        row.addView(tvLabel);
        row.addView(tvColon);
        row.addView(tvValue);

        tableLayout.addView(row);
    }
}
