package com.example.projetotrilhas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela04);

        // Ajuste de preenchimento para barras do sistema (status bar/navigation bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Referenciar os componentes do XML
        TextView tvPontosFinais = findViewById(R.id.tvPontosFinais);
        Button btnFinalizar = findViewById(R.id.btnFinalizar);

        // 2. Pegar a pontuação que veio da Tela03
        // "PONTOS_CHAVE" deve ser o mesmo nome usado para enviar
        int pontos = getIntent().getIntExtra("PONTOS_CHAVE", 0);
        tvPontosFinais.setText("Sua pontuação: " + pontos);

        // 3. Lógica para o botão Finalizar (fechar o app)
        btnFinalizar.setOnClickListener(v -> {
            // Fecha todas as telas e encerra o processo do app
            finishAffinity();
        });
    }
}