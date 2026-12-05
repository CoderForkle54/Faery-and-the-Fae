package dev.sword_sparks.faerie_realm.registry;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import dev.sword_sparks.faerie_realm.FaerieRealm;
import dev.sword_sparks.faerie_realm.effect.EvergreenHealEffect;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FaerieRealm.MODID);

    public static final RegistryObject<MobEffect> EVERGREEN_HEAL =
            EFFECTS.register("evergreen_heal", EvergreenHealEffect::new);
}