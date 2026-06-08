package com.licht_meilleur.tree_of_yorishiro;

import com.licht_meilleur.tree_of_yorishiro.registry.*;
import com.licht_meilleur.tree_of_yorishiro.screen.ModScreenHandlers;
import com.licht_meilleur.tree_of_yorishiro.world.ModFeatures;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(TreeofYorishiroMod.MOD_ID)
public class TreeofYorishiroMod {

    public static final String MOD_ID = "tree_of_yorishiro";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public TreeofYorishiroMod(IEventBus modBus) {
        LOGGER.info("[TreeOfYorishiro] Initializing");

        ModBlocks.register(modBus);
        ModItems.register(modBus);
        ModItemGroups.register(modBus);
        ModBlockEntities.register(modBus);
        ModEntities.register(modBus);
        ModScreenHandlers.register(modBus);
        ModFeatures.register(modBus);

        LOGGER.info("[TreeOfYorishiro] Initialized");
    }
}