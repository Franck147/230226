package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RadioButons extends AppCompatActivity {

    RadioButton i3, i5, i7;
    RadioButton m8, m16, m32;
    RadioButton gi, gin;
    TextView edCore, edMemoria, edGrafica, precioTotal;
    Button calcular;

    private void loadUi(){
        i3 = findViewById(R.id.i3);
        i5 = findViewById(R.id.i5);
        i7 = findViewById(R.id.i7);
        m8 = findViewById(R.id.m8);
        m16 = findViewById(R.id.m16);
        m32 = findViewById(R.id.m32);
        gi = findViewById(R.id.gi);
        gin = findViewById(R.id.gin);
        edCore = findViewById(R.id.edCore);
        edMemoria = findViewById(R.id.edMemoria);
        edGrafica = findViewById(R.id.edGrafica);
        precioTotal = findViewById(R.id.precioTotal);
        calcular = findViewById(R.id.calcular);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_radio_butons);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        loadUi();

        calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calcularPago();
            }
        });
    }
    private void calcularPago(){
        double preciototal = 0, preciomemoria = 0, preciotarjet = 0;
        double totalpagar = 0;

        if (i3.isChecked()){preciototal=500;}
        if (i5.isChecked()){preciototal=800;}
        if (i7.isChecked()){preciototal=1500;}

        if (m8.isChecked()){preciototal=100;}
        if (m16.isChecked()){preciototal=300;}
        if (m32.isChecked()){preciototal=600;}

        if (gin.isChecked()){preciototal=800;}

        totalpagar = preciototal+preciomemoria+preciotarjet;

        edCore.setText(String.valueOf(preciototal));
        edMemoria.setText(String.valueOf(preciomemoria));
        edGrafica.setText(String.valueOf(preciotarjet));

        precioTotal.setText(String.valueOf(preciotarjet));

    }
}