package com.licht_meilleur.tree_of_yorishiro.registry;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import com.licht_meilleur.tree_of_yorishiro.block.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(TreeofYorishiroMod.MOD_ID);

    public static final DeferredRegister.Items BLOCK_ITEMS =
            DeferredRegister.createItems(TreeofYorishiroMod.MOD_ID);

    public static final DeferredBlock<Block> BUD_OF_YORISHIRO =
            BLOCKS.register("bud_of_yorishiro",
                    () -> new BudOfYorishiroBlock(BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, TreeofYorishiroMod.id("bud_of_yorishiro")))
                            .strength(0.3F)
                            .sound(SoundType.GRASS)
                            .noOcclusion()));

    public static final DeferredBlock<Block> GROWING_TREE_OF_YORISHIRO =
            register("growing_tree_of_yorishiro", GrowingTreeOfYorishiroBlock::new);

    public static final DeferredBlock<Block> TREE_OF_YORISHIRO_UNDER =
            register("tree_of_yorishiro_under",
                    () -> new TreeOfYorishiroPartBlock("tree_of_yorishiro_under", TreeOfYorishiroPartBlock.Part.UNDER));

    public static final DeferredBlock<Block> TREE_OF_YORISHIRO_MIDDLE =
            register("tree_of_yorishiro_middle",
                    () -> new TreeOfYorishiroPartBlock("tree_of_yorishiro_middle", TreeOfYorishiroPartBlock.Part.MIDDLE));

    public static final DeferredBlock<Block> TREE_OF_YORISHIRO_TOP =
            register("tree_of_yorishiro_top",
                    () -> new TreeOfYorishiroPartBlock("tree_of_yorishiro_top", TreeOfYorishiroPartBlock.Part.TOP));

    public static final DeferredBlock<Block> DEBUG_TREE_OF_YORISHIRO =
            register("debug_tree_of_yorishiro",
                    () -> new DebugTreeOfYorishiroBlock(BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, TreeofYorishiroMod.id("debug_tree_of_yorishiro")))
                            .strength(2.0f)
                            .sound(SoundType.WOOD)
                            .noOcclusion()));

    public static final DeferredBlock<Block> YORISHIRO_STONE =
            register("yorishiro_stone", YorishiroStoneBlock::new);

    public static final DeferredBlock<Block> YORISHIRO_TRUNK_COLLISION =
            BLOCKS.register("yorishiro_trunk_collision",
                    () -> new YorishiroTrunkCollisionBlock(BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, TreeofYorishiroMod.id("yorishiro_trunk_collision")))
                            .strength(-1.0F, 3600000.0F)
                            .noLootTable()
                            .noOcclusion()));

    public static final DeferredBlock<Block> SYOKUNIN_DESK_COLLISION =
            BLOCKS.register("syokunin_desk_collision",
                    () -> new SyokuninDeskCollisionBlock(BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, TreeofYorishiroMod.id("syokunin_desk_collision")))
                            .strength(0.1F)
                            .noOcclusion()));

    public static final DeferredBlock<Block> SYOKUNIN_DESK =
            register("syokunin_desk",
                    () -> new SyokuninDeskBlock(BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, TreeofYorishiroMod.id("syokunin_desk")))
                            .strength(2.0f)
                            .sound(SoundType.WOOD)
                            .noOcclusion()));

    private static <T extends Block> DeferredBlock<T> register(String name, java.util.function.Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);

        BLOCK_ITEMS.register(name,
                () -> new BlockItem(block.get(), new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, TreeofYorishiroMod.id(name)))));

        return block;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        BLOCK_ITEMS.register(bus);
        TreeofYorishiroMod.LOGGER.info("[TreeOfYorishiro] Registering blocks");
    }
}