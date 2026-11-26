package com.cuetes;

import com.cuetes.item.LighterItem;
import com.cuetes.item.SmallFirecrackerItem;
import com.cuetes.item.SparklerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Cuetes.MODID);

    // --- Los 3 tipos de cuete
    public static final DeferredItem<BlockItem> LARGE_FIREWORK = ITEMS.register("large_firework",
        () -> new BlockItem(ModBlocks.LARGE_FIREWORK.get(), new Item.Properties()));
    public static final DeferredItem<SparklerItem> SPARKLER = ITEMS.registerItem("sparkler",
        SparklerItem::new, new Item.Properties().stacksTo(16));
    public static final DeferredItem<SmallFirecrackerItem> SMALL_FIREWORK = ITEMS.registerItem("small_firecracker",
        SmallFirecrackerItem::new, new Item.Properties());

    // --- Herramienta
    public static final DeferredItem<LighterItem> LIGHTER = ITEMS.registerItem("lighter",
        LighterItem::new, new Item.Properties().durability(64));

    // --- Ingredientes
    public static final DeferredItem<Item> FUSE = ITEMS.registerSimpleItem("fuse");
    public static final DeferredItem<Item> FIREWORK_TUBE = ITEMS.registerSimpleItem("firework_tube");
}
