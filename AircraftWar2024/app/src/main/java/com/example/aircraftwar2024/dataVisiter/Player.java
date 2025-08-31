package com.example.aircraftwar2024.dataVisiter;


import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Player implements Comparable<Player>, Serializable {

    private String name;
    private int score;
    private String date;

    @Override
    public String toString() {
        return name+","+score+","+date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Player(String name, int score, String date) {
        this.name = name;
        this.score = score;
        this.date = date;
    }

    public Player() {
    }

    @Override
    public int compareTo(Player o) {
        int flag = o.getScore() - this.getScore();
        //如果分数相同，则按照记录时间的先后进行排序
        if(flag == 0){
            String date1 = o.getDate();
            String date2 = this.getDate();
            SimpleDateFormat format = new SimpleDateFormat("MM-dd HH:mm:ss");
            try {
                Date time1 = format.parse(date1);
                Date time2 = format.parse(date2);
                flag = -time1.compareTo(time2);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
        return flag;
    }
}
