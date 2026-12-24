package masons_dream;

import masons_dream.network.BiomeStaffSwingPayload;
import masons_dream.network.MasonsDreamNetwork;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class MDNeoForgeNetworkHandler {

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").optional().playToServer(
                BiomeStaffSwingPayload.TYPE,
                BiomeStaffSwingPayload.STREAM_CODEC,
                ((payload, context) -> context.enqueueWork(() -> {
                    MasonsDreamNetwork.handleBiomeStaffSwing((ServerPlayer) context.player());
                }))
        );
    }
}
