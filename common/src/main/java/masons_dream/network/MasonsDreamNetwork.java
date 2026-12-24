package masons_dream.network;

import masons_dream.items.MDBiomeStaffItem;
import masons_dream.services.Services;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public class MasonsDreamNetwork {

    public static void handleBiomeStaffSwing(ServerPlayer player) {
        if (!player.isShiftKeyDown()) return;
        ItemStack stack = player.getMainHandItem();
        if (stack.getItem() instanceof MDBiomeStaffItem staff) {
            staff.biomeStaffSwing(stack, player);
        }
    }

    public static void sendBiomeStaffSwing() {
        Services.PLATFORM.sendToServer(BiomeStaffSwingPayload.INSTANCE);
    }
}
