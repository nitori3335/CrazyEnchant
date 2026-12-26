package nfactory.crazyenchant.handler;

import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nfactory.crazyenchant.CrazyEnchant;

@Mod.EventBusSubscriber(modid = CrazyEnchant.MODID)
public class ReloadEventHandler {

    @SubscribeEvent
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(new CEReloadListener());
        CrazyEnchant.LOGGER.info("CEReloadListener registered");
    }
}
