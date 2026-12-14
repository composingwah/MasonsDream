package masons_dream.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Map;
import java.util.stream.Stream;

public record MDWoodTypes() {
    private static final Map<String, WoodType> TYPES = new Object2ObjectArrayMap<>();

    private static WoodType register(WoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }

    public static final WoodType NETHER_BRICKS = MDWoodTypes.register(new WoodType(
            "nether_bricks", MDBlockSetTypes.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DEEPSLATE = MDWoodTypes.register(new WoodType(
                    "deepslate", MDBlockSetTypes.DEEPSLATE, SoundType.DEEPSLATE_TILES, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType GILDED_BLACKSTONE = MDWoodTypes.register(new WoodType(
                    "gilded_blackstone", MDBlockSetTypes.GILDED_BLACKSTONE, SoundType.GILDED_BLACKSTONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType TUFF = MDWoodTypes.register(new WoodType(
                    "tuff", MDBlockSetTypes.TUFF, SoundType.TUFF_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DRIPSTONE = MDWoodTypes.register(new WoodType(
                    "dripstone", MDBlockSetTypes.DRIPSTONE, SoundType.DRIPSTONE_BLOCK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CALCITE = MDWoodTypes.register(new WoodType(
                    "calcite", MDBlockSetTypes.CALCITE, SoundType.CALCITE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType STONE = MDWoodTypes.register(new WoodType(
                    "stone", MDBlockSetTypes.STONES, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType NETHERRACK = MDWoodTypes.register(new WoodType(
                    "netherrack", MDBlockSetTypes.NETHERRACK, SoundType.NETHERRACK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType MUD_BRICKS = MDWoodTypes.register(new WoodType(
                    "mud_bricks", MDBlockSetTypes.MUD_BRICKS, SoundType.MUD_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BASALT = MDWoodTypes.register(new WoodType(
                    "basalt", MDBlockSetTypes.BASALT, SoundType.BASALT, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType SULFUR = MDWoodTypes.register(new WoodType(
                    "sulfur", MDBlockSetTypes.SULFUR, SoundType.SULFUR, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CINNABAR = MDWoodTypes.register(new WoodType(
                    "cinnabar", MDBlockSetTypes.CINNABAR, SoundType.CINNABAR, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType RESIN = MDWoodTypes.register(new WoodType(
                    "resin", MDBlockSetTypes.RESIN, SoundType.RESIN_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType REDSTONE = MDWoodTypes.register(new WoodType(
                    "redstone", MDBlockSetTypes.REDSTONE, SoundType.METAL, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType OBSIDIAN = MDWoodTypes.register(new WoodType(
                    "obsidian", MDBlockSetTypes.OBSIDIAN, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType AMETHYST = MDWoodTypes.register(new WoodType(
            "amethyst", MDBlockSetTypes.AMETHYST, SoundType.AMETHYST, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType GLASS = MDWoodTypes.register(new WoodType(
                    "glass", MDBlockSetTypes.GLASS, SoundType.GLASS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BONE = MDWoodTypes.register(new WoodType(
            "bone", MDBlockSetTypes.BONE, SoundType.BONE_BLOCK, SoundType.BAMBOO_WOOD_HANGING_SIGN, SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE, SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN
    ));
}
