package com.example.zad11;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView welcomeText;
    private TextView wynik;
    private TextView wynik2;
    private TextView premiumStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        welcomeText = findViewById(R.id.welcomeText);
        wynik = findViewById(R.id.wynik);
        wynik2 = findViewById(R.id.wynik2);
        premiumStatus = findViewById(R.id.premiumStatus);

        Intent intent = getIntent();

        if (intent != null && intent.hasExtra(MainActivity.EXTRA_TEXT)) {
            String text = intent.getStringExtra(MainActivity.EXTRA_TEXT);
            int liczba1 = intent.getIntExtra(MainActivity.EXTRA_LICZBA1, 0);
            int liczba2 = intent.getIntExtra(MainActivity.EXTRA_LICZBA2, 0);
            String name = intent.getStringExtra(MainActivity.EXTRA_IMIE);
            int wiek = intent.getIntExtra(MainActivity.EXTRA_WIEK, 0);
            boolean isPremium = intent.getBooleanExtra(MainActivity.EXTRA_PREMIUM, false);

            welcomeText.setText(text);
            wynik.setText("Suma: " + (liczba1 + liczba2));
            wynik2.setText("Imię: " + name + ", Wiek: " + wiek);
            if (isPremium) {
                premiumStatus.setText("Ustawienia premium: Włączone");
            } else {
                premiumStatus.setText("Ustawienia premium: Wyłączone");
            }
            welcomeText.setText("Witaj, gościu!");
        }
    }
}
