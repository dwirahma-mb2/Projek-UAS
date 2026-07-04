package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    TextView txtnpm, txtpassword;
    SearchView searchBar;
    CardView imagekrs, imagekhs, imageabsensi, imageadministrasi, imageinfo, imagejadwal;

    ArrayList<CardView> menuList = new ArrayList<>();
    ArrayList<String> menuNames = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // WAJIB findViewById
        txtnpm = view.findViewById(R.id.txtnpm);
        txtpassword = view.findViewById(R.id.txtpassword);
        searchBar = view.findViewById(R.id.searchBar);

        imagekrs = view.findViewById(R.id.imagekrs);
        imagekhs = view.findViewById(R.id.imagekhs);
        imageabsensi = view.findViewById(R.id.imageabsensi);
        imageadministrasi = view.findViewById(R.id.imageadministrasi);
        imageinfo = view.findViewById(R.id.imageinfo);
        imagejadwal = view.findViewById(R.id.imagejadwal);

        // Ambil data dari Login
        Bundle bundle = getArguments();
        if (bundle != null) {
            txtnpm.setText(bundle.getString("npm"));
            txtpassword.setText(bundle.getString("password"));
        }

        imagekrs.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), krs.class))
        );

        imagekhs.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), khs.class))
        );

        imageabsensi.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), absensi.class))
        );

        imageadministrasi.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), administrasi.class))
        );

        imageinfo.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), info_akademik.class))
        );

        imagejadwal.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), jadwal_akademik.class))
        );


        menuList.add(imagekrs);
        menuList.add(imagekhs);
        menuList.add(imageabsensi);
        menuList.add(imageadministrasi);
        menuList.add(imageinfo);
        menuList.add(imagejadwal);

        menuNames.add("krs");
        menuNames.add("khs");
        menuNames.add("absensi");
        menuNames.add("administrasi");
        menuNames.add("info akademik");
        menuNames.add("jadwal akademik");

        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterMenu(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterMenu(newText);
                return true;
            }
        });

        return view;
    }

    private void filterMenu(String keyword) {
        keyword = keyword.toLowerCase();
        for (int i = 0; i < menuList.size(); i++) {
            if (menuNames.get(i).contains(keyword)) {
                menuList.get(i).setVisibility(View.VISIBLE);
            } else {
                menuList.get(i).setVisibility(View.GONE);
            }
        }
    }
}
