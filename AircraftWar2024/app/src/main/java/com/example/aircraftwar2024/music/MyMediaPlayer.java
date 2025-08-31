package com.example.aircraftwar2024.music;

import android.content.Context;
import android.media.MediaPlayer;

import com.example.aircraftwar2024.R;
import com.example.aircraftwar2024.activity.RecordActivity;

public class MyMediaPlayer {
    private boolean musicOn;
    private MediaPlayer normalBgmPlayer;
    private MediaPlayer bossBgmPlayer;

    public MyMediaPlayer(Context context, boolean musicOn){
        this.musicOn = musicOn;
        if(musicOn){
            normalBgmPlayer = MediaPlayer.create(context, R.raw.bgm);
            bossBgmPlayer = MediaPlayer.create(context, R.raw.bgm_boss);
            normalBgmPlayer.setLooping(true);
            bossBgmPlayer.setLooping(true);
        }
    }

    public void playNormalBgm(){
        if(!musicOn){
            return;
        }
        if(bossBgmPlayer.isPlaying()){
            bossBgmPlayer.pause();
        }
        if(!normalBgmPlayer.isPlaying()){
            normalBgmPlayer.seekTo(normalBgmPlayer.getCurrentPosition());
            normalBgmPlayer.start();
        }
    }

    public void playBossBgm(){
        if(!musicOn){
            return;
        }
        if(normalBgmPlayer.isPlaying()){
            normalBgmPlayer.pause();
        }
        if(!bossBgmPlayer.isPlaying()){
            bossBgmPlayer.seekTo(bossBgmPlayer.getCurrentPosition());
            bossBgmPlayer.start();
        }
    }

    public void stopAll(){
        if (musicOn){
            normalBgmPlayer.stop();
            bossBgmPlayer.stop();
            normalBgmPlayer.release();
            bossBgmPlayer.release();
            normalBgmPlayer = null;
            bossBgmPlayer = null;
        }
    }
}
