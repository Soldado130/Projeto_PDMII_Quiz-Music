package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Configuração da Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_home);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }

        // Referência aos botões (CardViews) na tela inicial
        CardView cardMusica = findViewById(R.id.card_musica);
        CardView cardQuiz = findViewById(R.id.card_quiz);
        CardView cardSobre = findViewById(R.id.card_sobre);

        // Ação para o botão de Música (abre Tela02)
        cardMusica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, Tela02.class));
            }
        });

        // Ação para o botão de Quiz (abre QuizActivity)
        cardQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, QuizActivity.class));
            }
        });

        // Ação para o botão de Informações (abre SobreActivity)
        cardSobre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, SobreActivity.class));
            }
        });
    }
}
