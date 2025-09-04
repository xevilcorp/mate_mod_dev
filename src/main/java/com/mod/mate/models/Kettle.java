// Kettle.java
/*package com.mod.mate.models;

import com.mod.mate.data.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class Kettle extends Item {
    public static final int MAX_WATER = 5;

    public Kettle(Properties props) {
        // give stacks a default of 0 water uses
        super(props.component(ModDataComponents.WATER_USES.get(), 0));
    }

    // ----- data helpers -----
    public static int getWaterUses(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.WATER_USES.get(), 0);
    }

    public static void setWaterUses(ItemStack stack, int uses) {
        stack.set(ModDataComponents.WATER_USES.get(), Mth.clamp(uses, 0, MAX_WATER));
    }

    // ----- vanilla item bar hooks (no client extensions needed) -----
    @Override
    public boolean isBarVisible(ItemStack stack) {
        // show when there’s any water; change to `true` if you always want it visible
        return getWaterUses(stack) > 0;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        // 0..13 px
        return Math.round(getWaterUses(stack) * 13f / MAX_WATER);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x3F76E4; // water blue
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();

        // Check if the block clicked is water
        if (level.getFluidState(pos).is(FluidTags.WATER)) {
            if (!level.isClientSide) {
                Kettle.setWaterUses(stack, MAX_WATER); // fill completely
            }

            // Play a sound
            level.playSound(player, pos, SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return super.useOn(context); // fallback
    }

}
*/