package com.mod.mate.registry;

import com.mod.mate.Mate;
import com.mod.mate.blocks.MateCropBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, Mate.MODID);

    public static final DeferredHolder<Block, MateCropBlock> MATE_CROP = BLOCKS.register("mate_crop", MateCropBlock::new);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}