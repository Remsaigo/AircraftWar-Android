package com.example.aircraftwar2024.dataVisiter;



import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import java.io.*;
import java.util.TreeSet;

public class PlayerDaoImpl implements PlayerDao{
    private TreeSet<Player> allPlayers;
    private int gameType;
    private String difficulty;
    private String file_name;

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    Context context;

    public PlayerDaoImpl(Context context, int gameType) throws IOException, ClassNotFoundException {
        this.gameType = gameType;
        this.context = context;
        if(gameType == 0){
            this.difficulty = "easy";
        } else if(gameType == 1){
            this.difficulty = "common";
        } else {
            this.difficulty = "hard";
        }
        this.file_name = difficulty + ".txt";
        //先判断文件是否为空
        File file = new File(context.getFilesDir(), file_name);
        if(!file.exists() | file.length() == 0){
            allPlayers = new TreeSet<>();
            ObjectOutputStream oos = new ObjectOutputStream(context.openFileOutput(file_name, Context.MODE_PRIVATE));
            oos.writeObject(allPlayers);
            oos.close();
        } else {
            //如果不为空，则读入文件中的对象
            ObjectInputStream ois = new ObjectInputStream(context.openFileInput(file_name));
            allPlayers = (TreeSet<Player>) ois.readObject();
            ois.close();
        }
    }

    @Override
    public TreeSet<Player> getAllPlayers() {
        return allPlayers;
    }

    @Override
    public void addPlayer(Player player) throws IOException {
        allPlayers.add(player);
        ObjectOutputStream oos = new ObjectOutputStream(context.openFileOutput(file_name, Context.MODE_PRIVATE));
        oos.writeObject(allPlayers);
        oos.close();
    }

    @Override
    public void deletePlayer(Player player) throws IOException {
        allPlayers.remove(player);
        ObjectOutputStream oos = new ObjectOutputStream(context.openFileOutput(file_name, Context.MODE_PRIVATE));
        oos.writeObject(allPlayers);
        oos.close();
    }
}
