package com.example.zad11;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_TEXT = "com.example.przekazywaniedanych.USERNAME";
    public static final String EXTRA_LICZBA1 = "com.example.przekazywaniedanych.LICZBA1";
    public static final String EXTRA_LICZBA2 = "com.example.przekazywaniedanych.LICZBA2";
    public static final String EXTRA_IMIE = "com.example.przekazywaniedanych.IMIE";
    public static final String EXTRA_WIEK = "com.example.przekazywaniedanych.WIEK";
    public static final String EXTRA_PREMIUM = "com.example.przekazywaniedanych.PREMIUM";

    private EditText liczba1;
    private EditText liczba2;
    private EditText name;
    private EditText wiek;
    private Switch premiumSwitch;
    private Button sendNameButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sendNameButton = findViewById(R.id.sendNameButton);
        liczba1 = findViewById(R.id.liczba1);
        liczba2 = findViewById(R.id.liczba2);
        name = findViewById(R.id.imie);
        wiek = findViewById(R.id.wiek);
        premiumSwitch = findViewById(R.id.premium);

        sendNameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int val1 = Integer.parseInt(liczba1.getText().toString());
                int val2 = Integer.parseInt(liczba2.getText().toString());
                String nameValue = name.getText().toString();
                int ageValue = Integer.parseInt(wiek.getText().toString());
                boolean isPremiumEnabled = premiumSwitch.isChecked();

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra(EXTRA_TEXT, "Dane zostały pomyślnie przekazane!");
                intent.putExtra(EXTRA_LICZBA1, val1);
                intent.putExtra(EXTRA_LICZBA2, val2);
                intent.putExtra(EXTRA_IMIE, nameValue);
                intent.putExtra(EXTRA_WIEK, ageValue);
                intent.putExtra(EXTRA_PREMIUM, isPremiumEnabled);

                startActivity(intent);
            }
        });
    }
}
