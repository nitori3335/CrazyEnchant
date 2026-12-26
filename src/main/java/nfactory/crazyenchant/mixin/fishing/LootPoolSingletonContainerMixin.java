package nfactory.crazyenchant.mixin.fishing;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntry;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import nfactory.crazyenchant.CrazyEnchant;
import nfactory.crazyenchant.access.IHateContainer;
import nfactory.crazyenchant.registry.ModEnchantments;
import nfactory.crazyenchant.loot.FishHaterLootState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Consumer;

@Mixin(LootPoolSingletonContainer.class)
public abstract class LootPoolSingletonContainerMixin implements IHateContainer {

    @Unique
    private int crazyenchant$hate;

    @Override
    public int crazyenchant$getHate() {
        return this.crazyenchant$hate;
    }

    @Override
    public void crazyenchant$setHate(int hate) {
        this.crazyenchant$hate = hate;
    }

    @Inject(method = "expand", at = @At("HEAD"))
    private void captureEnchantmentLevel(LootContext lootContext, Consumer<LootPoolEntry> consumer, CallbackInfoReturnable<Boolean> cir) {
        System.out.println("[CrazyEnchant] LootPoolSingletonContainer.expand called");
        try {
            ResourceLocation tableId = lootContext.getQueriedLootTableId();
            ItemStack tool = lootContext.getParamOrNull(LootContextParams.TOOL);

            System.out.println(
                    "[CrazyEnchant] table=" + tableId
                            + ", tool=" + tool
            );

            if (tool != null) {
                int level = EnchantmentHelper.getTagEnchantmentLevel(ModEnchantments.FISHHATER.get(), tool);
                FishHaterLootState.setEnchantLevel(level);
                System.out.println("[CrazyEnchant] Captured enchant level from TOOL: " + level);
            } else {
                FishHaterLootState.setEnchantLevel(0);
            }
        } catch (Exception e) {
            FishHaterLootState.setEnchantLevel(0);
            CrazyEnchant.LOGGER.error("[CrazyEnchant] Error capturing enchantment level", e);
        }
    }
}
