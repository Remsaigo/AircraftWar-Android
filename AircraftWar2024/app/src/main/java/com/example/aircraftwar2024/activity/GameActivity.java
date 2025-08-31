package com.example.aircraftwar2024.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.aircraftwar2024.ActivityManager;
import com.example.aircraftwar2024.R;
import com.example.aircraftwar2024.dataVisiter.Player;
import com.example.aircraftwar2024.dataVisiter.PlayerDaoImpl;
import com.example.aircraftwar2024.game.BaseGame;
import com.example.aircraftwar2024.game.EasyGame;
import com.example.aircraftwar2024.game.HardGame;
import com.example.aircraftwar2024.game.MediumGame;

import java.io.IOException;

import javax.sql.CommonDataSource;


public class GameActivity extends AppCompatActivity {
    private static final String TAG = "GameActivity";

    private int gameType=0;
    private boolean musicOn = false;
    private boolean isOnline = false;
    public static int screenWidth,screenHeight;
    private BaseGame baseGameView = null;

    public Handler mHandler = new Handler(Looper.getMainLooper()){
        @Override
        public void handleMessage(@NonNull Message msg) {
            if(!isOnline){
                Intent intent = new Intent(GameActivity.this,RecordActivity.class);
                intent.putExtra("gameType", gameType);
                startActivity(intent);
                ActivityManager.getActivityManager().finishActivity();
            }else {
                Intent intent = new Intent(GameActivity.this,EndActivity.class);
                intent.putExtra("yourScore", baseGameView.getScore());
                intent.putExtra("rivalScore", baseGameView.getRivalScore());
                startActivity(intent);
                ActivityManager.getActivityManager().finishActivity();
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityManager.getActivityManager().addActivity(this);
        getScreenHW();

//        if(getIntent() != null){
//            gameType = getIntent().getIntExtra("gameType",1);
//        }

        /*TODO:根据用户选择的难度加载相应的游戏界面*/
        gameType = getIntent().getIntExtra("gameType", 0);
        musicOn = getIntent().getBooleanExtra("musicOn", false);
        isOnline = getIntent().getBooleanExtra("isOnline", false);

        if(gameType == 0){
            baseGameView = new EasyGame(this, mHandler, musicOn, isOnline);
        }else if (gameType == 1){
            baseGameView = new MediumGame(this, mHandler, musicOn, isOnline);
        }else {
            baseGameView = new HardGame(this, mHandler, musicOn, isOnline);
        }
        setContentView(baseGameView);
    }

    public void getScreenHW(){
        //定义DisplayMetrics 对象
        DisplayMetrics dm = new DisplayMetrics();
        //取得窗口属性
        getDisplay().getRealMetrics(dm);

        //窗口的宽度
        screenWidth= dm.widthPixels;
        //窗口高度
        screenHeight = dm.heightPixels;

        Log.i(TAG, "screenWidth : " + screenWidth + " screenHeight : " + screenHeight);
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}