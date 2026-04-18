package com.chuzhen.monitorplatform;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import com.chuzhen.monitorplatform.network.PlayerMonitorPayload;
import com.chuzhen.monitorplatform.network.RequestPlayerDataPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class MonitorPlatform implements ModInitializer {
    public static final String MOD_ID = "monitorplatform";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Monitor Platform mod initialized on server side");
        
        // 注册网络包
        PayloadTypeRegistry.playS2C().register(PlayerMonitorPayload.ID, PlayerMonitorPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RequestPlayerDataPayload.ID, RequestPlayerDataPayload.CODEC);
        
        // 注册服务端接收器
        ServerPlayNetworking.registerGlobalReceiver(RequestPlayerDataPayload.ID, (payload, context) -> {
            ServerPlayerEntity requester = context.player();
            
            // 收集所有在线玩家信息
            List<PlayerMonitorPayload.PlayerData> playersData = new ArrayList<>();
            
            for (ServerPlayerEntity player : context.server().getPlayerManager().getPlayerList()) {
                // 获取维度
                RegistryKey<World> dimensionKey = player.getEntityWorld().getRegistryKey();
                String dimension = getDimensionName(dimensionKey);
                
                // 获取坐标（使用 getX, getY, getZ）
                double x = player.getX();
                double y = player.getY();
                double z = player.getZ();
                
                // 获取群系
                String biome = player.getEntityWorld().getBiome(player.getBlockPos())
                    .getKey()
                    .map(key -> key.getValue().toString())
                    .orElse("unknown");
                
                playersData.add(new PlayerMonitorPayload.PlayerData(
                    player.getUuid(),
                    player.getName().getString(),
                    dimension,
                    x, y, z,
                    biome
                ));
            }
            
            // 发送数据包
            PlayerMonitorPayload response = new PlayerMonitorPayload(playersData);
            ServerPlayNetworking.send(requester, response);
            
            LOGGER.info("Sent player data to {}: {} players", requester.getName().getString(), playersData.size());
        });
        
        LOGGER.info("Network packets registered");
    }
    
    private static String getDimensionName(RegistryKey<World> dimensionKey) {
        if (dimensionKey == World.OVERWORLD) {
            return "minecraft:overworld";
        } else if (dimensionKey == World.NETHER) {
            return "minecraft:the_nether";
        } else if (dimensionKey == World.END) {
            return "minecraft:the_end";
        } else {
            return dimensionKey.getValue().toString();
        }
    }
}