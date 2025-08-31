package com.example.aircraftwar2024.music;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;

import com.example.aircraftwar2024.R;

import java.util.HashMap;

public class MySoundPool {
    private SoundPool soundPool;
    private boolean musicOn;
    private HashMap<Integer, Integer> soundPoolMap = new HashMap<>();

    static public final int BOMB_EXPLOSION = 1;
    static public final int BULLET_HIT = 2;
    static public final int GET_SUPPLY = 3;
    static public final int GAME_OVER = 4;

    public MySoundPool(Context context, boolean musicOn){
        this.musicOn = musicOn;
        if(musicOn){
            AudioAttributes audioAttributes = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build();
            soundPool = new SoundPool.Builder()
                    .setMaxStreams(10)
                    .setAudioAttributes(audioAttributes)
                    .build();

            soundPoolMap.put(BOMB_EXPLOSION,soundPool.load(context, R.raw.bomb_explosion, 1));
            soundPoolMap.put(BULLET_HIT, soundPool.load(context, R.raw.bullet_hit, 1));
            soundPoolMap.put(GET_SUPPLY, soundPool.load(context, R.raw.get_supply, 1));
            soundPoolMap.put(GAME_OVER, soundPool.load(context, R.raw.game_over, 1));
        }
    }

    public void playSound(int i){
        if(musicOn){
            soundPool.play(soundPoolMap.get(i), 1, 1, 0, 0, 1f);
        }
    }
}
