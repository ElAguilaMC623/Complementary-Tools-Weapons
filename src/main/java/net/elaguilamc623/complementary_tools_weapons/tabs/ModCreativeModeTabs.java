package net.elaguilamc623.complementary_tools_weapons.tabs;

import net.elaguilamc623.complementary_tools_weapons.Complementary_Tools_Weapons;
import net.elaguilamc623.complementary_tools_weapons.items.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Complementary_Tools_Weapons.MOD_ID);

    public static final Supplier<CreativeModeTab> COMPLEMENTARY_TOOLS_WEAPONS = CREATIVE_MODE_TAB.register("complementary_tools_and_weapons_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(GreatswordItems.DIAMOND_GREATSWORD.get()))
                    .title(Component.translatable("creativetab.complementary_tools_weapons.complementary_tools_and_weapons_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(LongswordItems.STONE_LONGSWORD);
                        output.accept(LongswordItems.IRON_LONGSWORD);
                        output.accept(LongswordItems.GOLD_LONGSWORD);
                        output.accept(LongswordItems.DIAMOND_LONGSWORD);
                        output.accept(LongswordItems.NETHERITE_LONGSWORD);

                        output.accept(GreatswordItems.STONE_GREATSWORD);
                        output.accept(GreatswordItems.IRON_GREATSWORD);
                        output.accept(GreatswordItems.GOLD_GREATSWORD);
                        output.accept(GreatswordItems.DIAMOND_GREATSWORD);
                        output.accept(GreatswordItems.NETHERITE_GREATSWORD);

                        output.accept(HammerItems.STONE_HAMMER);
                        output.accept(HammerItems.IRON_HAMMER);
                        output.accept(HammerItems.GOLD_HAMMER);
                        output.accept(HammerItems.DIAMOND_HAMMER);
                        output.accept(HammerItems.NETHERITE_HAMMER);

                        output.accept(BattleaxeItems.STONE_BATTLEAXE);
                        output.accept(BattleaxeItems.IRON_BATTLEAXE);
                        output.accept(BattleaxeItems.GOLD_BATTLEAXE);
                        output.accept(BattleaxeItems.DIAMOND_BATTLEAXE);
                        output.accept(BattleaxeItems.NETHERITE_BATTLEAXE);

                        output.accept(HalberdItems.STONE_HALBERD);
                        output.accept(HalberdItems.IRON_HALBERD);
                        output.accept(HalberdItems.GOLD_HALBERD);
                        output.accept(HalberdItems.DIAMOND_HALBERD);
                        output.accept(HalberdItems.NETHERITE_HALBERD);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
