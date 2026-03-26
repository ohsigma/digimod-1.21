package net.digimod.item;

import net.digimod.DigiMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item DIGINITE_INGOT = registerItem("diginite_ingot", new Item(new Item.Settings()));
    public static final Item RAW_DIGINITE = registerItem("raw_diginite", new Item(new Item.Settings()));
    public static final Item DIGINITE_NUGGET = registerItem("diginite_nugget",new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(DigiMod.MOD_ID, name), item);
    }

    public static void registerModItems(){
        DigiMod.LOGGER.info("Registering Mod Items for " + DigiMod.MOD_ID);

        //ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
          //  fabricItemGroupEntries.add(DIGINITE_INGOT);
          //  fabricItemGroupEntries.add(RAW_DIGINITE);
           // fabricItemGroupEntries.add(DIGINITE_NUGGET);
       // });
    }
}
