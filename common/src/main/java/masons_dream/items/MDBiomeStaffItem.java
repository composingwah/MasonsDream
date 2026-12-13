package masons_dream.items;

import masons_dream.registry.MDBiomeTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.NonNull;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;


public class MDBiomeStaffItem extends Item {

    private final boolean completeColumn;
    private final int maxRadius;
    private final boolean finetuneable;

    public MDBiomeStaffItem(Properties properties, boolean completeColumn, int maxRadius, boolean finetuneable) {
        this.completeColumn = completeColumn;
        int horizontalRange = Math.clamp(maxRadius, 1, 100);
        this.maxRadius = Math.clamp(Math.round(horizontalRange * MDConfigAccess.biomeStaffRange()), 4, 256);
        int maxDurability = horizontalRange * 64;
        this.finetuneable = finetuneable;
        super(properties
                .durability(maxDurability)
                .stacksTo(1)
                .useCooldown(1.5F));
    }

    @SuppressWarnings("NullableProblems")
    @Override
    public boolean canDestroyBlock(ItemStack itemStack, BlockState state, Level level, BlockPos pos, LivingEntity user) {
        if (user.isShiftKeyDown()) {
            return false;
        }
        return super.canDestroyBlock(itemStack, state, level, pos, user);
    }

    public void biomeStaffSwing(ItemStack itemStack, Player player) { // used by the ServerGamePacketListenerImplMixin when punching while sneaking

        if (itemStack.has(MDDataComponents.SAVED_BIOME.get()) || itemStack.has(MDDataComponents.BIOME_STAFF_RANGE.get())) {
            ServerLevel level = (ServerLevel) player.level();
            level.playSound(null, player.getOnPos().offset(0,1,0), SoundEvents.ILLUSIONER_PREPARE_MIRROR, SoundSource.PLAYERS);
            level.playSound(null, player.getOnPos().offset(0,1,0), SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.PLAYERS);

            level.sendParticles(
                    ParticleTypes.FALLING_OBSIDIAN_TEAR,
                    player.getOnPos().getX() + 0.5,
                    player.getOnPos().getY() + 1,
                    player.getOnPos().getZ() + 0.5,
                    15,
                    3, 3, 3,
                    0.5
            );
        }

        player.level().playSound(null, player.getOnPos().offset(0,1,0), SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.4F, 0.6F);

        if (itemStack.has(MDDataComponents.BIOME_STAFF_RANGE.get()) && this.finetuneable) {
            itemStack.remove(MDDataComponents.BIOME_STAFF_RANGE.get());
        } else if (itemStack.has(MDDataComponents.SAVED_BIOME.get())) {
            itemStack.remove(MDDataComponents.SAVED_BIOME.get());
            if (itemStack.has(MDDataComponents.BIOME_STAFF_RANGE.get())) {
                itemStack.remove(MDDataComponents.BIOME_STAFF_RANGE.get());
            }
        }
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        BlockPos blockPos = player.getOnPos();
        Holder<Biome> currentBiome = level.getBiome(blockPos);
        ItemStack stack = player.getItemInHand(hand);
        Holder<Biome> savedBiome = stack.getOrDefault(MDDataComponents.SAVED_BIOME.get(), currentBiome);

        if (MDConfigAccess.biomeStaffDisabled()) {
            return InteractionResult.FAIL;
        }

        if (MDConfigAccess.biomeStaffRestrictedToOverworld() && !currentBiome.is(MDBiomeTags.BIOME_STAFF_WHITELIST)) {
            String wrongBiome = "masons_dream.biomeStaff.wrongBiome";

            player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.4F, 0.8F);
            player.sendOverlayMessage(Component.translatableWithFallback(wrongBiome, "The Biome Staff only works in the Overworld"));

            return InteractionResult.FAIL;
        }

        if (!stack.has(MDDataComponents.SAVED_BIOME.get())) { // When the biome staff is empty, save current biome
            stack.set(MDDataComponents.SAVED_BIOME.get(), currentBiome);
            player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
            player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
            player.playSound(SoundEvents.EVOKER_PREPARE_SUMMON);

            spawnParticles(level, blockPos, 20, ParticleTypes.HAPPY_VILLAGER);

            return InteractionResult.SUCCESS;
        }

        int currentRadius;
        if (stack.has(MDDataComponents.BIOME_STAFF_RANGE.get())) {
            //noinspection DataFlowIssue
            currentRadius = stack.get(MDDataComponents.BIOME_STAFF_RANGE.get());
        } else {
            currentRadius = maxRadius;
        }

