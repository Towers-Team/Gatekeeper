package io.github.towersteam.gatekeeper;

import io.github.towersteam.gatekeeper.registry.ModBlocks;
import io.github.towersteam.gatekeeper.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Gatekeeper.MOD_ID)
public final class Gatekeeper {
    public static final String MOD_ID = "gatekeeper";

    public Gatekeeper(IEventBus modBus) {
        ModBlocks.register(modBus);
        ModItems.register(modBus);
    }
}
