package net.elaguilamc623.complementary_tools_weapons.items.custom;

import net.elaguilamc623.complementary_tools_weapons.Complementary_Tools_Weapons;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class GreatswordItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Complementary_Tools_Weapons.MOD_ID);

    public static final DeferredItem<Item> STONE_GREATSWORD = ITEMS.register("stone_greatsword",
            () -> new SwordItem(Tiers.STONE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.STONE, 6, -2.9F))));

    public static final DeferredItem<Item> IRON_GREATSWORD = ITEMS.register("iron_greatsword",
            () -> new SwordItem(Tiers.IRON, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.IRON, 6, -2.9F))));

    public static final DeferredItem<Item> GOLD_GREATSWORD = ITEMS.register("gold_greatsword",
            () -> new SwordItem(Tiers.GOLD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.GOLD, 6, -2.9F))));

    public static final DeferredItem<Item> DIAMOND_GREATSWORD = ITEMS.register("diamond_greatsword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 6, -2.9F))));

    public static final DeferredItem<Item> NETHERITE_GREATSWORD = ITEMS.register("netherite_greatsword",
            () -> new SwordItem(Tiers.NETHERITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 6, -2.9F))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
