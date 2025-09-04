package com.mod.mate.blocks;

import com.mod.mate.registry.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.ArrayList;
import java.util.List;

public class MateCropBlock extends CropBlock {

    public MateCropBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GRASS).noCollission().instabreak());
    }

    @Override
    protected Item getBaseSeedId() {
        return ModItems.MATE_SEEDS.get();
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> drops = new ArrayList<>();
        int age = state.getValue(this.getAgeProperty());
        if (age >= getMaxAge()) {
            drops.add(new ItemStack(ModItems.MATE_LEAF.get(), 1));
            drops.add(new ItemStack(ModItems.MATE_SEEDS.get(), 2));
        } else {
            drops.add(new ItemStack(ModItems.MATE_SEEDS.get()));
        }
        return drops;
    }
}