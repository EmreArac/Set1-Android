package com.lab.set1;

// Name: Emre ARACI
// Student ID: 56905
// Lab: SET 1 - Part B

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class IntroduceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_introduce);

        EditText editTextName = findViewById(R.id.editTextName);
        Button buttonWitaj = findViewById(R.id.buttonWitaj);
        TextView textViewResult = findViewById(R.id.textViewResult);

        buttonWitaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextName.getText().toString().trim();
                if (input.isEmpty()) {
                    textViewResult.setText("Przedstaw się.");
                } else {
                    textViewResult.setText("Witaj " + input);
                }
            }
        });
    }
}