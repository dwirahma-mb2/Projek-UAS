package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class splashscreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Fullscreen
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );

        setContentView(R.layout.activity_splashscreen);

        // Inisialisasi View
        ImageView logo = findViewById(R.id.logo);
        TextView title = findViewById(R.id.title);
        TextView subtitle = findViewById(R.id.subtitle);

        // Load Animation
        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.wipe_in);

        Animation titleAnim = AnimationUtils.loadAnimation(this, R.anim.fide_in);
        titleAnim.setStartOffset(300);

        Animation subtitleAnim = AnimationUtils.loadAnimation(this, R.anim.fide_in);
        subtitleAnim.setStartOffset(600);

        // Jalankan Animation
        logo.startAnimation(logoAnim);
        title.startAnimation(titleAnim);
        subtitle.startAnimation(subtitleAnim);

        // Delay pindah Activity
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(splashscreen.this, login.class);
                startActivity(intent);
                finish();
            }
        }, 1500);
    }
}
