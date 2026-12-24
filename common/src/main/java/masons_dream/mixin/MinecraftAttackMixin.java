package masons_dream.mixin;

import masons_dream.items.MDBiomeStaffItem;
import masons_dream.network.MasonsDreamNetwork;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftAttackMixin {
    @Inject(method = "startAttack", at = @At("HEAD"))
    private void masonsDream$onAttack(CallbackInfoReturnable<Boolean> cir) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null
                && player.isShiftKeyDown()
                && player.getMainHandItem().getItem() instanceof MDBiomeStaffItem) {
            MasonsDreamNetwork.sendBiomeStaffSwing();
        }
    }
}
