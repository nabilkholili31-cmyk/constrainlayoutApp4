package com.example.constrainlayoutapp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnGame, btnBelajar;
    ProgressBar progressBar;
    ImageView imgLeft, imgRight;

    int progress = 50;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi
        btnGame = findViewById(R.id.btnGame);
        btnBelajar = findViewById(R.id.btnBelajar);
        progressBar = findViewById(R.id.progressBar);
        imgLeft = findViewById(R.id.imgLeft);
        imgRight = findViewById(R.id.imgRight);

        // Set progress awal
        progressBar.setProgress(progress);

        // Tombol Game
        btnGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progress += 10;
                if (progress > 100) progress = 100;

                progressBar.setProgress(progress);
                Toast.makeText(MainActivity.this, "Ayo bermain game! 🎮", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Belajar
        btnBelajar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progress += 15;
                if (progress > 100) progress = 100;

                progressBar.setProgress(progress);
                Toast.makeText(MainActivity.this, "Ayo belajar! 📚", Toast.LENGTH_SHORT).show();
            }
        });

        // Klik gambar kiri
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Halo teman! 😊", Toast.LENGTH_SHORT).show();
            }
        });

        // Klik gambar kanan
        imgRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Semangat belajar ya! 🌈", Toast.LENGTH_SHORT).show();
            }
        });
    }
}