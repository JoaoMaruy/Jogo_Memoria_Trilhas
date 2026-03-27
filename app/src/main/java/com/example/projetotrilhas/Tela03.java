package com.example.projetotrilhas;

import android.content.Intent; // Faltava este import!
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

public class Tela03 extends AppCompatActivity implements View.OnClickListener {

    // 1. Variáveis de Interface
    private ImageView[] cards = new ImageView[8];
    // IDs corrigidos conforme seu XML anterior
    private int[] cardIds = {
            R.id.imageView6, R.id.imageView7, R.id.imageView3, R.id.imageView2,
            R.id.imageView8, R.id.imageView9, R.id.imageView5, R.id.imageView4
    };

    private TextView textoTitulo;
    private Button btnReiniciar, btnVerPlacar;

    // 2. Variáveis de Lógica
    private ArrayList<Integer> listaImagens;
    private int imagemVerso = R.drawable.ic_action_name_2;

    private ImageView primeiroClique, segundoClique;
    private int primeiroValor, segundoValor;
    private boolean aguardando = false;
    private int contaToque = 0;
    private int pontosTotais = 0; // Variável para somar os pontos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela03);

        // Inicializar componentes
        textoTitulo = findViewById(R.id.textView3);
        btnReiniciar = findViewById(R.id.btnReiniciar);
        btnVerPlacar = findViewById(R.id.btnVerPlacar);

        // Vincular ImageViews e configurar ClickListener
        for (int i = 0; i < cardIds.length; i++) {
            cards[i] = findViewById(cardIds[i]);
            cards[i].setOnClickListener(this);
            cards[i].setTag(i);
        }

        // Configurar botão de reiniciar
        btnReiniciar.setOnClickListener(v -> prepararJogo());

        // Configurar botão de ver placar
        btnVerPlacar.setOnClickListener(v -> {
            Intent intent = new Intent(Tela03.this, MainActivity2.class);
            // Envia a pontuação real acumulada
            intent.putExtra("PONTOS_CHAVE", pontosTotais);
            startActivity(intent);
        });

        prepararJogo();
    }

    private void prepararJogo() {
        pontosTotais = 0; // Reseta pontos ao reiniciar
        listaImagens = new ArrayList<>();

        // Adicionando os pares (Certifique-se que esses nomes existem no seu drawable)
        listaImagens.add(R.drawable.auslander_9);
        listaImagens.add(R.drawable.auslander_9);
        listaImagens.add(R.drawable.hermeleid_9);
        listaImagens.add(R.drawable.hermeleid_9); // Corrigi o nome 'hermeleid' para 'herzeleid' se for o caso       listaImagens.add(R.drawable.herzeleid_9);
        listaImagens.add(R.drawable.lieb_9);
        listaImagens.add(R.drawable.lieb_9);
        listaImagens.add(R.drawable.sehnsucht_9);
        listaImagens.add(R.drawable.sehnsucht_9);

        Collections.shuffle(listaImagens);

        for (int i = 0; i < cards.length; i++) {
            cards[i].setEnabled(true);
            cards[i].setBackgroundColor(Color.TRANSPARENT);
            cards[i].setImageResource(listaImagens.get(i)); // Mostra para memorizar
        }

        aguardando = true;
        textoTitulo.setText("Memorize!");

        new Handler().postDelayed(() -> {
            for (ImageView iv : cards) {
                iv.setImageResource(imagemVerso);
            }
            aguardando = false;
            textoTitulo.setText("Encontre os Pares!");
        }, 3000);

        contaToque = 0;
        primeiroClique = null;
    }

    @Override
    public void onClick(View v) {
        if (aguardando || v == primeiroClique) return;

        ImageView clicada = (ImageView) v;
        int index = (int) clicada.getTag();

        clicada.setImageResource(listaImagens.get(index));
        contaToque++;

        if (contaToque == 1) {
            primeiroClique = clicada;
            primeiroValor = listaImagens.get(index);
        } else {
            segundoClique = clicada;
            segundoValor = listaImagens.get(index);
            aguardando = true;
            verificarPar();
        }
    }

    private void verificarPar() {
        if (primeiroValor == segundoValor) {
            // ACERTO
            pontosTotais += 100; // Ganha 100 pontos por par
            primeiroClique.setEnabled(false);
            segundoClique.setEnabled(false);
            primeiroClique.setBackgroundColor(Color.GREEN);
            segundoClique.setBackgroundColor(Color.GREEN);
            limparJogada();
        } else {
            // ERRO
            if (pontosTotais > 0) pontosTotais -= 20; // Perde 20 pontos se errar
            primeiroClique.setBackgroundColor(Color.RED);
            segundoClique.setBackgroundColor(Color.RED);

            new Handler().postDelayed(() -> {
                primeiroClique.setImageResource(imagemVerso);
                segundoClique.setImageResource(imagemVerso);
                primeiroClique.setBackgroundColor(Color.TRANSPARENT);
                segundoClique.setBackgroundColor(Color.TRANSPARENT);
                limparJogada();
            }, 1000);
        }
        textoTitulo.setText("Pontos: " + pontosTotais);
    }

    private void limparJogada() {
        contaToque = 0;
        primeiroClique = null;
        segundoClique = null;
        aguardando = false;
    }
}