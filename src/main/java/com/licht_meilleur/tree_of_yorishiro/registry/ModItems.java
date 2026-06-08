package com.licht_meilleur.tree_of_yorishiro.registry;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import com.licht_meilleur.tree_of_yorishiro.item.TreeOfYorishiroItem;
import com.licht_meilleur.tree_of_yorishiro.item.YorisyokuninSummonItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(TreeofYorishiroMod.MOD_ID);

    public static final DeferredItem<Item> RAINBOW_SEED =
            ITEMS.register("rainbow_seed",
                    () -> new BlockItem(ModBlocks.BUD_OF_YORISHIRO.get(), props("rainbow_seed")));

    public static final DeferredItem<Item> YORISHIRO_STONE =
            ITEMS.register("yorishiro_stone_item",
                    () -> new BlockItem(ModBlocks.YORISHIRO_STONE.get(), props("yorishiro_stone_item")));

    public static final DeferredItem<Item> STUDY_BOOK =
            ITEMS.register("study_book", () -> new Item(props("study_book")));
    public static final DeferredItem<Item> STUDY_SET =
            ITEMS.register("study_set", () -> new Item(props("study_set")));
    public static final DeferredItem<Item> HARD_STUDY_SET =
            ITEMS.register("hard_study_set", () -> new Item(props("hard_study_set")));

    public static final DeferredItem<Item> HEADBAND =
            ITEMS.register("headband", () -> new Item(props("headband")));
    public static final DeferredItem<Item> PUNCHING_SET =
            ITEMS.register("punching_set", () -> new Item(props("punching_set")));
    public static final DeferredItem<Item> RUNNING_SET =
            ITEMS.register("running_set", () -> new Item(props("running_set")));

    public static final DeferredItem<Item> BALL =
            ITEMS.register("ball", () -> new Item(props("ball")));
    public static final DeferredItem<Item> BUBBLE_SET =
            ITEMS.register("bubble_set", () -> new Item(props("bubble_set")));
    public static final DeferredItem<Item> GAME =
            ITEMS.register("game", () -> new Item(props("game")));

    public static final DeferredItem<Item> GLASSES_AND_PEN =
            ITEMS.register("glasses_and_pen", () -> new Item(props("glasses_and_pen")));
    public static final DeferredItem<Item> PUNCHING_MACHINE =
            ITEMS.register("punching_machine", () -> new Item(props("punching_machine")));
    public static final DeferredItem<Item> RUNNING_MACHINE =
            ITEMS.register("running_machine", () -> new Item(props("running_machine")));
    public static final DeferredItem<Item> STUDY_DESK =
            ITEMS.register("study_desk", () -> new Item(props("study_desk")));

    public static final DeferredItem<Item> YORISYOKUNIN_SUMMON =
            ITEMS.register("yorisyokunin_item",
                    () -> new YorisyokuninSummonItem(props("yorisyokunin_item").stacksTo(16)));

    public static final DeferredItem<Item> TREE_OF_YORISHIRO_ITEM =
            ITEMS.register("tree_of_yorishiro_item",
                    () -> new TreeOfYorishiroItem(props("tree_of_yorishiro_item").stacksTo(1)));

    public static final DeferredItem<Item> DEBUG_TREE_OF_YORISHIRO_ITEM =
            ITEMS.register("debug_tree_of_yorishiro_item",
                    () -> new BlockItem(ModBlocks.DEBUG_TREE_OF_YORISHIRO.get(), props("debug_tree_of_yorishiro_item").stacksTo(1)));

    private static Item.Properties props(String name) {
        return new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, TreeofYorishiroMod.id(name)));
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
        TreeofYorishiroMod.LOGGER.info("[TreeOfYorishiro] Registering items");
    }
}