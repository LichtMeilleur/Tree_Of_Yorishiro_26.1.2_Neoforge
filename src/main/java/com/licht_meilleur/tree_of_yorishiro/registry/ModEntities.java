package com.licht_meilleur.tree_of_yorishiro.registry;

import com.licht_meilleur.tree_of_yorishiro.TreeofYorishiroMod;
import com.licht_meilleur.tree_of_yorishiro.entity.ChibishiroEntity;
import com.licht_meilleur.tree_of_yorishiro.entity.YorisyokuninEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, TreeofYorishiroMod.MOD_ID);

    private static final ResourceKey<EntityType<?>> CHIBISHIRO_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, TreeofYorishiroMod.id("chibishiro"));

    private static final ResourceKey<EntityType<?>> YORISYOKUNIN_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, TreeofYorishiroMod.id("yorisyokunin"));

    public static final DeferredHolder<EntityType<?>, EntityType<ChibishiroEntity>> CHIBISHIRO =
            ENTITIES.register("chibishiro",
                    () -> EntityType.Builder.of(ChibishiroEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 0.9f)
                            .clientTrackingRange(80)
                            .updateInterval(3)
                            .build(CHIBISHIRO_KEY));

    public static final DeferredHolder<EntityType<?>, EntityType<YorisyokuninEntity>> YORISYOKUNIN =
            ENTITIES.register("yorisyokunin",
                    () -> EntityType.Builder.of(YorisyokuninEntity::new, MobCategory.MISC)
                            .sized(0.6f, 1.6f)
                            .clientTrackingRange(64)
                            .updateInterval(2)
                            .build(YORISYOKUNIN_KEY));

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
        bus.addListener(ModEntities::registerAttributes);
        TreeofYorishiroMod.LOGGER.info("[TreeOfYorishiro] Registering entities");
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CHIBISHIRO.get(), ChibishiroEntity.createAttributes().build());
        event.put(YORISYOKUNIN.get(), YorisyokuninEntity.createAttributes().build());
    }
}