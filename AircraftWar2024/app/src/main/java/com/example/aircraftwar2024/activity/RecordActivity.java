package com.example.aircraftwar2024.activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.example.aircraftwar2024.ActivityManager;
import com.example.aircraftwar2024.R;
import com.example.aircraftwar2024.dataVisiter.Player;
import com.example.aircraftwar2024.dataVisiter.PlayerDao;
import com.example.aircraftwar2024.dataVisiter.PlayerDaoImpl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class RecordActivity extends AppCompatActivity implements View.OnClickListener{

    private int gameType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record);

        ActivityManager.getActivityManager().addActivity(this);

        gameType = getIntent().getIntExtra("gameType", 0);
        //设置排行榜页面的标题
        TextView difficultyTag = findViewById(R.id.difficulty);
        if(gameType == 0){
            difficultyTag.setText("简单模式");
        }else if(gameType == 1){
            difficultyTag.setText("普通模式");
        }else{
            difficultyTag.setText("困难模式");
        }
        //获取ListView
        ListView list = (ListView) findViewById(R.id.ListView01);

        //为ListView绑定适配器
        try {
            SimpleAdapter listItemAdapter = new SimpleAdapter(
                    this,
                    getData(),
                    R.layout.activity_item,
                    new String[]{"rank", "username", "score", "date"},
                    new int[]{R.id.rank, R.id.username, R.id.score, R.id.date}
            );
            list.setAdapter(listItemAdapter);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        //添加单击监听
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int id, long l) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(RecordActivity.this);
                    builder.setMessage("确认删除该条记录？");
                    builder.setPositiveButton("确定", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            try {
                                Map<String, Object> clickMap = (Map<String, Object>) adapterView.getItemAtPosition(id);
                                PlayerDao playerDao = new PlayerDaoImpl(RecordActivity.this, gameType);
                                String name = (String) clickMap.get("username");
                                int score = (int) clickMap.get("score");
                                String date = (String) clickMap.get("date");
                                playerDao.deletePlayer(new Player(name, score, date));

                                SimpleAdapter listItemAdapter = new SimpleAdapter(
                                        RecordActivity.this,
                                        getData(),
                                        R.layout.activity_item,
                                        new String[]{"rank", "username", "score", "date"},
                                        new int[]{R.id.rank, R.id.username, R.id.score, R.id.date}
                                );
                                list.setAdapter(null);
                                list.setAdapter(listItemAdapter);
                                list.invalidateViews();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            } catch (ClassNotFoundException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    });
                    builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    builder.create().show();
            }
        });

        //返回首页功能的实现
        Button ret = (Button) findViewById(R.id.return_button);
        ret.setOnClickListener(this);
    }

    //获取适配器需要的数据
    private List<Map<String, Object>> getData() throws IOException, ClassNotFoundException {
        PlayerDao playerDao = new PlayerDaoImpl(this, gameType);
        TreeSet<Player> allPlayers = playerDao.getAllPlayers();

        ArrayList<Map<String, Object>> listItem = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        map.put("rank", "排名");
        map.put("username", "用户名");
        map.put("score", "得分");
        map.put("date", "时间");
        listItem.add(map);
        int rank = 1;
        for (Player player : allPlayers) {
            map = new HashMap<>();
            map.put("rank", rank);
            rank++;
            map.put("username", player.getName());
            map.put("score", player.getScore());
            map.put("date", player.getDate());
            listItem.add(map);
        }
        return listItem;
    }

    //返回首页
    @Override
    public void onClick(View view) {
        ActivityManager.getActivityManager().finishActivity();
    }
}