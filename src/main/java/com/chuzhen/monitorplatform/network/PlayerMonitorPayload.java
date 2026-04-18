package com.chuzhen.monitorplatform.network;

import com.chuzhen.monitorplatform.MonitorPlatform;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record PlayerMonitorPayload(List<PlayerData> players) implements CustomPayload {
    
    public static final Id<PlayerMonitorPayload> ID = 
        new Id<>(Identifier.of(MonitorPlatform.MOD_ID, "player_data"));
    
    // 数据包编解码器
    public static final PacketCodec<PacketByteBuf, PlayerMonitorPayload> CODEC = 
        PacketCodec.ofStatic(
            PlayerMonitorPayload::encode,
            PlayerMonitorPayload::decode
        );
    
    private static void encode(PacketByteBuf buf, PlayerMonitorPayload payload) {
        buf.writeInt(payload.players.size());
        for (PlayerData data : payload.players) {
            buf.writeUuid(data.uuid);
            buf.writeString(data.name);
            buf.writeString(data.dimension);
            buf.writeDouble(data.x);
            buf.writeDouble(data.y);
            buf.writeDouble(data.z);
            buf.writeString(data.biome);
        }
    }
    
    private static PlayerMonitorPayload decode(PacketByteBuf buf) {
        int count = buf.readInt();
        List<PlayerData> players = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            players.add(new PlayerData(
                buf.readUuid(),
                buf.readString(),
                buf.readString(),
                buf.readDouble(),
                buf.readDouble(),
                buf.readDouble(),
                buf.readString()
            ));
        }
        return new PlayerMonitorPayload(players);
    }
    
    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
    
    // 内部数据类
    public record PlayerData(UUID uuid, String name, String dimension, 
                            double x, double y, double z, String biome) {}
}