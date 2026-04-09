package net.digimod.item;

import net.digimod.DigiMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item DIGINITE_INGOT = registerItem("diginite_ingot", new Item(new Item.Settings()));
    public static final Item RAW_DIGINITE = registerItem("raw_diginite", new Item(new Item.Settings()));
    public static final Item DIGINITE_NUGGET = registerItem("diginite_nugget",new Item(new Item.Settings()));

    public static final Item DIGINITE_SWORD = registerItem("diginite_sword",
            new SwordItem(ModToolMaterials.DIGINITE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DIGINITE,
                            3, -2.4f))));
    public static final Item DIGINITE_PICKAXE = registerItem("diginite_pickaxe",
            new PickaxeItem(ModToolMaterials.DIGINITE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DIGINITE,
                            1, -2.8f))));
    public static final Item DIGINITE_SHOVEL = registerItem("diginite_shovel",
            new ShovelItem(ModToolMaterials.DIGINITE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DIGINITE,
                            1.5f, -3.0f))));
    public static final Item DIGINITE_AXE = registerItem("diginite_axe",
            new AxeItem(ModToolMaterials.DIGINITE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DIGINITE,
                            6, -3.2f))));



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
