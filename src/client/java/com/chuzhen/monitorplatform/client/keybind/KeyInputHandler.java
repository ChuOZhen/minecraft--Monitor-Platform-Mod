package com.chuzhen.monitorplatform.client.keybind;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.chuzhen.monitorplatform.MonitorPlatform;
import com.chuzhen.monitorplatform.client.ui.MonitorScreen;
import com.chuzhen.monitorplatform.network.RequestPlayerDataPayload;

public class KeyInputHandler {
    
    public static KeyBinding openMonitorKey;
    
    public static void register() {
        MonitorPlatform.LOGGER.info("KeyInputHandler.register() called");
        
        openMonitorKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.monitorplatform.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_M,
            KeyBinding.Category.GAMEPLAY
        ));
        
        MonitorPlatform.LOGGER.info("Key binding registered: " + openMonitorKey.getId());
        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openMonitorKey.wasPressed()) {
                onOpenMonitorKeyPressed(client);
            }
        });
    }
    
    private static void onOpenMonitorKeyPressed(MinecraftClient client) {
        if (client.player == null) return;
        
        MonitorPlatform.LOGGER.info("Opening monitor panel");
        
        // 向服务端请求玩家数据
        ClientPlayNetworking.send(new RequestPlayerDataPayload());
        
        // 打开监测面板
        client.setScreen(new MonitorScreen());
    }
}