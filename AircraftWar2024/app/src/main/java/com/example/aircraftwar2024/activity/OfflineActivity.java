package com.example.aircraftwar2024.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.aircraftwar2024.ActivityManager;
import com.example.aircraftwar2024.R;

public class OfflineActivity extends AppCompatActivity implements View.OnClickListener{
    boolean musicOn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offline);
        musicOn = getIntent().getBooleanExtra("musicOn", false);

        ActivityManager.getActivityManager().addActivity(this);

        Button easyModeButton = (Button) findViewById(R.id.easyMode);
        Button commonModeButton = (Button) findViewById(R.id.commonMode);
        Button hardModeButton = (Button) findViewById(R.id.hardMode);

        easyModeButton.setOnClickListener(this);
        commonModeButton.setOnClickListener(this);
        hardModeButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int  gameType;
        if(view.getId() == R.id.easyMode){
            gameType = 0;
        }else if(view.getId() == R.id.commonMode){
            gameType = 1;
        }else {
            gameType = 2;
        }

        Intent intent = new Intent(OfflineActivity.this,GameActivity.class);
        intent.putExtra("gameType", gameType);
        intent.putExtra("musicOn", musicOn);
        startActivity(intent);
        ActivityManager.getActivityManager().finishActivity();
    }
}