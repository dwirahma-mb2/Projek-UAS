package com.example.universitasaisyahpringsewu;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class beranda extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_beranda);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String username = getIntent().getStringExtra("username");
        String password = getIntent().getStringExtra("password");

        Bundle bundle = new Bundle();

        bundle.putString("npm", username);
        bundle.putString("password", password);

        bundle.putString("nama",
        getSharedPreferences("USER_LOGIN", MODE_PRIVATE)
        .getString("nama", ""));

        HomeFragment homeFragment = new HomeFragment();
        homeFragment.setArguments(bundle);

        bottomNavigationView = findViewById(R.id.btnnavigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            int id = item.getItemId();

            if (id == R.id.navhome) {
                fragment = new HomeFragment();
                fragment.setArguments(bundle);
            } else if (id == R.id.navnotif) {
                fragment = new NotifikasiFragment();
                fragment.setArguments(bundle);
            } else if (id == R.id.navprofile) {
                fragment = new ProfileFragment();
                fragment.setArguments(bundle);
            }

            if (fragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentcontainer, fragment)
                        .commit();
            }

            return true;
        });

        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.navhome);
        }
    }
}

