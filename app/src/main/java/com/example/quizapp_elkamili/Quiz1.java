package com.example.quizapp_elkamili;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Quiz1 extends AppCompatActivity {

    RadioGroup rg;
    RadioButton rb;
    Button bNext;
    TextView tvTimer, tvFeedback;
    ProgressBar pbProgress;

    int score = 0;
    String RepCorrect = "Non";
    CountDownTimer timer;
    boolean reponduDeja = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz1);

        rg         = (RadioGroup)  findViewById(R.id.rg);
        bNext      = (Button)      findViewById(R.id.bNext);
        tvTimer    = (TextView)    findViewById(R.id.tvTimer);
        tvFeedback = (TextView)    findViewById(R.id.tvFeedback);
        pbProgress = (ProgressBar) findViewById(R.id.pbProgress);

        // Amelioration 3 : Chronometre 30 secondes
        timer = new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondes = millisUntilFinished / 1000;
                tvTimer.setText("⏱ " + secondes + "s");
                if (secondes <= 10) {
                    tvTimer.setTextColor(Color.RED);
                } else {
                    tvTimer.setTextColor(Color.parseColor("#018786"));
                }
            }
            @Override
            public void onFinish() {
                if (!reponduDeja) {
                    tvTimer.setText("⏱ 0s");
                    tvTimer.setTextColor(Color.RED);
                    afficherFeedback(false, "Temps ecoule ! Bonne reponse : " + RepCorrect);
                    reponduDeja = true;
                    bNext.setEnabled(false);
                    passerSuivant();
                }
            }
        }.start();

        // Bouton Valider
        bNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (reponduDeja) return;
                if (rg.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(getApplicationContext(),
                            "Merci de choisir une reponse S.V.P !", Toast.LENGTH_SHORT).show();
                    return;
                }
                timer.cancel();
                reponduDeja = true;
                bNext.setEnabled(false);
                rb = (RadioButton) findViewById(rg.getCheckedRadioButtonId());
                boolean correct = rb.getText().toString().equals(RepCorrect);
                if (correct) score += 1;
                // Amelioration 1 : Feedback visuel
                afficherFeedback(correct, correct
                        ? "Bonne reponse !"
                        : "Mauvaise reponse ! La bonne : " + RepCorrect);
                passerSuivant();
            }
        });
    }

    private void afficherFeedback(boolean correct, String message) {
        tvFeedback.setVisibility(View.VISIBLE);
        tvFeedback.setText(message);
        if (correct) {
            tvFeedback.setTextColor(Color.parseColor("#2E7D32"));
            tvFeedback.setBackgroundColor(Color.parseColor("#E8F5E9"));
        } else {
            tvFeedback.setTextColor(Color.parseColor("#C62828"));
            tvFeedback.setBackgroundColor(Color.parseColor("#FFEBEE"));
        }
    }

    private void passerSuivant() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(Quiz1.this, Quiz2.class);
                intent.putExtra("score", score);
                startActivity(intent);
                finish();
            }
        }, 1500);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) timer.cancel();
    }
}
