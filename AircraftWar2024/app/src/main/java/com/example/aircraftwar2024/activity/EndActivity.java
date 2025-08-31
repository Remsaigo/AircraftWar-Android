package com.example.aircraftwar2024.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.textservice.TextInfo;
import android.widget.TextView;

import com.example.aircraftwar2024.R;

public class EndActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end);

        int yourScore = getIntent().getIntExtra("yourScore", 0);
        int rivalScore = getIntent().getIntExtra("rivalScore", 0);

        TextView yourScoreText = (TextView) findViewById(R.id.yourScore);
        TextView rivalScoreText = (TextView) findViewById(R.id.rivalScore);

        yourScoreText.setText("你的分数：" + yourScore);
        rivalScoreText.setText("对手分数：" + rivalScore);
    }
}