package com.example.universitasaisyahpringsewu.api;

import com.example.universitasaisyahpringsewu.model.KRSResponse;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiInterface {

    @GET("get_krs.php")
    Call<KRSResponse> getKRS(
            @Query("npm") String npm
    );

    @FormUrlEncoded
    @POST("include/simpan_krs.php")
    Call<Object> simpanKRS(
            @Field("npm") String npm,
            @Field("nama") String nama,
            @Field("mata_kuliah") String mataKuliah,
            @Field("sks") int sks,
            @Field("dosen_pengampu") String dosenPengampu,
            @Field("status") String status
    );
    @FormUrlEncoded
    @POST("include/simpan_absensi.php")
    Call<Object> simpanAbsensi(

            @Field("npm") String npm,

            @Field("nama") String nama,

            @Field("mata_kuliah") String mataKuliah,

            @Field("dosen") String namadosen,

            @Field("sks") int sks,

            @Field("pertemuan") int pertemuan,

            @Field("status") String status
    );
    @FormUrlEncoded
    @POST("include/simpan_pembayaran.php")
    Call<Object> simpanPembayaran(

            @Field("npm") String npm,

            @Field("nama") String nama,

            @Field("nominal") int nominal,

            @Field("semester") String semester,

            @Field("tahun_akademik") String tahunAkademik,

            @Field("metode") String metode,

            @Field("status") String status
    );
    @FormUrlEncoded
    @POST("include/simpan_jadwal.php")
    Call<Object> simpanJadwal(

            @Field("npm") String npm,

            @Field("nama") String nama,

            @Field("hari") String hari,

            @Field("mata_kuliah") String mataKuliah,

            @Field("dosen") String dosen,

            @Field("sks") int sks,

            @Field("jam") String jam,

            @Field("ruang") String ruang
    );
}