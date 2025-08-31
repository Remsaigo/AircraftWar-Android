package com.example.lib;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.Map;

public class ServerSocketThread extends Thread{
    private BufferedReader in;
    private PrintWriter pw;
    private Socket socket;
    private Socket oppoSocket;
    public ServerSocketThread(Socket socket, Socket oppoSocket){
        this.socket = socket;
        this.oppoSocket = oppoSocket;
    }

    @Override
    public void run(){
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(),"UTF-8"));
            pw = new PrintWriter(new BufferedWriter(
                    new OutputStreamWriter(oppoSocket.getOutputStream(), "UTF-8")), true);
            pw.println("ready");

            String content;
            while ((content = in.readLine()) != null) {
                //4.和客户端通信
                pw.println(content);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
