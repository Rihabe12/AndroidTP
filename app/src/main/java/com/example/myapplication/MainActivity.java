package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvNumber1, tvNumber2, tvOperation, tvResult;
    private Button btnPlus, btnMinus, btnMultiply, btnGenerate;

    private int number1;
    private int number2;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupérer les vues
        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);
        tvOperation = findViewById(R.id.tvOperation);
        tvResult = findViewById(R.id.tvResult);

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnGenerate = findViewById(R.id.btnGenerate);

        // Générer des nombres au démarrage
        generateNumbers();

        // Événements
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tvOperation.setText("+");
                int res = number1 + number2;
                tvResult.setText(" Résultat = " + res);
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tvOperation.setText("−");
                int res = number1 - number2;
                tvResult.setText(" Résultat = " + res);
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tvOperation.setText("×");
                long res = (long) number1 * (long) number2;
                tvResult.setText(" Résultat = " + res);
            }
        });

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generateNumbers();
                Toast.makeText(MainActivity.this, "Nouvel exercice généré", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Génère deux entiers aléatoires entre 111 et 999 inclus
    private void generateNumbers() {
        number1 = random.nextInt(889) + 111;
        number2 = random.nextInt(889) + 111;

        tvNumber1.setText(String.valueOf(number1));
        tvNumber2.setText(String.valueOf(number2));
        tvOperation.setText("?"); // réinitialiser l'opération
        tvResult.setText("Résultat = ?");
    }
}
