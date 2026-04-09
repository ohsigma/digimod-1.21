package net.digimod.item;

import net.digimod.DigiMod;
import net.digimod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup DIGI_MOD_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(DigiMod.MOD_ID, "digi_mod"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.DIGINITE_INGOT))
                    .displayName(Text.translatable("itemgroup.digimod.digi_mod"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.DIGINITE_NUGGET);
                        entries.add(ModItems.DIGINITE_INGOT);
                        entries.add(ModItems.RAW_DIGINITE);
                        entries.add(ModBlocks.RAW_DIGINITE_BLOCK);
                        entries.add(ModBlocks.BLOCK_OF_DIGINITE);

                        //tools
                        entries.add(ModItems.DIGINITE_AXE);
                        entries.add(ModItems.DIGINITE_PICKAXE);
                        entries.add(ModItems.DIGINITE_SHOVEL);
                        entries.add(ModItems.DIGINITE_SWORD);



                    }).build());



    public static void registerItemGroups(){
        DigiMod.LOGGER.info("Registering Item Groups for " + DigiMod.MOD_ID);
    }
}
