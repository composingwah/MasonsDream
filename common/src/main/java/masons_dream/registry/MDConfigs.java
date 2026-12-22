package masons_dream.registry;

import masons_dream.config.MasonsDreamConfig;
import masons_dream.config.MasonsDreamRegistryConfig;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;

public class MDConfigs {

    public static MasonsDreamConfig CONFIG = ConfigApiJava.registerAndLoadConfig(MasonsDreamConfig::new);
    public static MasonsDreamRegistryConfig REGISTRY_CONFIG = ConfigApiJava.registerAndLoadConfig(MasonsDreamRegistryConfig::new);

    public static void load() {
    }
}
