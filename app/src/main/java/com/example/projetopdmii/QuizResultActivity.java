package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        TextView tvAcertos = findViewById(R.id.tvResultadoAcertos);
        TextView tvErros = findViewById(R.id.tvResultadoErros);
        TextView tvPorcentagem = findViewById(R.id.tvResultadoPorcentagem);
        Button btnReiniciar = findViewById(R.id.btnReiniciar);
        Button btnVoltarPrincipal = findViewById(R.id.btnVoltarPrincipal);

        int acertos = getIntent().getIntExtra("acertos", 0);
        int erros = getIntent().getIntExtra("erros", 0);
        int total = acertos + erros;
        int porcentagem = (total > 0) ? (acertos * 100) / total : 0;

        tvAcertos.setText(getString(R.string.result_hits, acertos));
        tvErros.setText(getString(R.string.result_misses, erros));
        tvPorcentagem.setText(getString(R.string.result_percentage, porcentagem));

        btnReiniciar.setOnClickListener(v -> {
            Intent intent = new Intent(QuizResultActivity.this, QuizActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        btnVoltarPrincipal.setOnClickListener(v -> {
            Intent intent = new Intent(QuizResultActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}
