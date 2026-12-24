package nfactory.crazyenchant.handler;

import net.minecraftforge.eventbus.api.IEventBus;

public class ModEventHandlers {

    public static void register(IEventBus modEventBus) {
        modEventBus.register(ConfigEventHandler.class);
    }
}
