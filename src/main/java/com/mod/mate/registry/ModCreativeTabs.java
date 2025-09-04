package com.mod.mate.registry;

import com.mod.mate.Mate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, Mate.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> MATE_TAB = TABS.register("mate_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.MATE_LEAF.get()))
                    .title(Component.translatable("itemGroup.mate_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.MATE_LEAF.get());
                        output.accept(ModItems.MATE_SEEDS.get());
                        output.accept(ModItems.MATE_STRAW.get());
                        //output.accept(ModItems.MATE_KETTLE.get());
                        output.accept(ModItems.MATE_CUP_FULL.get());
                        output.accept(ModItems.MATE_CUP_EMPTY.get());
                        output.accept(ModBlocks.MATE_CROP.get().asItem());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}