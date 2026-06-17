package net.minecraftweter.colorfulbricks;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraftweter.colorfulbricks.Blocks.ModBlocks;
import net.minecraftweter.colorfulbricks.Item.ModItemGroups;
import net.minecraftweter.colorfulbricks.Item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColorfulBricks implements ModInitializer {
	public static final String MOD_ID = "colorfulbricks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}