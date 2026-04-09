package net.digimod.datagen;

import net.digimod.block.ModBlocks;
import net.digimod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
     //   addDrop(ModBlocks.BLOCK_OF_DIGINITE);
        addDrop(ModBlocks.RAW_DIGINITE_BLOCK, oreDrops(ModBlocks.RAW_DIGINITE_BLOCK, ModItems.RAW_DIGINITE));

    }
}
