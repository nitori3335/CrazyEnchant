package nfactory.crazyenchant.registry;

import net.minecraftforge.eventbus.api.IEventBus;

public class ModRegistries {

    public static void init(IEventBus bus) {
        ModEnchantments.ENCHANTMENT.register(bus);
        ModModifiers.MODIFIERS.register(bus);
    }
}
