package com.example.aircraftwar2024.dataVisiter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.TreeSet;

public interface PlayerDao {
    TreeSet<Player> getAllPlayers() throws IOException, ClassNotFoundException;
    void addPlayer(Player player) throws IOException;
    void deletePlayer(Player player) throws IOException;
}
