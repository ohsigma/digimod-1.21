package net.digimod.datagen;


import net.digimod.block.ModBlocks;
import net.digimod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter recipeExporter) {

    List<ItemConvertible> DIGINITE_SMELTABLES = List.of(ModItems.RAW_DIGINITE, ModBlocks.RAW_DIGINITE_BLOCK);

    offerSmelting(recipeExporter, DIGINITE_SMELTABLES, RecipeCategory.MISC, ModItems.DIGINITE_NUGGET, 1f, 200, "diginite");
    offerBlasting(recipeExporter, DIGINITE_SMELTABLES, RecipeCategory.MISC, ModItems.DIGINITE_NUGGET, 0.5f, 100, "diginite");

    offerReversibleCompactingRecipes(recipeExporter, RecipeCategory.MISC, ModItems.DIGINITE_NUGGET,
           RecipeCategory.MISC, ModItems.DIGINITE_INGOT);



    ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.BLOCK_OF_DIGINITE)
            .pattern("DDD")
            .pattern("DDD")
            .pattern("DDD")
            .input('D', ModItems.DIGINITE_INGOT)
            .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
            .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_PICKAXE)
                .pattern("DDD")
                .pattern(" S ")
                .pattern(" S ")
                .input('D', ModItems.DIGINITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_SHOVEL)
                .pattern(" D ")
                .pattern(" S ")
                .pattern(" S ")
                .input('D', ModItems.DIGINITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_SWORD)
                .pattern(" D ")
                .pattern(" D ")
                .pattern(" S ")
                .input('D', ModItems.DIGINITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
                .offerTo(recipeExporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_AXE)
                .pattern("DD ")
                .pattern("DS ")
                .pattern(" S ")
                .input('D', ModItems.DIGINITE_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
                .offerTo(recipeExporter);

    //    ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_INGOT)
    //           .pattern("NNN")
    //           .pattern("NNN")
    //            .pattern("NNN")
    //           .input('N', ModItems.DIGINITE_NUGGET)
    //           .criterion(hasItem(ModItems.DIGINITE_NUGGET), conditionsFromItem(ModItems.DIGINITE_NUGGET))
    //            .offerTo(recipeExporter);

  //  ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_NUGGET, 9)
  //          .input(ModItems.DIGINITE_INGOT)
  //          .criterion(hasItem(ModItems.DIGINITE_INGOT), conditionsFromItem(ModItems.DIGINITE_INGOT))
  //          .offerTo(recipeExporter);

  // ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DIGINITE_INGOT, 9)
  //          .input(ModBlocks.BLOCK_OF_DIGINITE)
  //          .criterion(hasItem(ModBlocks.BLOCK_OF_DIGINITE), conditionsFromItem(ModBlocks.BLOCK_OF_DIGINITE))
  //          .offerTo(recipeExporter);


    }
}
