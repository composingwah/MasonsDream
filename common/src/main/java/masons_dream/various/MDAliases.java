package masons_dream.various;

import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;
import net.minecraft.resources.Identifier;

import java.util.List;

public class MDAliases {
    private MDAliases() {
    }

    static void addWoolConcreteAlias(String name) {
        Services.REGISTRY.addBlockAlias(Identifier.withDefaultNamespace(name), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
        Services.REGISTRY.addItemAlias(Identifier.withDefaultNamespace(name), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }

    static void forEachColor(String blocktype) {
        addWoolConcreteAlias("white_" + blocktype);
        addWoolConcreteAlias("light_gray_" + blocktype);
        addWoolConcreteAlias("gray_" + blocktype);
        addWoolConcreteAlias("black_" + blocktype);
        addWoolConcreteAlias("brown_" + blocktype);
        addWoolConcreteAlias("red_" + blocktype);
        addWoolConcreteAlias("orange_" + blocktype);
        addWoolConcreteAlias("yellow_" + blocktype);
        addWoolConcreteAlias("lime_" + blocktype);
        addWoolConcreteAlias("green_" + blocktype);
        addWoolConcreteAlias("cyan_" + blocktype);
        addWoolConcreteAlias("light_blue_" + blocktype);
        addWoolConcreteAlias("blue_" + blocktype);
        addWoolConcreteAlias("purple_" + blocktype);
        addWoolConcreteAlias("magenta_" + blocktype);
        addWoolConcreteAlias("pink_" + blocktype);
    }

    static void orpimentAliasFromString(String name, String newModID) {
        String oldName = name.replace("orpiment", "brimstone").replace("polished", "smooth");
        Services.REGISTRY.addBlockAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, oldName), Identifier.fromNamespaceAndPath(newModID, name));
        Services.REGISTRY.addItemAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, oldName), Identifier.fromNamespaceAndPath(newModID, name));
    }
    static void orpimentTileAliasFromID(Identifier id) {
        String oldName = id.getPath().replace("orpiment", "brimstone");
        Services.REGISTRY.addBlockAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, oldName), id);
        Services.REGISTRY.addItemAlias(Identifier.fromNamespaceAndPath(Constants.MOD_ID, oldName), id);
    }

    public static void load() {
        forEachColor("wool_stairs");
        forEachColor("wool_slab");
        forEachColor("concrete_stairs");
        forEachColor("concrete_slab");

        if (MDConfigAccess.bopCompat()) {
            orpimentAliasFromString("orpiment_stairs", Constants.BOP_ID);
            orpimentAliasFromString("orpiment_slab", Constants.BOP_ID);
            orpimentAliasFromString("orpiment_wall", Constants.BOP_ID);
            orpimentAliasFromString("polished_orpiment", Constants.BOP_ID);
            orpimentAliasFromString("polished_orpiment_stairs", Constants.BOP_ID);
            orpimentAliasFromString("polished_orpiment_slab", Constants.BOP_ID);
            orpimentAliasFromString("polished_orpiment_wall", Constants.BOP_ID);
            orpimentAliasFromString("polished_orpiment_pressure_plate", Constants.MOD_ID);
            orpimentAliasFromString("polished_orpiment_button", Constants.MOD_ID);
            List<BlockWithItemRegistryHandle<?>> orpimentBlocks = List.of(
                    MDCompatBOPBlocks.ORPIMENT_TILES,
                    MDCompatBOPBlocks.ORPIMENT_TILE_STAIRS,
                    MDCompatBOPBlocks.ORPIMENT_TILE_SLAB,
                    MDCompatBOPBlocks.ORPIMENT_TILE_WALL,
                    MDCompatBOPBlocks.ORPIMENT_TILE_FENCE,
                    MDCompatBOPBlocks.ORPIMENT_TILE_FENCE_GATE
            );
            for (BlockWithItemRegistryHandle<?> block : orpimentBlocks) {
                orpimentTileAliasFromID(block.block().id());
            }
        }
    }
}
