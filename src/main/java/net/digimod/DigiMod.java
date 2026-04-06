package net.digimod;

import net.digimod.block.ModBlocks;
import net.digimod.item.ModItemGroups;
import net.digimod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DigiMod implements ModInitializer {
	public static final String MOD_ID = "digimod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}