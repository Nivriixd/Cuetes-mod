package com.cuetes;

import com.cuetes.block.LargeFireworkBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Cuetes.MODID);

    /** Cuete grande: semi-bloque (tubo delgado) que se coloca en el suelo. */
    public static final DeferredBlock<LargeFireworkBlock> LARGE_FIREWORK = BLOCKS.registerBlock(
        "large_firework", LargeFireworkBlock::new,
        BlockBehaviour.Properties.of()
            .instabreak()
            .sound(SoundType.WOOL)
            .noOcclusion()
            .pushReaction(PushReaction.DESTROY));
}
