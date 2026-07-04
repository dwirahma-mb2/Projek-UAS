package com.example.universitasaisyahpringsewu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    private static final int PICK_IMAGE_REQUEST = 101;

    TextView tvNama, tvNPM, tvProdi, tvEmail, tvNoHp,tvSemester, tvAngkatan;;
    Button btnEditProfile, btnLogout;
    ImageView imgProfile;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // INISIALISASI VIEW
        imgProfile = view.findViewById(R.id.imgProfile);
        tvNama = view.findViewById(R.id.tvNama);
        tvNPM = view.findViewById(R.id.tvNPM);
        tvProdi = view.findViewById(R.id.tvProdi);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvNoHp = view.findViewById(R.id.tvNoHp);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        tvSemester = view.findViewById(R.id.tvSemester);
        tvAngkatan = view.findViewById(R.id.tvAngkatan);

        // AMBIL DATA LOGIN
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("USER_LOGIN", Context.MODE_PRIVATE);

        String nama = prefs.getString("nama", "-");
        String npm = prefs.getString("npm", "-");
        String prodi = prefs.getString("prodi", "-");
        String semester = prefs.getString("semester", "-");
        String angkatan = prefs.getString("angkatan", "-");
        String email = prefs.getString("email", "-");
        String noHp = prefs.getString("nohp", "-");
        String fotoUri = prefs.getString("foto_uri", null);


        tvNama.setText(nama);
        tvNPM.setText(npm);
        tvProdi.setText(prodi);
        tvEmail.setText(email);
        tvNoHp.setText(noHp);
        tvSemester.setText(semester);
        tvAngkatan.setText(angkatan);

        if (fotoUri != null) {
            imgProfile.setImageURI(Uri.parse(fotoUri));
        }

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            startActivityForResult(
                    Intent.createChooser(intent, "Pilih Foto Profil"),
                    PICK_IMAGE_REQUEST
            );
        });

        btnLogout.setOnClickListener(v -> {

            // 1. Hapus semua data login
            prefs.edit().clear().apply();

            // 2. Kembali ke halaman login
            Intent intent = new Intent(getActivity(), login.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);
        });

        return view;
    }

    // HASIL PILIH FOTO
    @Override
    public void onActivityResult(
            int requestCode,
            int resultCode,
            @Nullable Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST &&
                resultCode == Activity.RESULT_OK &&
                data != null &&
                data.getData() != null) {

            Uri imageUri = data.getData();
            imgProfile.setImageURI(imageUri);

            SharedPreferences prefs = requireActivity()
                    .getSharedPreferences("USER_LOGIN", Context.MODE_PRIVATE);

            prefs.edit()
                    .putString("foto_uri", imageUri.toString())
                    .apply();
        }
    }
}
