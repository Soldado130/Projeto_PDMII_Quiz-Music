package com.example.projetopdmii;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvAcertos, tvErros, tvPerguntaCount, tvPorcentagem, tvPergunta;
    private ProgressBar progressBar;
    private RadioGroup radioGroup;
    private RadioButton rbOpcaoA, rbOpcaoB, rbOpcaoC, rbOpcaoD;
    private Button btnVerificar, btnProximo;

    private List<Pergunta> listaPerguntas;
    private int indiceAtual = 0;
    private int acertos = 0;
    private int erros = 0;
    private boolean respondeu = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        inicializarComponentes();
        carregarPerguntas();
        exibirPergunta();

        btnVerificar.setOnClickListener(v -> verificarResposta());
        btnProximo.setOnClickListener(v -> proximaPergunta());
    }

    private void inicializarComponentes() {
        tvAcertos = findViewById(R.id.tvAcertos);
        tvErros = findViewById(R.id.tvErros);
        tvPerguntaCount = findViewById(R.id.tvPerguntaCount);
        tvPorcentagem = findViewById(R.id.tvPorcentagem);
        tvPergunta = findViewById(R.id.tvPergunta);
        progressBar = findViewById(R.id.progressBar);
        radioGroup = findViewById(R.id.radioGroup);
        rbOpcaoA = findViewById(R.id.rbOpcaoA);
        rbOpcaoB = findViewById(R.id.rbOpcaoB);
        rbOpcaoC = findViewById(R.id.rbOpcaoC);
        rbOpcaoD = findViewById(R.id.rbOpcaoD);
        btnVerificar = findViewById(R.id.btnVerificar);
        btnProximo = findViewById(R.id.btnProximo);
    }

    private void carregarPerguntas() {
        listaPerguntas = new ArrayList<>();
        listaPerguntas.add(new Pergunta("Qual componente do Android é usado para exibir um texto na tela?", "Button", "TextView", "ImageView", "SeekBar", "TextView"));
        listaPerguntas.add(new Pergunta("Qual arquivo define as permissões do aplicativo?", "strings.xml", "styles.xml", "AndroidManifest.xml", "build.gradle", "AndroidManifest.xml"));
        listaPerguntas.add(new Pergunta("Qual linguagem é a oficial recomendada pelo Google para Android?", "Java", "Kotlin", "Swift", "C#", "Kotlin"));
        listaPerguntas.add(new Pergunta("O que significa APK?", "Android Package Kit", "Application Process Key", "Android Private Key", "Array Process Kit", "Android Package Kit"));
        listaPerguntas.add(new Pergunta("Qual ciclo de vida da Activity é chamado quando ela se torna visível?", "onCreate", "onStart", "onResume", "onPause", "onStart"));
        listaPerguntas.add(new Pergunta("Qual componente permite a navegação entre telas no Android?", "Intent", "Bundle", "Layout", "Adapter", "Intent"));
        listaPerguntas.add(new Pergunta("Qual layout organiza os elementos um ao lado do outro ou um abaixo do outro?", "RelativeLayout", "FrameLayout", "LinearLayout", "ConstraintLayout", "LinearLayout"));
        listaPerguntas.add(new Pergunta("Qual unidade de medida é recomendada para textos no Android?", "dp", "px", "sp", "pt", "sp"));
        listaPerguntas.add(new Pergunta("Qual unidade de medida é recomendada para dimensões de componentes?", "dp", "px", "sp", "in", "dp"));
        listaPerguntas.add(new Pergunta("Qual ferramenta é usada para construir o projeto Android?", "Maven", "Gradle", "Ant", "Docker", "Gradle"));
        listaPerguntas.add(new Pergunta("O que é o R.java?", "Arquivo de log", "Classe de recursos", "Script de build", "Manifesto", "Classe de recursos"));
        listaPerguntas.add(new Pergunta("Qual método é o ponto de entrada de uma Activity?", "onStart", "onCreate", "onResume", "onInit", "onCreate"));
        listaPerguntas.add(new Pergunta("Qual componente é usado para entrada de texto pelo usuário?", "TextView", "Button", "EditText", "RadioButton", "EditText"));
        listaPerguntas.add(new Pergunta("Qual componente exibe uma lista de itens de forma eficiente?", "ScrollView", "ListView", "RecyclerView", "LinearLayout", "RecyclerView"));
        listaPerguntas.add(new Pergunta("O que faz o método finish()?", "Reinicia o app", "Encerra a Activity", "Salva dados", "Limpa cache", "Encerra a Activity"));
        listaPerguntas.add(new Pergunta("Qual arquivo armazena as strings do projeto?", "colors.xml", "strings.xml", "dimens.xml", "themes.xml", "strings.xml"));
        listaPerguntas.add(new Pergunta("Qual componente é usado para mostrar uma imagem?", "ImageView", "PictureView", "GraphicView", "DrawView", "ImageView"));
        listaPerguntas.add(new Pergunta("Qual método é chamado quando a Activity é destruída?", "onStop", "onPause", "onDestroy", "onEnd", "onDestroy"));
        listaPerguntas.add(new Pergunta("O que é o Logcat?", "Visualizador de logs", "Editor de código", "Gerenciador de arquivos", "Emulador", "Visualizador de logs"));
        listaPerguntas.add(new Pergunta("Qual classe é usada para tocar áudio no Android?", "AudioPlayer", "SoundManager", "MediaPlayer", "MusicBox", "MediaPlayer"));
        
        Collections.shuffle(listaPerguntas);
    }

    private void exibirPergunta() {
        radioGroup.clearCheck();
        respondeu = false;
        btnVerificar.setEnabled(true);
        btnProximo.setEnabled(false);
        btnVerificar.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.blue_button)));
        btnProximo.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.gray_next)));

        // Reset colors and tints
        rbOpcaoA.setBackgroundResource(R.drawable.quiz_option_background);
        rbOpcaoB.setBackgroundResource(R.drawable.quiz_option_background);
        rbOpcaoC.setBackgroundResource(R.drawable.quiz_option_background);
        rbOpcaoD.setBackgroundResource(R.drawable.quiz_option_background);
        rbOpcaoA.setBackgroundTintList(null);
        rbOpcaoB.setBackgroundTintList(null);
        rbOpcaoC.setBackgroundTintList(null);
        rbOpcaoD.setBackgroundTintList(null);

        Pergunta p = listaPerguntas.get(indiceAtual);
        tvPergunta.setText(p.getPergunta());
        rbOpcaoA.setText(p.getOpcaoA());
        rbOpcaoB.setText(p.getOpcaoB());
        rbOpcaoC.setText(p.getOpcaoC());
        rbOpcaoD.setText(p.getOpcaoD());

        atualizarLabels();
    }

    private void atualizarLabels() {
        tvPerguntaCount.setText("Pergunta " + (indiceAtual + 1) + "/" + listaPerguntas.size());
        int progresso = ((indiceAtual + 1) * 100) / listaPerguntas.size();
        progressBar.setProgress(progresso);
        tvPorcentagem.setText(progresso + "%");
        tvAcertos.setText("Acertos: " + acertos);
        tvErros.setText("Erros: " + erros);
    }

    private void verificarResposta() {
        int selectedId = radioGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Selecione uma opção!", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbSelecionado = findViewById(selectedId);
        String resposta = rbSelecionado.getText().toString();
        Pergunta p = listaPerguntas.get(indiceAtual);

        if (resposta.equals(p.getGabarito())) {
            acertos++;
            rbSelecionado.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green_correct)));
        } else {
            erros++;
            rbSelecionado.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.red_wrong)));
            // Achar a correta para mostrar ao usuário
            if (rbOpcaoA.getText().toString().equals(p.getGabarito())) rbOpcaoA.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green_correct)));
            else if (rbOpcaoB.getText().toString().equals(p.getGabarito())) rbOpcaoB.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green_correct)));
            else if (rbOpcaoC.getText().toString().equals(p.getGabarito())) rbOpcaoC.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green_correct)));
            else if (rbOpcaoD.getText().toString().equals(p.getGabarito())) rbOpcaoD.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green_correct)));
        }

        respondeu = true;
        btnVerificar.setEnabled(false);
        btnProximo.setEnabled(true);
        btnProximo.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.blue_button)));
        atualizarLabels();
    }

    private void proximaPergunta() {
        indiceAtual++;
        if (indiceAtual < listaPerguntas.size()) {
            exibirPergunta();
        } else {
            Intent intent = new Intent(QuizActivity.this, QuizResultActivity.class);
            intent.putExtra("acertos", acertos);
            intent.putExtra("erros", erros);
            startActivity(intent);
            finish();
        }
    }
}
