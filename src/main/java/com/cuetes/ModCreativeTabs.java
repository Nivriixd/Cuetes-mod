package com.cuetes;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Cuetes.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cuetes"))
            .icon(() -> new ItemStack(ModItems.LARGE_FIREWORK.get()))
            .displayItems((params, out) -> {
                out.accept(ModItems.LARGE_FIREWORK.get());
                out.accept(ModItems.SPARKLER.get());
                out.accept(ModItems.SMALL_FIREWORK.get());
                out.accept(ModItems.LIGHTER.get());
                out.accept(ModItems.FUSE.get());
                out.accept(ModItems.FIREWORK_TUBE.get());
            })
            .build());
}
