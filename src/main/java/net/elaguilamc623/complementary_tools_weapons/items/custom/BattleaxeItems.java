package net.elaguilamc623.complementary_tools_weapons.items.custom;

import net.elaguilamc623.complementary_tools_weapons.Complementary_Tools_Weapons;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BattleaxeItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Complementary_Tools_Weapons.MOD_ID);

    public static final DeferredItem<Item> STONE_BATTLEAXE = ITEMS.register("stone_battleaxe",
            () -> new AxeItem(Tiers.STONE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.STONE, 8, -3.3F))));

    public static final DeferredItem<Item> IRON_BATTLEAXE = ITEMS.register("iron_battleaxe",
            () -> new AxeItem(Tiers.IRON, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.IRON, 8, -3.3F))));

    public static final DeferredItem<Item> GOLD_BATTLEAXE = ITEMS.register("gold_battleaxe",
            () -> new AxeItem(Tiers.GOLD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.GOLD, 8, -3.3F))));

    public static final DeferredItem<Item> DIAMOND_BATTLEAXE = ITEMS.register("diamond_battleaxe",
            () -> new AxeItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.DIAMOND, 8, -3.3F))));

    public static final DeferredItem<Item> NETHERITE_BATTLEAXE = ITEMS.register("netherite_battleaxe",
            () -> new AxeItem(Tiers.NETHERITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(Tiers.NETHERITE, 8, -3.3F))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
