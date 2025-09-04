package com.mod.mate.registry;

import com.mod.mate.Mate;
//import com.mod.mate.data.ModDataComponents;
//import com.mod.mate.models.Kettle;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, Mate.MODID);

    public static final DeferredHolder<Item, Item> MATE_LEAF = ITEMS.register("mate_leaf", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> MATE_STRAW = ITEMS.register("mate_straw", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> MATE_CUP_FULL = ITEMS.register("mate_cup_full", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> MATE_CUP_EMPTY = ITEMS.register("mate_cup_empty", () -> new Item(new Item.Properties()));

    /*public static final DeferredHolder<Item, Kettle> MATE_KETTLE = ITEMS.register("kettle", () ->
    new Kettle(new Item.Properties()
            .stacksTo(1) // usually one jar at a time
            .component(ModDataComponents.WATER_USES.get(), 0) // default value
    ));*/

    public static final DeferredHolder<Item, Item> MATE_SEEDS = ITEMS.register("mate_seeds", () -> new ItemNameBlockItem(ModBlocks.MATE_CROP.get(),new Item.Properties()));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}