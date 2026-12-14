package masons_dream.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.Map;

public record MDBlockSetTypes() {
    @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
    private static final Map<String, BlockSetType> TYPES = new Object2ObjectArrayMap<>();

    private static BlockSetType register(BlockSetType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static final BlockSetType NETHER_BRICKS = MDBlockSetTypes.register(
            new BlockSetType(
                    "nether_bricks", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.NETHER_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType DEEPSLATE = MDBlockSetTypes.register(
            new BlockSetType(
                    "deepslate_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.POLISHED_DEEPSLATE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType GILDED_BLACKSTONE = MDBlockSetTypes.register(
            new BlockSetType(
                    "gilded_blackstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.GILDED_BLACKSTONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType TUFF = MDBlockSetTypes.register(
            new BlockSetType(
                    "tuff_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.POLISHED_TUFF,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType DRIPSTONE = MDBlockSetTypes.register(
            new BlockSetType(
                    "dripstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.DRIPSTONE_BLOCK,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType CALCITE = MDBlockSetTypes.register(
            new BlockSetType(
                    "calcite_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.CALCITE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType STONES = MDBlockSetTypes.register(
            new BlockSetType(
                    "stones_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.STONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType NETHERRACK = MDBlockSetTypes.register(
            new BlockSetType(
                    "netherrack_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.NETHERRACK,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType MUD_BRICKS = MDBlockSetTypes.register(
            new BlockSetType(
                    "mud_bricks_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.MUD_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType BASALT = MDBlockSetTypes.register(
            new BlockSetType(
                    "basalt_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.BASALT,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType SULFUR = MDBlockSetTypes.register(
            new BlockSetType("sulfur", true, true, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.SULFUR,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType CINNABAR = MDBlockSetTypes.register(
            new BlockSetType("cinnabar", true, true, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.CINNABAR,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType RESIN = MDBlockSetTypes.register(
            new BlockSetType(
                    "resin_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.RESIN_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType REDSTONE = MDBlockSetTypes.register(
            new BlockSetType(
                    "redstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.METAL,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType OBSIDIAN = MDBlockSetTypes.register(
            new BlockSetType(
                    "obsidian", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.STONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType AMETHYST = MDBlockSetTypes.register(
            new BlockSetType(
                    "amethyst", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.AMETHYST,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType GLASS = MDBlockSetTypes.register(
            new BlockSetType(
                    "glass", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.GLASS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType BONE = MDBlockSetTypes.register(
            new BlockSetType(
                    "bone", true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.BONE_BLOCK,
                    SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
                    SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_OFF, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_ON
            )
    );
}
