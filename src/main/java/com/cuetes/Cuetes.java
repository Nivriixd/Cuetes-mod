package com.cuetes;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@Mod(Cuetes.MODID)
public class Cuetes {
    public static final String MODID = "cuetes";

    public Cuetes(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModDataComponents.COMPONENTS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModParticles.PARTICLES.register(modBus);
        modBus.addListener(this::registerPayloads);
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(BurstPayload.TYPE, BurstPayload.CODEC, ClientBurst::handle);
    }

    // Comando de prueba: /cuete burst <patron 0-1> <color hex>   ej: /cuete burst 0 ff2020
    private void registerCommands(RegisterCommandsEvent e) {
        e.getDispatcher().register(Commands.literal("cuete")
            .requires(s -> s.hasPermission(2))
            .then(Commands.literal("burst")
                .then(Commands.argument("pattern", IntegerArgumentType.integer(0, 1))
                    .then(Commands.argument("hex", StringArgumentType.word())
                        .executes(ctx -> {
                            var src = ctx.getSource();
                            var pos = src.getPosition().add(0, 20, 0);
                            int color = Integer.parseInt(StringArgumentType.getString(ctx, "hex"), 16) & 0xFFFFFF;
                            int pattern = IntegerArgumentType.getInteger(ctx, "pattern");
                            PacketDistributor.sendToPlayersNear(src.getLevel(), null,
                                pos.x, pos.y, pos.z, 512,
                                new BurstPayload(pos.x, pos.y, pos.z, pattern, color, 1.0f));
                            return 1;
                        })))));
    }
}
