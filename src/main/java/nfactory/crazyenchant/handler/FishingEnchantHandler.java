package nfactory.crazyenchant.handler;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nfactory.crazyenchant.CrazyEnchant;
import nfactory.crazyenchant.loot.FishingEnchantLevelLimit;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = CrazyEnchant.MODID)
public class FishingEnchantHandler {

    @SubscribeEvent
    public static void onItemFished(ItemFishedEvent event) {
        if (event.getEntity().level().isClientSide) return;

        for (ItemStack stack : event.getDrops()) {
            rerollIfExceeded(stack, event.getEntity().getRandom());
        }
    }

    private static void rerollIfExceeded(ItemStack stack, RandomSource random) {
        Map<Enchantment, Integer> enchants = EnchantmentHelper.getEnchantments(stack);

        if (enchants.isEmpty()) return;

        boolean changed = false;
        Map<Enchantment, Integer> result = new HashMap<>(enchants);

        for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            Enchantment enchantment = entry.getKey();
            int level = entry.getValue();

            Integer limit = FishingEnchantLevelLimit.getLimit(enchantment);
            if (limit == null) continue;

            if (level > limit) {
                int newLevel = Mth.nextInt(random, 1, limit);
                result.put(enchantment, newLevel);
                changed = true;
            }
        }

        if (changed) {
            EnchantmentHelper.setEnchantments(result, stack);
        }
    }
}
