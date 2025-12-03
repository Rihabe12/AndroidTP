package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvNumber1, tvNumber2, tvOperation, tvResult, tvScore, tvHistory;
    private Button btnPlus, btnMinus, btnMultiply, btnGenerate, btnEasy, btnMedium, btnHard;

    private int number1, number2;
    private int score = 0;
    private int minNumber = 111, maxNumber = 999;
    private final Random random = new Random();
    private final ArrayList<String> history = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupération des vues
        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);
        tvOperation = findViewById(R.id.tvOperation);
        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);
        tvHistory = findViewById(R.id.tvHistory);

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnEasy = findViewById(R.id.btnEasy);
        btnMedium = findViewById(R.id.btnMedium);
        btnHard = findViewById(R.id.btnHard);

        generateNumbers();
        updateScore();

        // Boutons d'opération
        btnPlus.setOnClickListener(v -> performOperation("+"));
        btnMinus.setOnClickListener(v -> performOperation("−"));
        btnMultiply.setOnClickListener(v -> performOperation("×"));

        // Bouton Générer
        btnGenerate.setOnClickListener(v -> {
            generateNumbers();
            Toast.makeText(MainActivity.this, "Nouvel exercice généré", Toast.LENGTH_SHORT).show();
        });

        // Boutons de difficulté
        btnEasy.setOnClickListener(v -> setDifficulty("Facile"));
        btnMedium.setOnClickListener(v -> setDifficulty("Moyen"));
        btnHard.setOnClickListener(v -> setDifficulty("Difficile"));
    }

    private void generateNumbers() {
        number1 = random.nextInt(maxNumber - minNumber + 1) + minNumber;
        number2 = random.nextInt(maxNumber - minNumber + 1) + minNumber;

        tvNumber1.setText(String.valueOf(number1));
        tvNumber2.setText(String.valueOf(number2));
        tvOperation.setText("?");
        tvResult.setText("Résultat = ?");
    }

    private void performOperation(String op) {
        tvOperation.setText(op);
        long res = 0;

        switch(op) {
            case "+": res = number1 + number2; break;
            case "−": res = number1 - number2; break;
            case "×": res = (long) number1 * number2; break;
        }

        tvResult.setText("Résultat = " + res);
        score++;
        updateScore();

        // Historique
        history.add(number1 + " " + op + " " + number2 + " = " + res);
        updateHistory();
    }

    private void updateScore() {
        tvScore.setText("Score : " + score);
    }

    private void updateHistory() {
        StringBuilder sb = new StringBuilder("Historique :\n");
        for (String h : history) {
            sb.append(h).append("\n");
        }
        tvHistory.setText(sb.toString());
    }

    private void setDifficulty(String level) {
        switch(level) {
            case "Facile": minNumber = 1; maxNumber = 50; break;
            case "Moyen": minNumber = 50; maxNumber = 200; break;
            case "Difficile": minNumber = 100; maxNumber = 1000; break;
        }
        generateNumbers();
        Toast.makeText(this, "Niveau : " + level, Toast.LENGTH_SHORT).show();
    }
}
