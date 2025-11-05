package net.thebestloyalist.loyalist_mod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Rarity;
import net.thebestloyalist.loyalist_mod.LoyalistMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.thebestloyalist.loyalist_mod.block.ModBlocks;

import javax.tools.Tool;
import java.util.function.Function;

public class ModItems {

    public static final Item COIN_MOLD = registerItem("coin_mold", Item::new);
    public static final Item RAW_MONULITE = registerItem("raw_monulite", Item::new);
    public static final Item MONULITE_INGOT = registerItem("monulite_ingot", Item::new);
    public static final Item MONULITE_OOZ = registerItem("monulite_ooz", Item::new);
    public static final Item MONULITE_COIN = registerItem("monulite_coin", Item::new);
    public static final Item MONULITE_COIN_STACK = registerItem("monulite_coin_stack", Item::new);

    public static final Item MONULITE_SWORD = registerItem("monulite_sword",
            setting -> new Item(setting.sword(ModToolMaterials.MONULITE_SWORD,4, -2.4f).rarity(Rarity.EPIC)));

    public static final Item MONULITE_PICKAXE = registerItem("monulite_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.MONULITE_PICKAXE,2, -2.8f).rarity(Rarity.EPIC)));

    public static final Item MONULITE_SHOVEL = registerItem("monulite_shovel",
            setting -> new Item(setting.shovel(ModToolMaterials.MONULITE_SHOVEL,2, -3.0f).rarity(Rarity.EPIC)));

    public static final Item MONULITE_AXE = registerItem("monulite_axe",
            setting -> new Item(setting.axe(ModToolMaterials.MONULITE_AXE,6, -3.0f).rarity(Rarity.EPIC)));

    public static final Item MONULITE_HOE = registerItem("monulite_hoe",
            setting -> new Item(setting.sword(ModToolMaterials.MONULITE_HOE,1, 0.0f).rarity(Rarity.EPIC)));


    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(LoyalistMod.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(LoyalistMod.MOD_ID, name)))));
    }
    public static void registerModItems() {
        LoyalistMod.LOGGER.info("Registering Mod Items for " + LoyalistMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries ->{
            fabricItemGroupEntries.add(RAW_MONULITE);
            fabricItemGroupEntries.add(MONULITE_INGOT);
            fabricItemGroupEntries.add(MONULITE_OOZ);
            fabricItemGroupEntries.add(COIN_MOLD);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(fabricItemGroupEntries ->{
            fabricItemGroupEntries.add(MONULITE_COIN);
            fabricItemGroupEntries.add(MONULITE_COIN_STACK);

        });
    }
}