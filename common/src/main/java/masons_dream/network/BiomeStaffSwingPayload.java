package masons_dream.network;

import masons_dream.Constants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record BiomeStaffSwingPayload() implements CustomPacketPayload {
    public static final BiomeStaffSwingPayload INSTANCE = new BiomeStaffSwingPayload();
    public static final CustomPacketPayload.Type<BiomeStaffSwingPayload> TYPE =
            new CustomPacketPayload.Type<>(Constants.id("biome_staff_swing"));

    public static final StreamCodec<FriendlyByteBuf, BiomeStaffSwingPayload> STREAM_CODEC =
            StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
