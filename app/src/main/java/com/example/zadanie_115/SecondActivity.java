package com.example.zadanie_115;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        textView = findViewById(R.id.textView);

        Intent intent = getIntent();
        boolean isPremiumEnabled = intent.getBooleanExtra(MainActivity.EXTRA_PREMIUM, false);

        if (isPremiumEnabled) {
            textView.setText("Ustawienia premium: Włączone");
        } else {
            textView.setText("Ustawienia premium: Wyłączone");
        }
    }
}
