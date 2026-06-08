package com.licht_meilleur.tree_of_yorishiro.registry;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemGroups {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TreeofYorishiroMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TREE_OF_YORISHIRO_GROUP =
            CREATIVE_MODE_TABS.register("tree_of_yorishiro_group",
                    () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                            .title(Component.translatable("itemGroup.tree_of_yorishiro.group"))
                            .icon(() -> new ItemStack(ModItems.YORISHIRO_STONE.get()))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.YORISHIRO_STONE.get());
                                output.accept(ModItems.RAINBOW_SEED.get());
                                output.accept(ModItems.TREE_OF_YORISHIRO_ITEM.get());

                                output.accept(ModItems.YORISYOKUNIN_SUMMON.get());

                                output.accept(ModItems.STUDY_BOOK.get());
                                output.accept(ModItems.STUDY_SET.get());
                                output.accept(ModItems.HARD_STUDY_SET.get());

                                output.accept(ModItems.HEADBAND.get());
                                output.accept(ModItems.PUNCHING_SET.get());
                                output.accept(ModItems.RUNNING_SET.get());

                                output.accept(ModItems.BALL.get());
                                output.accept(ModItems.BUBBLE_SET.get());
                                output.accept(ModItems.GAME.get());

                                output.accept(ModItems.GLASSES_AND_PEN.get());
                                output.accept(ModItems.PUNCHING_MACHINE.get());
                                output.accept(ModItems.RUNNING_MACHINE.get());
                                output.accept(ModItems.STUDY_DESK.get());

                                output.accept(ModItems.DEBUG_TREE_OF_YORISHIRO_ITEM.get());
                            })
                            .build()
            );

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
        TreeofYorishiroMod.LOGGER.info("[TreeOfYorishiro] Registering item groups");
    }
}