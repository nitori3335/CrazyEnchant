package nfactory.crazyenchant.handler;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nfactory.crazyenchant.effect.RandomEffectApplier;
import nfactory.crazyenchant.registry.ModEnchantments;
import nfactory.crazyenchant.combat.CombatUtil;

@Mod.EventBusSubscriber
public class RandomEffectAttackHandler {

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity attacker = CombatUtil.getDirectMeleeAttacker(event.getSource(), event.getEntity().level());
        if (attacker == null) return;
        if (!(CombatUtil.didDamage(event))) return;

        ItemStack weapon = attacker.getMainHandItem();
        int level = EnchantmentHelper.getTagEnchantmentLevel(
                ModEnchantments.RANDOMEFFECT.get(),
                weapon
        );

        if (level > 0) {
            RandomEffectApplier.applyRandomEffect(event.getEntity(), level);
        }
    }
}
