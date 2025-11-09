package net.thebestloyalist.imposterknife;

import net.fabricmc.api.ModInitializer;

import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.item.ModItemGroups;
import net.thebestloyalist.imposterknife.item.ModItems;

import java.util.logging.Logger;

import static java.util.logging.Logger.getLogger;


public class ImposterKnife implements ModInitializer {
	public static final String MOD_ID = "imposter-knife";
	public static final Logger LOGGER = getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}