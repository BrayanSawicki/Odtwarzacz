package com.example.odtwarzacz; // Zmień na własną nazwę pakietu, jeśli jest inna

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer muzyka;
    private int aktualnyUtwor = R.raw.music2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        muzyka = MediaPlayer.create(this, aktualnyUtwor);
        RadioGroup radiogrupa = findViewById(R.id.radiogrupa);

        radiogrupa.setOnCheckedChangeListener((group, checkedId) -> {
            if (muzyka != null) {
                muzyka.stop();
                muzyka.release();
                muzyka = null;
            }

            if (checkedId == R.id.rbMusic1) {
                aktualnyUtwor = R.raw.music1;
            } else if (checkedId == R.id.rbMusic2) {
                aktualnyUtwor = R.raw.music2;
            }

            muzyka = MediaPlayer.create(MainActivity.this, aktualnyUtwor);
        });
    }

    public void Play(View view) {
        if (muzyka == null) {
            muzyka = MediaPlayer.create(this, aktualnyUtwor);
        }
        muzyka.start();
    }

    public void Stop(View view) {
        if (muzyka != null) {
            muzyka.stop();
            muzyka.release();
            muzyka = null;
        }
    }

    public void Pauza(View view) {
        if (muzyka != null) {
            muzyka.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (muzyka != null) {
            muzyka.release();
            muzyka = null;
        }
    }
}
