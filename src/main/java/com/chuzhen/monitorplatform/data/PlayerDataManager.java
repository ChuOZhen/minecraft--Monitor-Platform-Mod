package com.chuzhen.monitorplatform.data;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class PlayerDataManager {
    
    private static final PlayerDataManager INSTANCE = new PlayerDataManager();
    private final List<PlayerMonitorData> players = new CopyOnWriteArrayList<>();
    
    private PlayerDataManager() {}
    
    public static PlayerDataManager getInstance() {
        return INSTANCE;
    }
    
    public void updatePlayers(List<PlayerMonitorData> newPlayers) {
        players.clear();
        players.addAll(newPlayers);
    }
    
    public List<PlayerMonitorData> getPlayers() {
        return new ArrayList<>(players);
    }
    
    public void clear() {
        players.clear();
    }
    
    public boolean isEmpty() {
        return players.isEmpty();
    }
    
    public int size() {
        return players.size();
    }
}