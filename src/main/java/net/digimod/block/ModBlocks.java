package net.digimod.block;

import net.digimod.DigiMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block BLOCK_OF_DIGINITE = registerBlock("block_of_diginite",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    public static final Block RAW_DIGINITE_BLOCK = registerBlock("raw_diginite_block",
            new Block(AbstractBlock.Settings.create().strength(3f)
                    .requiresTool()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(DigiMod.MOD_ID, name), block);

    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(DigiMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks(){
        DigiMod.LOGGER.info("Registering Mod Blocks for " + DigiMod.MOD_ID);

        //  ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(fabricItemGroupEntries -> {
        //        fabricItemGroupEntries.add(ModBlocks.BLOCK_OF_DIGINITE);
          //      fabricItemGroupEntries.add(ModBlocks.RAW_DIGINITE_BLOCK);
        //});
    }
}
