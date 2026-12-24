package nfactory.crazyenchant.config;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class ModConfigRegistration {

    @SuppressWarnings("removal")
    public static void register() {
        ModLoadingContext.get().registerConfig(
                ModConfig.Type.COMMON,
                CrazyEnchantConfig.SPEC,
                "crazyenchant.toml"
        );
    }
}
