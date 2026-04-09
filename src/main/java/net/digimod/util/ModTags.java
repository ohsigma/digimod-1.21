package net.digimod.util;

import net.digimod.DigiMod;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;


public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_DIGINITE_TOOL = createTag("needs_diginite_tool");
        public static final TagKey<Block> INCORRECT_FOR_DIGINITE_TOOL = createTag("incorrect_for_diginite_tool");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(DigiMod.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(DigiMod.MOD_ID, name));
        }


    }
}
