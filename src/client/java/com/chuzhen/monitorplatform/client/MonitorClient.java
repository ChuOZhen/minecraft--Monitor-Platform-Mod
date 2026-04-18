package com.chuzhen.monitorplatform.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import com.chuzhen.monitorplatform.MonitorPlatform;
import com.chuzhen.monitorplatform.client.keybind.KeyInputHandler;
import com.chuzhen.monitorplatform.network.PlayerMonitorPayload;
import com.chuzhen.monitorplatform.data.PlayerDataManager;
import com.chuzhen.monitorplatform.data.PlayerMonitorData;

public class MonitorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MonitorPlatform.LOGGER.info("Monitor Platform mod initialized on client side");
        
        // 注册按键
        KeyInputHandler.register();
        
        // 注册接收玩家数据包
        ClientPlayNetworking.registerGlobalReceiver(PlayerMonitorPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                var players = payload.players().stream()
                    .map(data -> new PlayerMonitorData(
                        data.uuid(),
                        data.name(),
                        data.dimension(),
                        data.x(), data.y(), data.z(),
                        data.biome()
                    ))
                    .toList();
                PlayerDataManager.getInstance().updatePlayers(players);
                MonitorPlatform.LOGGER.info("Received player data: {} players", players.size());
            });
        });
    }
}