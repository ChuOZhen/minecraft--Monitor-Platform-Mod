package com.chuzhen.monitorplatform.data;

import java.util.UUID;

public class PlayerMonitorData {
    private final UUID playerUuid;
    private final String playerName;
    private final String dimension;  // 维度 ID，如 "minecraft:overworld"
    private final double x, y, z;    // 坐标
    private final String biome;      // 群系 ID
    
    public PlayerMonitorData(UUID playerUuid, String playerName, 
                             String dimension, double x, double y, double z, 
                             String biome) {
        this.playerUuid = playerUuid;
        this.playerName = playerName;
        this.dimension = dimension;
        this.x = x;
        this.y = y;
        this.z = z;
        this.biome = biome;
    }
    
    // Getters
    public UUID getPlayerUuid() { return playerUuid; }
    public String getPlayerName() { return playerName; }
    public String getDimension() { return dimension; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public String getBiome() { return biome; }
    
    /**
     * 获取格式化的坐标字符串
     */
    public String getFormattedCoords() {
        return String.format("%.0f, %.0f, %.0f", x, y, z);
    }
    
    /**
     * 获取维度显示名称
     */
    public String getDimensionDisplayName() {
        return switch (dimension) {
            case "minecraft:overworld" -> "主世界";
            case "minecraft:the_nether" -> "地狱";
            case "minecraft:the_end" -> "末地";
            default -> dimension;
        };
    }
    
    /**
     * 获取群系显示名称（简化版）
     */
    public String getBiomeDisplayName() {
        // 提取群系名称的最后部分
        int lastColon = biome.lastIndexOf(':');
        String name = lastColon >= 0 ? biome.substring(lastColon + 1) : biome;
        // 替换下划线为空格并首字母大写
        String[] words = name.replace('_', ' ').split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1).toLowerCase())
                      .append(" ");
            }
        }
        return result.toString().trim();
    }
}