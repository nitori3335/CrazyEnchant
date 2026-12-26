package nfactory.crazyenchant.handler;

import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import nfactory.crazyenchant.data.manager.FishingEnchantLevelLimit;
import nfactory.crazyenchant.loot.SilkFortuneBlockFilter;
import org.jetbrains.annotations.NotNull;

public class CEReloadListener implements ResourceManagerReloadListener {

    @Override
    public void onResourceManagerReload(@NotNull ResourceManager manager) {
        SilkFortuneBlockFilter.rebuild();
        FishingEnchantLevelLimit.reload(manager);
    }
}
