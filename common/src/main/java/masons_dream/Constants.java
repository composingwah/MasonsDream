package masons_dream;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("SpellCheckingInspection")
public class Constants {

	public static final String MOD_ID = "masons_dream";
	public static final String MOD_NAME = "Mason's Dream";
	public static final String FZZY_CONFIG_ID = "fzzy_config";
	public static final String BOP_ID = "biomesoplenty";
	public static final String REGIONS_UE_ID = "regions_unexplored";
	public static final String NATURES_SPIRIT_ID = "natures_spirit";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(MOD_ID, name);
	}
}