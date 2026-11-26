package com.cuetes.block;

import com.cuetes.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class LargeFireworkBlockEntity extends BlockEntity {
    /** -1 = apagado; >= 0 = ticks que lleva encendido. */
    private int fuseTicks = -1;

    public LargeFireworkBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.LARGE_FIREWORK.get(), pos, state);
    }

    public int getFuseTicks() { return fuseTicks; }
    public void setFuseTicks(int ticks) { this.fuseTicks = ticks; setChanged(); }

    /** Se ejecuta cada tick en el servidor. */
    public static void tick(Level level, BlockPos pos, BlockState state, LargeFireworkBlockEntity be) {
        if (be.fuseTicks < 0) return;
        // TODO (siguiente fase): mecha, lanzamiento y estallido (BurstPayload).
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("FuseTicks", fuseTicks);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        fuseTicks = tag.contains("FuseTicks") ? tag.getInt("FuseTicks") : -1;
    }
}
