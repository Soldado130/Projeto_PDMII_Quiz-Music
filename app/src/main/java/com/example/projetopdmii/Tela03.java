package com.example.projetopdmii;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity {
    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;
    private TextView textViewDescricao;
    private ImageView imageViewSom;
    private Button btnVoltar;
    private MediaPlayer mediaPlayer;
    private int musicaAtual = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela03);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewPager = findViewById(R.id.viewpager);
        textViewDescricao = findViewById(R.id.textViewDescricao);
        imageViewSom = findViewById(R.id.imageViewSom);
        btnVoltar = findViewById(R.id.btnVoltar);

        // Configuração dos slides com temas e músicas específicas
        lista = new ArrayList<>();
        lista.add(new Slide("A Extase do Ouro", R.drawable.img1, "Clássico do épico de filme de faroeste Três Homens em Conflito, essa música retrata uma virada de chave total na trama, levando o expectador a uma descoberta/realização sonora e visual junto dos personagens da obra.", R.raw.extasedoouro));
        lista.add(new Slide("Song of Healing", R.drawable.img2, "Musica presente no jogo The Legend of Zelda: Majora's Mask, ela permite a realização do jogador transformar as almas atormentadas de personagens encontradas pelo jogo em mascaras utilizaveis, de certa forma curando seus espíritos.", R.raw.songofhealing));
        lista.add(new Slide("War Pigs", R.drawable.img3, "War Pigs: Canção da banda inglesa Black Sabbath que fala sobre os conflitos e causas que a guerra pode ter, apresentando os politicos como porcos de guerra que pensam apenas na sua propria segurança e não pensam duas vezes antes de mandar jovens para a morte.", R.raw.warpigs));
        lista.add(new Slide("Undertale", R.drawable.img4, "Música do jogo mesmo nome Undertale, tocada no ato final do jogo, com o jogador sendo julgado por suas ações durante a sua jornada inteira, dando um ar melancólico, porém, de esperança ao mesmo tempo.", R.raw.undertale));
        lista.add(new Slide("us and Them", R.drawable.img5, "Faixa do clássico absoluto da banda Pink Floyd, presente no album The Dark Side of The Moon, de 1973, apresenta uma sonoridade que nos fala de uma dualidade, um conflito entre duas presenças, ainda mais que retrata um contexto de guerra, em que ela cresce cada vez mais até atingir seu ápice sonoro.", R.raw.usandthem));

        SlideAdapter adapter = new SlideAdapter(lista);
        viewPager.setAdapter(adapter);

        // Atualizar descrição e parar música ao mudar de slide
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                textViewDescricao.setText(lista.get(position).getTexto());
                pararMusica();
                imageViewSom.setImageResource(R.drawable.play_circle_48px);
            }
        });

        // Lógica do botão de som para tocar a música do slide atual
        imageViewSom.setOnClickListener(v -> {
            int position = viewPager.getCurrentItem();
            int musicaDoSlide = lista.get(position).getMusica();

            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                pararMusica();
                imageViewSom.setImageResource(R.drawable.play_circle_48px);
            } else {
                tocarMusica(musicaDoSlide);
                imageViewSom.setImageResource(R.drawable.pause_circle_48px);
            }
        });

        // Botão voltar
        btnVoltar.setOnClickListener(v -> finish());
    }

    private void tocarMusica(int resId) {
        pararMusica();
        mediaPlayer = MediaPlayer.create(this, resId);
        mediaPlayer.setOnCompletionListener(mp -> {
            imageViewSom.setImageResource(R.drawable.play_circle_48px);
        });
        mediaPlayer.start();
    }

    private void pararMusica() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        pararMusica();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pararMusica();
    }
}