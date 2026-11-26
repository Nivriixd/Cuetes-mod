package com.cuetes;

import com.cuetes.block.LargeFireworkBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
        DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Cuetes.MODID);

    public static final Supplier<BlockEntityType<LargeFireworkBlockEntity>> LARGE_FIREWORK =
        BLOCK_ENTITIES.register("large_firework", () ->
            BlockEntityType.Builder.of(LargeFireworkBlockEntity::new, ModBlocks.LARGE_FIREWORK.get()).build(null));
}
