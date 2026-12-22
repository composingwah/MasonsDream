package masons_dream.config;

import masons_dream.Constants;
import me.fzzyhmstrs.fzzy_config.annotations.Action;
import me.fzzyhmstrs.fzzy_config.annotations.ClientModifiable;
import me.fzzyhmstrs.fzzy_config.annotations.RequiresAction;
import me.fzzyhmstrs.fzzy_config.annotations.RootConfig;
import me.fzzyhmstrs.fzzy_config.api.SaveType;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.util.Translatable;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

@Translatable.Name("Mason's Dream - Registry Configuration")
@Translatable.Desc("Warning! Touches the registry, not advised to do in existing worlds, blocks can go missing!")
@RequiresAction(action = Action.RESTART)
@ClientModifiable
public class MasonsDreamRegistryConfig extends Config {

    public MasonsDreamRegistryConfig() {
        super(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "masons_dream_registry_config"));
    }

    @Name("Biomes O'Plenty compatibility")
    @Desc("Controls additions to the BOP-Blocksets. Does nothing if Biomes O'Plenty is not loaded")
    public ValidatedBoolean bopCompatibility = new ValidatedBoolean(true);

    @Name("Regions Unexplored compatibility")
    @Desc("Controls additions to the RU-Blocksets. Does nothing if Regions Unexplored is not loaded")
    public ValidatedBoolean ruCompatibility = new ValidatedBoolean(true);

    @Name("DropsBackport compatibility")
    @Desc("Controls additions to the backported Blocksets. Does nothing if DropsBackport is not loaded")
    public ValidatedBoolean dbpCompatibility = new ValidatedBoolean(true);

    @Name("Natures Spirit compatibility")
    @Desc("Controls additions to the Natures Spirit Blocksets. Does nothing if DropsBackport is not loaded")
    public ValidatedBoolean naturesSpiritCompatibility = new ValidatedBoolean(true);
}