        if (player.isShiftKeyDown()) { // When pressing shift, changes the radius of the Biome Staff, if possible

            if (!finetuneable) {
                player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.6F, 0.8F);
                return InteractionResult.FAIL;
            }

            player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
            player.playSound(SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON, 0.8F, 1.3F);

            int radiusModifier = (int) Math.ceil(MDConfigAccess.biomeStaffRange() * 4);
            int newRadius;
            if ((currentRadius - radiusModifier) < 2) {
                stack.remove(MDDataComponents.BIOME_STAFF_RANGE.get());
                return InteractionResult.SUCCESS;
            }
            else newRadius = currentRadius - radiusModifier;

            stack.set(MDDataComponents.BIOME_STAFF_RANGE.get(), newRadius);

            return InteractionResult.SUCCESS;
        }

        if (Objects.equals(stack.get(MDDataComponents.SAVED_BIOME.get()), currentBiome)) { // Do nothing when the current and saved biomes are the same
            String sameBiome = "masons_dream.biomeStaff.sameBiome";

            player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
            player.sendOverlayMessage(Component.translatableWithFallback(sameBiome, "Saved Biome and current Biome are the same!"));

            return InteractionResult.FAIL;
        }

        player.swing(hand);

        if (!player.isCreative() && MDConfigAccess.biomeStaffRequiresCatalyst()) { // If the use of Biome Catalysts is required, check if the player has one in his inventory
            ItemStack biomeCatalyst = null;
            for (int inventorySlot = 0; inventorySlot <= player.getInventory().getContainerSize(); inventorySlot++) {
                if (player.getInventory().getItem(inventorySlot).getItem().equals(MDItems.BIOME_CATALYST.get())) {
                    biomeCatalyst = player.getInventory().getItem(inventorySlot);
                    break;
                }
            }

            if ((biomeCatalyst == null)) { // If the player has no biome catalyst, do nothing
                String noCatalystFound = "masons_dream.biomeStaff.noBiomeCatalystFound";

                player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
                player.sendOverlayMessage(Component.translatableWithFallback(noCatalystFound, "No Biome Catalyst found!"));

                return InteractionResult.FAIL;
            }

            biomeCatalyst.shrink(1);
        }

        if (!player.isCreative() && !MDConfigAccess.biomeStaffRequiresCatalyst()) {
            stack.hurtAndBreak(1, player, hand);
        }

        // Change the biome with all the effects

        player.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.8F, 0.8F);
        player.playSound(SoundEvents.EVOKER_CAST_SPELL, 1, 0.8F);
        player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
        changeBiome(player, level, blockPos, currentBiome, savedBiome, currentRadius);

        spawnParticles(level, blockPos, 25, ParticleTypes.PORTAL);

        return InteractionResult.SUCCESS;

    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return itemStack.has(MDDataComponents.SAVED_BIOME.get());
    }

    @SuppressWarnings({"NullableProblems", "deprecation"})
    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (MDConfigAccess.biomeStaffDisabled()) {
            String biomeStaffDisabledKey = "masons_dream.biomeStaff.biomeStaffDisabled";
            String biomeStaffDisabled = "The Biome Staff features are currently disabled";
            builder.accept(Component.translatableWithFallback(biomeStaffDisabledKey, biomeStaffDisabled).withColor(13114900));
        }
        if (itemStack.has(MDDataComponents.SAVED_BIOME.get())) {
            Holder<Biome> savedBiome = itemStack.get(MDDataComponents.SAVED_BIOME.get());
            int currentRadius = itemStack.getOrDefault(MDDataComponents.BIOME_STAFF_RANGE.get(), maxRadius);
            if (savedBiome == null) {
                builder.accept(Component.literal("Error, saved biome is Null!"));
            } else {
                String biomeString = savedBiome.getRegisteredName();
                int indexOf = biomeString.indexOf(":");
                String biomeSource = biomeString.substring(0, indexOf);
                String biomeName = biomeString.substring(indexOf + 1);
                String biomeTranslationKey = "biome." + biomeSource + "." + biomeName;
                String messageTranslationKey = "masons_dream.biomeStaff.hoverTextStart";
                String messageRadiusTranslationKey = "masons_dream.biomeStaff.hoverTextRadius";

                int biomeColor = savedBiome.value().getFoliageColor();

                builder.accept(Component.translatableWithFallback(messageTranslationKey, "Saved Biome:").withColor(11184810));
                builder.accept(Component.literal(biomeSourceFormatted(biomeSource) + ":").append(Component.translatableWithFallback(biomeTranslationKey, biomeString)).withColor(biomeColor));

                if (itemStack.has(MDDataComponents.BIOME_STAFF_RANGE.get())) {
                    builder.accept(Component.translatableWithFallback(messageRadiusTranslationKey, "Current Radius:").append(" " + currentRadius).withColor(11184810));
                } else builder.accept(Component.translatableWithFallback(messageRadiusTranslationKey, "Current radius:").append(" max " + currentRadius).withColor(8421504));
            }
        }
        if (completeColumn) {
            String topToBottomEnabled = "masons_dream.biomeStaff.topToBottomEnabled";
            builder.accept(Component.translatableWithFallback(topToBottomEnabled, "Works in complete Column"));
        }
    }

    private void changeBiome(Player player, Level level, BlockPos pos, Holder<Biome> currentBiome, Holder<Biome> targetBiome, int radius) {
        if (!(player instanceof ServerPlayer)) return;
        if (level.isClientSide()) return;
        if (targetBiome == null) return;

        ServerLevel serverLevel = (ServerLevel) level;

        int fromY;
        int toY;
        if (completeColumn) {
            fromY = serverLevel.getMinY();
            toY = serverLevel.getMaxY();
        } else {
            fromY = Math.max(serverLevel.getMinY(), pos.getY() - radius);
            toY = Math.min(serverLevel.getMaxY(), pos.getY() + radius);
        }
        BlockPos from = pos.atY(fromY).offset(-radius, 0, -radius);
        BlockPos to = pos.atY(toY).offset(radius, 0, radius);
        BoundingBox region = BoundingBox.fromCorners(from, to);

        List<ChunkAccess> chunks = new ArrayList<>();

        for (int chunkZ = SectionPos.blockToSectionCoord(region.minZ()); chunkZ <= SectionPos.blockToSectionCoord(region.maxZ()); ++chunkZ) {
            for (int chunkX = SectionPos.blockToSectionCoord(region.minX()); chunkX <= SectionPos.blockToSectionCoord(region.maxX()); ++chunkX) {
                ChunkAccess chunk = serverLevel.getChunk(chunkX, chunkZ, ChunkStatus.FULL, true);

                chunks.add(chunk);
            }
        }

        MutableInt changedCount = new MutableInt(0);

        for (ChunkAccess chunk : chunks) { // Updates the biome data of all chunks that need to be accessed
            chunk.fillBiomesFromNoise(
                    makeResolver(changedCount, chunk, region, targetBiome, currentBiome),
                    serverLevel.getChunkSource().randomState().sampler());
            chunk.markUnsaved();
        }

        serverLevel.getChunkSource().chunkMap.resendBiomesForChunks(chunks);
    }

    private static BiomeResolver makeResolver(MutableInt count, ChunkAccess chunk, BoundingBox region, Holder<Biome> toFill, Holder<Biome> filter) {
        return (quartX, quartY, quartZ, _) -> { // returns the updated biome for each position
            int blockX = QuartPos.toBlock(quartX);
            int blockY = QuartPos.toBlock(quartY);
            int blockZ = QuartPos.toBlock(quartZ);
            Holder<Biome> currentBiome = chunk.getNoiseBiome(quartX, quartY, quartZ);
            if (region.isInside(blockX, blockY, blockZ) && filter.equals(currentBiome)) {
                count.increment();
                return toFill;
            } else {
                return currentBiome;
            }
        };
    }

    private static String biomeSourceFormatted(String input) { //Tries to format the Biome Source in a more readable way
        String readjusted = input.replace('_', ' ');
        String[] words = readjusted.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.equals("of") || word.equals("with")) {
                    result.append(word).append(" ");
                } else {
                    result.append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1))
                            .append(" ");
                }
            }
        }
        return result.toString().trim();
    }

    private static void spawnParticles(Level level, BlockPos pos, int particleAmount, ParticleOptions type) {
        for (int particles = 1; particles <= particleAmount; particles++) {
            double x = pos.getX() + (Math.random() * 2 - 1) * 2;
            double y = pos.getY() + (Math.random() * 2 - 1) * 2 + 1.5;
            double z = pos.getZ() + (Math.random() * 2 - 1) * 2;
            double drift = (Math.random() * 2 - 1) / 2;
            level.addParticle(type, x, y, z, drift, drift, drift);
        }
    }
}
