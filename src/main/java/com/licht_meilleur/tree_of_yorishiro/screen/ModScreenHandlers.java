package com.licht_meilleur.tree_of_yorishiro.screen;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import com.licht_meilleur.tree_of_yorishiro.block.entity.SyokuninDeskBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModScreenHandlers {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, TreeofYorishiroMod.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<TreeOfYorishiroScreenHandler>> TREE_OF_YORISHIRO =
            MENUS.register("tree_of_yorishiro",
                    () -> IMenuTypeExtension.create(ModScreenHandlers::createTreeOfYorishiroFromBuf));

    public static final DeferredHolder<MenuType<?>, MenuType<YorisyokuninTradeScreenHandler>> YORISYOKUNIN_TRADE =
            MENUS.register("yorisyokunin_trade",
                    () -> IMenuTypeExtension.create(ModScreenHandlers::createYorisyokuninTradeFromBuf));

    public static void register(IEventBus bus) {
        MENUS.register(bus);
        TreeofYorishiroMod.LOGGER.info("[TreeOfYorishiro] Registering screen handlers");
    }

    private static TreeOfYorishiroScreenHandler createTreeOfYorishiro(
            int syncId,
            Inventory inv,
            TreeOfYorishiroMenuData data
    ) {
        return new TreeOfYorishiroScreenHandler(syncId, inv, data.pos());
    }

    private static YorisyokuninTradeScreenHandler createYorisyokuninTrade(
            int syncId,
            Inventory inv,
            YorisyokuninTradeMenuData data
    ) {
        var level = inv.player.level();

        SyokuninDeskBlockEntity be = null;
        var raw = level.getBlockEntity(data.pos());
        if (raw instanceof SyokuninDeskBlockEntity desk) {
            be = desk;
        }

        return new YorisyokuninTradeScreenHandler(syncId, inv, be, data.pos());
    }

    private static TreeOfYorishiroScreenHandler createTreeOfYorishiroFromBuf(
            int syncId,
            Inventory inv,
            RegistryFriendlyByteBuf buf
    ) {
        return new TreeOfYorishiroScreenHandler(syncId, inv, buf.readBlockPos());
    }

    private static YorisyokuninTradeScreenHandler createYorisyokuninTradeFromBuf(
            int syncId,
            Inventory inv,
            RegistryFriendlyByteBuf buf
    ) {
        BlockPos pos = buf.readBlockPos();

        SyokuninDeskBlockEntity be = null;
        var raw = inv.player.level().getBlockEntity(pos);
        if (raw instanceof SyokuninDeskBlockEntity desk) {
            be = desk;
        }

        return new YorisyokuninTradeScreenHandler(syncId, inv, be, pos);
    }
}