package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class NotifikasiFragment extends DialogFragment {

    private String pesan;

    public NotifikasiFragment() { }

    public static NotifikasiFragment newInstance(String pesan) {
        NotifikasiFragment fragment = new NotifikasiFragment();
        Bundle args = new Bundle();
        args.putString("pesan", pesan);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_notifikasi, container, false);

        TextView tvPesan = view.findViewById(R.id.tvPesan);
        Button btnOk = view.findViewById(R.id.btnOk);

        if (getArguments() != null) {
            pesan = getArguments().getString("pesan");
            tvPesan.setText(pesan);
        }

        btnOk.setOnClickListener(v -> {
            dismiss();
            Intent intent = new Intent(getActivity(), administrasi.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.9);
            int height = ViewGroup.LayoutParams.WRAP_CONTENT;
            getDialog().getWindow().setLayout(width, height);
        }
    }
}
