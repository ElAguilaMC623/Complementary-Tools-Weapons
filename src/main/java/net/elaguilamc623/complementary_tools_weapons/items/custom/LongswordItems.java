package net.elaguilamc623.complementary_tools_weapons.items.custom;

import net.elaguilamc623.complementary_tools_weapons.Complementary_Tools_Weapons;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LongswordItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Complementary_Tools_Weapons.MOD_ID);

    public static final DeferredItem<Item> STONE_LONGSWORD = ITEMS.register("stone_longsword",
            () -> new SwordItem(Tiers.STONE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.STONE, 4, -2.6f))));

    public static final DeferredItem<Item> IRON_LONGSWORD = ITEMS.register("iron_longsword",
            () -> new SwordItem(Tiers.IRON, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.IRON, 4, -2.6f))));

    public static final DeferredItem<Item> GOLD_LONGSWORD = ITEMS.register("gold_longsword",
            () -> new SwordItem(Tiers.GOLD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.GOLD, 4, -2.6f))));

    public static final DeferredItem<Item> DIAMOND_LONGSWORD = ITEMS.register("diamond_longsword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 4, -2.6f))));

    public static final DeferredItem<Item> NETHERITE_LONGSWORD = ITEMS.register("netherite_longsword",
            () -> new SwordItem(Tiers.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 4, -2.6f))));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
