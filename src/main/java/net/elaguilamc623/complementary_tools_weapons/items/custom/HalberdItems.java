package net.elaguilamc623.complementary_tools_weapons.items.custom;

import net.elaguilamc623.complementary_tools_weapons.Complementary_Tools_Weapons;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class HalberdItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Complementary_Tools_Weapons.MOD_ID);

    public static final DeferredItem<Item> STONE_HALBERD = ITEMS.register("stone_halberd",
            () -> new AxeItem(Tiers.STONE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.STONE, 5, -2.8F))));

    public static final DeferredItem<Item> IRON_HALBERD = ITEMS.register("iron_halberd",
            () -> new AxeItem(Tiers.IRON, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.IRON, 5, -2.8F))));

    public static final DeferredItem<Item> GOLD_HALBERD = ITEMS.register("gold_halberd",
            () -> new AxeItem(Tiers.GOLD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.GOLD, 5, -2.8F))));

    public static final DeferredItem<Item> DIAMOND_HALBERD = ITEMS.register("diamond_halberd",
            () -> new AxeItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.DIAMOND, 5, -2.8F))));

    public static final DeferredItem<Item> NETHERITE_HALBERD = ITEMS.register("netherite_halberd",
            () -> new AxeItem(Tiers.NETHERITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.NETHERITE, 5, -2.8F))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
