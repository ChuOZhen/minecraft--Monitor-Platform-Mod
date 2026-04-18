package com.chuzhen.monitorplatform.network;

import com.chuzhen.monitorplatform.MonitorPlatform;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/**
 * 客户端请求玩家数据的空数据包
 */
public record RequestPlayerDataPayload() implements CustomPayload {
    
    public static final Id<RequestPlayerDataPayload> ID = 
        new Id<>(Identifier.of(MonitorPlatform.MOD_ID, "request_data"));
    
    public static final PacketCodec<PacketByteBuf, RequestPlayerDataPayload> CODEC = 
        PacketCodec.ofStatic(
            (buf, payload) -> {},  // 编码：空数据
            buf -> new RequestPlayerDataPayload()  // 解码
        );
    
    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}