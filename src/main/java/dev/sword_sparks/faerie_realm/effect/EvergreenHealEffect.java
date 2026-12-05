package dev.sword_sparks.faerie_realm.effect;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class EvergreenHealEffect extends MobEffect {

    public EvergreenHealEffect() {
        // NEUTRAL category, evergreen-tinted swirl particles (ARGB)
        super(MobEffectCategory.NEUTRAL, 0x3FE04F);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        super.applyEffectTick(entity, amplifier);

        if (entity.getHealth() < entity.getMaxHealth()) {
            float healAmount = 0.5F * (amplifier + 1);

            // Evergreen bonus: doubled healing while standing on nature blocks
            if (isOnNatureBlock(entity)) {
                healAmount *= 2.0F;
                // break-block particle event using moss as the flavor
                entity.level().levelEvent(2001, entity.blockPosition(),
                        Block.getId(Blocks.MOSS_BLOCK.defaultBlockState()));
            }

            entity.heal(healAmount);
        }
    }

    private boolean isOnNatureBlock(LivingEntity entity) {
        BlockPos below = entity.blockPosition().below();
        BlockState state = entity.level().getBlockState(below);
        return state.is(Blocks.GRASS_BLOCK)
                || state.is(Blocks.MOSS_BLOCK)
                || state.is(Blocks.MOSS_CARPET)
                || state.is(Blocks.PODZOL)
                || state.is(Blocks.DIRT);
                //|| state.is(dev.sword_sparks.faerierealm.registry.ModBlocks.SACRED_SOIL.get());
        // remove the SACRED_SOIL line if that block doesn't exist yet
    }

    // Lv I heals every 30 ticks, each level halves the interval
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        int interval = 30 >> amplifier;
        return interval > 0 ? duration % interval == 0 : true;
    }
}