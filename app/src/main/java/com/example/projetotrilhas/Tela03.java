package com.example.projetotrilhas;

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

    // 1. Variáveis de Interface (IDs do seu XML)
    private ImageView[] cards = new ImageView[8];
    private int[] cardIds = {
            R.id.imageView15, R.id.imageView1, R.id.imageView3, R.id.imageView2, // Linha 1
            R.id.imageView16, R.id.imageView14, R.id.imageView5, R.id.imageView4  // Linha 2
    };

    private TextView textoTitulo;
    private Button btnReiniciar;

    // 2. Variáveis de Lógica
    private ArrayList<Integer> listaImagens; // Armazena as figuras embaralhadas
    private int imagemVerso = R.drawable.ic_action_name_2; // A imagem que esconde

    private ImageView primeiroClique, segundoClique;
    private int primeiroValor, segundoValor;
    private boolean aguardando = false;
    private int contaToque = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela03);

        // Inicializar componentes
        textoTitulo = findViewById(R.id.textView3);
        btnReiniciar = findViewById(R.id.btnReiniciar);

        // Vincular cada ImageView do XML ao array 'cards'
        for (int i = 0; i < cardIds.length; i++) {
            cards[i] = findViewById(cardIds[i]);
            cards[i].setOnClickListener(this);
        }

        // Configurar botão de reiniciar
        btnReiniciar.setOnClickListener(v -> prepararJogo());

        // Inicia o jogo pela primeira vez
        prepararJogo();
    }

    private void prepararJogo() {
        // Criar a lista com os 4 pares de imagens (conforme seus drawables)
        listaImagens = new ArrayList<>();
        listaImagens.add(R.drawable.reise_reise_9);
        listaImagens.add(R.drawable.reise_reise_9);
        listaImagens.add(R.drawable.sehnsucht_9);
        listaImagens.add(R.drawable.sehnsucht_9);
        listaImagens.add(R.drawable.hermeleid_9);
        listaImagens.add(R.drawable.hermeleid_9);
        listaImagens.add(R.drawable.auslander_9);
        listaImagens.add(R.drawable.auslander_9);

        // Embaralhar as imagens
        Collections.shuffle(listaImagens);

        // Resetar o estado visual das cartas
        for (int i = 0; i < cards.length; i++) {
            cards[i].setEnabled(true);
            cards[i].setBackgroundColor(Color.TRANSPARENT);
            cards[i].setTag(i); // Guarda a posição para saber qual imagem abrir

            // Mostra as imagens por um tempo para o jogador memorizar
            cards[i].setImageResource(listaImagens.get(i));
        }

        // Bloqueia cliques e esconde as cartas após 3 segundos
        aguardando = true;
        new Handler().postDelayed(() -> {
            for (ImageView iv : cards) {
                iv.setImageResource(imagemVerso);
            }
            aguardando = false;
            textoTitulo.setText("Encontre os Pares!");
        }, 3000);

        // Limpar variáveis de controle
        contaToque = 0;
        primeiroClique = null;
    }

    @Override
    public void onClick(View v) {
        // Se estivermos processando um erro ou se for a mesma carta, ignora o clique
        if (aguardando || v == primeiroClique) return;

        ImageView clicada = (ImageView) v;
        int index = (int) clicada.getTag(); // Pega a posição da carta na lista embaralhada

        // Revelar a imagem da carta clicada
        clicada.setImageResource(listaImagens.get(index));
        contaToque++;

        if (contaToque == 1) {
            // Primeiro clique da rodada
            primeiroClique = clicada;
            primeiroValor = listaImagens.get(index);
        } else {
            // Segundo clique da rodada
            segundoClique = clicada;
            segundoValor = listaImagens.get(index);
            aguardando = true; // Bloqueia novos cliques até comparar
            verificarPar();
        }
    }

    private void verificarPar() {
        if (primeiroValor == segundoValor) {
            // --- ACERTO ---
            primeiroClique.setEnabled(false); // Desativa para não clicar mais
            segundoClique.setEnabled(false);
            primeiroClique.setBackgroundColor(Color.GREEN);
            segundoClique.setBackgroundColor(Color.GREEN);
            limparJogada();
        } else {
            // --- ERRO ---
            primeiroClique.setBackgroundColor(Color.RED);
            segundoClique.setBackgroundColor(Color.RED);

            // Espera 1 segundo para o jogador ver o erro e vira de volta
            new Handler().postDelayed(() -> {
                primeiroClique.setImageResource(imagemVerso);
                segundoClique.setImageResource(imagemVerso);
                primeiroClique.setBackgroundColor(Color.TRANSPARENT);
                segundoClique.setBackgroundColor(Color.TRANSPARENT);
                limparJogada();
            }, 1000);
        }
    }

    private void limparJogada() {
        contaToque = 0;
        primeiroClique = null;
        segundoClique = null;
        aguardando = false;
    }
}