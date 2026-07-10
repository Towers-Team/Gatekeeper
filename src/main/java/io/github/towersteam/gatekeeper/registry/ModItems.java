package io.github.towersteam.gatekeeper.registry;

import io.github.towersteam.gatekeeper.Gatekeeper;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Gatekeeper.MOD_ID);

    public static final DeferredItem<DoubleHighBlockItem> GATEKEEPER_DOOR = ITEMS.register(
            "gatekeeper_door",
            () -> new DoubleHighBlockItem(ModBlocks.GATEKEEPER_DOOR.get(), new Item.Properties())
    );

    private ModItems() {
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
