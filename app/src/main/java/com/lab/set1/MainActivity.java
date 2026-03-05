package com.lab.set1;

// Name: Emre ARACI
// Student ID: 56905
// Lab: SET 1 - Part A, B & C

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonPartB = findViewById(R.id.buttonPartB);
        buttonPartB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, IntroduceActivity.class);
                startActivity(intent);
            }
        });

        Button buttonPartC = findViewById(R.id.buttonPartC);
        buttonPartC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GuessingGameActivity.class);
                startActivity(intent);
            }
        });
    }
}