package com.example.universitasaisyahpringsewu.model;

import com.google.gson.annotations.SerializedName;

public class KRS {

    @SerializedName("mata_kuliah")
    private String mataKuliah;

    @SerializedName("sks")
    private int sks;

    @SerializedName("dosen_pengampu")
    private String dosenPengampu;

    @SerializedName("status")
    private String status;

    public String getMataKuliah() {
        return mataKuliah;
    }

    public int getSks() {
        return sks;
    }

    public String getDosenPengampu() {
        return dosenPengampu;
    }

    public String getStatus() {
        return status;
    }

}