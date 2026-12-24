package nfactory.crazyenchant;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import nfactory.crazyenchant.config.ModConfigRegistration;
import nfactory.crazyenchant.handler.ModEventHandlers;
import nfactory.crazyenchant.registry.ModRegistries;
import org.slf4j.Logger;

@Mod(CrazyEnchant.MODID)
public class CrazyEnchant {
    public static final String MODID = "crazyenchant";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CrazyEnchant() {
        @SuppressWarnings("removal")
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModRegistries.init(modEventBus);
        ModEventHandlers.register(modEventBus);
        ModConfigRegistration.register();
    }
}
