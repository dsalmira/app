package com.example.myfirstapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvCounter = findViewById(R.id.tvCounter);
        Button btnCount = findViewById(R.id.btnCount);

        btnCount.setOnClickListener(v -> {
            count++;
            tvCounter.setText("Số lần bấm: " + count);
        });
    }
}
