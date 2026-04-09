package net.digimod.datagen;

import net.digimod.block.ModBlocks;
import net.digimod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_DIGINITE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLOCK_OF_DIGINITE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.DIGINITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.DIGINITE_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_DIGINITE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DIGINITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DIGINITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DIGINITE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DIGINITE_AXE, Models.HANDHELD);
    }
}
