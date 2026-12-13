package masons_dream.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import masons_dream.config.MDConfigAccess;

import java.util.function.Consumer;

public class MDBiomeCatalystItem extends Item {
    public MDBiomeCatalystItem(Properties properties) {
        super(properties);
    }

    @SuppressWarnings({"NullableProblems", "deprecation"})
    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        String messageTranslationKey = "masons_dream.biomeStaffCatalyst.useless";
        if (!MDConfigAccess.biomeStaffRequiresCatalyst() || MDConfigAccess.biomeStaffDisabled()) {
            builder.accept(Component.translatableWithFallback(messageTranslationKey, "Useless with current mod config").withColor(11184810));
        }
    }
}
