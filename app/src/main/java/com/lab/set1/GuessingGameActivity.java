package com.lab.set1;

// Name: Emre ARACI
// Student ID: 56905
// Lab: SET 1 - Part C

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GuessingGameActivity extends AppCompatActivity {

    private int secretNumber;
    private int attemptCount;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guessing_game);

        TextView textViewAttempt = findViewById(R.id.textViewAttempt);
        EditText editTextGuess = findViewById(R.id.editTextGuess);
        Button buttonGuess = findViewById(R.id.buttonGuess);
        TextView textViewResult = findViewById(R.id.textViewResult);

        startNewGame(textViewAttempt, textViewResult);

        buttonGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextGuess.getText().toString().trim();

                // Boş veya sayı değilse
                if (input.isEmpty()) {
                    textViewResult.setText("Please enter an integer number.");
                    return;
                }

                int guess;
                try {
                    guess = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    textViewResult.setText("Please enter an integer number.");
                    return;
                }

                // Aralık dışı
                if (guess < 1 || guess > 10) {
                    textViewResult.setText("Number must be in range 1..10.");
                    return;
                }

                // Geçerli tahmin — sayacı artır
                attemptCount++;
                textViewAttempt.setText("Attempt: " + attemptCount);
                editTextGuess.setText("");

                if (guess == secretNumber) {
                    if (attemptCount == 2) {
                        // KAZANDI!
                        textViewResult.setText("Correct! You guessed it on the 2nd attempt!");
                        startNewGame(textViewAttempt, textViewResult);
                    } else {
                        // Doğru ama 2. denemede değil
                        textViewResult.setText("Correct, but not on the 2nd attempt. Try again.");
                        startNewGame(textViewAttempt, textViewResult);
                    }
                } else if (guess < secretNumber) {
                    textViewResult.setText("Value too small.");
                } else {
                    textViewResult.setText("Value too large.");
                }
            }
        });
    }

    private void startNewGame(TextView textViewAttempt, TextView textViewResult) {
        secretNumber = random.nextInt(10) + 1;
        attemptCount = 0;
        textViewAttempt.setText("Attempt: 1");
        textViewResult.setText("");
    }
}