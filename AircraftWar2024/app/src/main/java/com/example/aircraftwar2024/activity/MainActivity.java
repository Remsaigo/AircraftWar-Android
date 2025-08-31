package com.example.aircraftwar2024.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Toast;

import com.example.aircraftwar2024.ActivityManager;
import com.example.aircraftwar2024.R;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    private boolean musicOn=false;
    static public Socket socket;
    NetConn netConn = null;
    public Handler mHandler = new Handler(Looper.getMainLooper()){
        @Override
        public void handleMessage(@NonNull Message msg) {
            if(msg.what == 1){
                if(msg.obj.toString().equals("ready")){
                    Intent intent = new Intent(MainActivity.this,GameActivity.class);
                    intent.putExtra("musicOn", musicOn);
                    intent.putExtra("isOnline", true);
                    intent.putExtra("gameType", 1);;
                    startActivity(intent);
                }
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ActivityManager.getActivityManager().addActivity(this);

        RadioButton radioOnButton = (RadioButton) findViewById(R.id.radio_on);
        radioOnButton.setOnClickListener(this);

        RadioButton radioOffButton = (RadioButton) findViewById(R.id.radio_off);
        radioOffButton.setOnClickListener(this);

        Button offlineButton = (Button) findViewById(R.id.offline_game);
        offlineButton.setOnClickListener(this);

        Button onlineButton = (Button) findViewById(R.id.online_game);
        onlineButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view.getId() == R.id.offline_game){
            //Toast.makeText(getApplicationContext(), musicOn+"", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this,OfflineActivity.class);
            intent.putExtra("musicOn", musicOn);
            intent.putExtra("isOnline", false);
            startActivity(intent);
        } else if(view.getId() == R.id.radio_on){
            musicOn = true;
        } else if (view.getId() == R.id.radio_off) {
            musicOn = false;
        } else if(view.getId() == R.id.online_game){
            if(netConn == null){
                netConn = new NetConn(mHandler);
                netConn.start();
            }
            //弹出提示窗口
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setMessage("匹配对手中，请耐心等待...");
            builder.create().show();
        }
    }

    protected class NetConn extends Thread{
        private BufferedReader in;
        Handler toClientHandler;

        public NetConn(Handler toClientHandler){
            this.toClientHandler = toClientHandler;
        }
        @Override
        public void run(){
            try{
                //创建socket对象
                socket = new Socket();
                //connect,要保证服务器已启动
                socket.connect(new InetSocketAddress
                        ("10.0.2.2",9999),5000);

                //获取socket输入输出流
                in = new BufferedReader(new InputStreamReader(socket.getInputStream(),"utf-8"));

                //接收服务器返回的数据并通知主线程
                Thread receiveServerMsg =  new Thread(){
                    @Override
                    public void run(){
                        String fromserver = null;
                        try{
                            while((fromserver = in.readLine())!=null)
                            {
                                //发送消息给UI线程
                                if(fromserver.equals("ready")){
                                    Message msg = new Message();
                                    msg.what = 1;
                                    msg.obj = fromserver;
                                    toClientHandler.sendMessage(msg);
                                    break;
                                }
                            }
                        }catch (IOException ex){
                            ex.printStackTrace();
                        }
                    }
                };
                receiveServerMsg.start();
            }catch(UnknownHostException ex){
                ex.printStackTrace();
            }catch(IOException ex){
                ex.printStackTrace();
            }
        }
    }
}