package net.shellemech.firstmod.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.EventBus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.shellemech.firstmod.FirstMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FirstMod.MODID);

    public static final DeferredItem<Item> BISMOUTH = ITEMS.register("bismouth",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus EventBus) {
        ITEMS.register(EventBus);
    }
}
