package com.licht_meilleur.tree_of_yorishiro.client;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import com.licht_meilleur.tree_of_yorishiro.client.block.GrowingTreeOfYorishiroRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.block.SyokuninDeskPreviewRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.block.SyokuninDeskRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.block.TreeOfYorishiroRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.entity.ChibishiroRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.entity.YorisyokuninRenderer;
import com.licht_meilleur.tree_of_yorishiro.client.screen.TreeOfYorishiroScreen;
import com.licht_meilleur.tree_of_yorishiro.client.screen.YorisyokuninTradeScreen;
import com.licht_meilleur.tree_of_yorishiro.registry.ModBlockEntities;
import com.licht_meilleur.tree_of_yorishiro.registry.ModEntities;
import com.licht_meilleur.tree_of_yorishiro.screen.ModScreenHandlers;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(
        modid = TreeofYorishiroMod.MOD_ID,
        value = Dist.CLIENT

)
public final class TreeofYorishiroClient {

    private TreeofYorishiroClient() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                ModBlockEntities.GROWING_TREE_OF_YORISHIRO.get(),
                GrowingTreeOfYorishiroRenderer::new
        );

        event.registerBlockEntityRenderer(
                ModBlockEntities.TREE_PART.get(),
                TreeOfYorishiroRenderer::new
        );

        event.registerBlockEntityRenderer(
                ModBlockEntities.SYOKUNIN_DESK.get(),
                SyokuninDeskRenderer::new
        );

        event.registerEntityRenderer(
                ModEntities.CHIBISHIRO.get(),
                ChibishiroRenderer::new
        );

        event.registerEntityRenderer(
                ModEntities.YORISYOKUNIN.get(),
                YorisyokuninRenderer::new
        );
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(
                ModScreenHandlers.TREE_OF_YORISHIRO.get(),
                TreeOfYorishiroScreen::new
        );

        event.register(
                ModScreenHandlers.YORISYOKUNIN_TRADE.get(),
                YorisyokuninTradeScreen::new
        );
    }

}