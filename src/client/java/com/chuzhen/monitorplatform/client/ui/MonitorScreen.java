package com.chuzhen.monitorplatform.client.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import com.chuzhen.monitorplatform.data.PlayerDataManager;
import com.chuzhen.monitorplatform.data.PlayerMonitorData;
import com.chuzhen.monitorplatform.network.RequestPlayerDataPayload;

public class MonitorScreen extends Screen {

    private long lastRefreshTime = 0;
    private static final long REFRESH_INTERVAL = 5000;

    public MonitorScreen() {
        super(Text.literal("监测平台"));
    }

    @Override
    protected void init() {
        super.init();
        refreshData();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        
        // 定时刷新
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastRefreshTime >= REFRESH_INTERVAL) {
            refreshData();
            lastRefreshTime = currentTime;
        }
        
        // 面板尺寸（居中，占屏幕 60% 宽度，50% 高度）
        int panelW = (int)(this.width * 0.6);
        int panelH = (int)(this.height * 0.5);
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2;
        
        // 面板背景
        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xEE1A1A1A);
        
        // 边框
        context.fill(panelX, panelY, panelX + panelW, panelY + 1, 0xFF888888);
        context.fill(panelX, panelY + panelH - 1, panelX + panelW, panelY + panelH, 0xFF888888);
        context.fill(panelX, panelY, panelX + 1, panelY + panelH, 0xFF888888);
        context.fill(panelX + panelW - 1, panelY, panelX + panelW, panelY + panelH, 0xFF888888);
        
        // 标题
        String title = "监测平台";
        int titleWidth = this.textRenderer.getWidth(title);
        context.drawText(this.textRenderer, title, panelX + (panelW - titleWidth) / 2, panelY + 15, 0xFFFFFFFF, true);
        
        // 表头
        int startY = panelY + 50;
        int margin = 10;
        int colWidth = (panelW - margin * 2) / 4;
        
        int col1X = panelX + margin;
        int col2X = panelX + margin + colWidth;
        int col3X = panelX + margin + colWidth * 2;
        int col4X = panelX + margin + colWidth * 3;
        
        context.drawText(this.textRenderer, "玩家名称", col1X, startY, 0xFFFFAA00, true);
        context.drawText(this.textRenderer, "所在世界", col2X, startY, 0xFFFFAA00, true);
        context.drawText(this.textRenderer, "坐标", col3X, startY, 0xFFFFAA00, true);
        context.drawText(this.textRenderer, "群系", col4X, startY, 0xFFFFAA00, true);
        
        // 分隔线
        context.fill(panelX, startY + 12, panelX + panelW, startY + 13, 0xFF888888);
        
        // 玩家数据
        var players = PlayerDataManager.getInstance().getPlayers();
        int rowHeight = 22;
        int dataStartY = startY + 22;
        
        for (int i = 0; i < players.size() && i < 10; i++) {
            PlayerMonitorData player = players.get(i);
            int rowY = dataStartY + i * rowHeight;
            
            context.drawText(this.textRenderer, player.getPlayerName(), col1X, rowY, 0xFFFFFFFF, true);
            context.drawText(this.textRenderer, player.getDimensionDisplayName(), col2X, rowY, 0xFFFFFFFF, true);
            context.drawText(this.textRenderer, player.getFormattedCoords(), col3X, rowY, 0xFFFFFFFF, true);
            context.drawText(this.textRenderer, player.getBiomeDisplayName(), col4X, rowY, 0xFFFFFFFF, true);
        }
        
        // 底部提示
        String footer = "每5秒自动刷新  |  在线玩家: " + players.size();
        int footerWidth = this.textRenderer.getWidth(footer);
        context.drawText(this.textRenderer, footer, panelX + panelW - footerWidth - 10, panelY + panelH - 12, 0xFF888888, true);
        
        // 空数据提示
        if (players.isEmpty()) {
            String emptyMsg = "暂无玩家数据";
            int msgWidth = this.textRenderer.getWidth(emptyMsg);
            context.drawText(this.textRenderer, emptyMsg, panelX + (panelW - msgWidth) / 2, dataStartY + 30, 0xFF888888, true);
        }
    }
    
    private void refreshData() {
        ClientPlayNetworking.send(new RequestPlayerDataPayload());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}