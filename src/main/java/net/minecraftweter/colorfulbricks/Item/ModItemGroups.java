package net.minecraftweter.colorfulbricks.Item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Blocks;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraftweter.colorfulbricks.Blocks.ModBlocks;
import net.minecraftweter.colorfulbricks.ColorfulBricks;
import static net.minecraftweter.colorfulbricks.Item.ModItems.*;
import static net.minecraftweter.colorfulbricks.Blocks.ModBlocks.*;

public class ModItemGroups {

    public static final ItemGroup COLORFUL_BRICKS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ColorfulBricks.MOD_ID, "colorful_bricks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(RED_BRICKS))
                    .displayName(Text.translatable("itemGroup.colorfulbricks.colorful_bricks"))
                    .entries((displayContext, entries) -> {
                        entries.add(WHITE_BRICK);
                        entries.add(LIGHTGRAY_BRICK);
                        entries.add(GRAY_BRICK);
                        entries.add(BLACK_BRICK);
                        entries.add(Items.BRICK);
                        entries.add(RED_BRICK);
                        entries.add(ORANGE_BRICK);
                        entries.add(YELLOW_BRICK);
                        entries.add(LIME_BRICK);
                        entries.add(GREEN_BRICK);
                        entries.add(CYAN_BRICK);
                        entries.add(LIGHTBLUE_BRICK);
                        entries.add(BLUE_BRICK);
                        entries.add(PURPLE_BRICK);
                        entries.add(MAGENTA_BRICK);
                        entries.add(PINK_BRICK);
                        entries.add(WHITE_BRICKS);
                        entries.add(LIGHTGRAY_BRICKS);
                        entries.add(GRAY_BRICKS);
                        entries.add(BLACK_BRICKS);
                        entries.add(Blocks.BRICKS);
                        entries.add(RED_BRICKS);
                        entries.add(ORANGE_BRICKS);
                        entries.add(YELLOW_BRICKS);
                        entries.add(LIME_BRICKS);
                        entries.add(GREEN_BRICKS);
                        entries.add(CYAN_BRICKS);
                        entries.add(LIGHTBLUE_BRICKS);
                        entries.add(BLUE_BRICKS);
                        entries.add(PURPLE_BRICKS);
                        entries.add(MAGENTA_BRICKS);
                        entries.add(PINK_BRICKS);
                        entries.add(RED_DYER);
                        entries.add(ORANGE_DYER);
                        entries.add(YELLOW_DYER);
                        entries.add(RED_DYE_BLOCK);
                        entries.add(EDIBLE_BRICK);
                        entries.add(FUEL);
                    })
                    .build());

    public static void registerItemGroups() {
        ColorfulBricks.LOGGER.info("ColorfulBricks: Registering ItemGroups");

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COLORED_BLOCKS).register(entries -> {
            entries.addBefore(LIGHTGRAY_BRICK, WHITE_BRICK);
            entries.addBefore(GRAY_BRICK, LIGHTGRAY_BRICK);
            entries.addBefore(BLACK_BRICK, GRAY_BRICK);
            entries.addBefore(Items.BRICK, BLACK_BRICK);
            entries.addBefore(RED_BRICK, Items.BRICK);
            entries.addBefore(ORANGE_BRICK, RED_BRICK);
            entries.addBefore(YELLOW_BRICK, ORANGE_BRICK);
            entries.addBefore(LIME_BRICK, YELLOW_BRICK);
            entries.addBefore(GREEN_BRICK, LIME_BRICK);
            entries.addBefore(CYAN_BRICK, GREEN_BRICK);
            entries.addBefore(LIGHTBLUE_BRICK, CYAN_BRICK);
            entries.addBefore(BLUE_BRICK, LIGHTBLUE_BRICK);
            entries.addBefore(PURPLE_BRICK, BLUE_BRICK);
            entries.addBefore(MAGENTA_BRICK, PURPLE_BRICK);
            entries.addBefore(PINK_BRICK, MAGENTA_BRICK);
            entries.add(PINK_BRICK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COLORED_BLOCKS).register(entries -> {
            entries.addBefore(ORANGE_BRICKS, WHITE_BRICKS);
            entries.addBefore(YELLOW_BRICKS, LIGHTGRAY_BRICKS);
            entries.addBefore(BLACK_BRICKS, GRAY_BRICKS);
            entries.addBefore(Items.BRICKS, BLACK_BRICKS);
            entries.addBefore(RED_BRICKS, Items.BRICKS);
            entries.addBefore(ORANGE_BRICKS, RED_BRICKS);
            entries.addBefore(YELLOW_BRICKS, ORANGE_BRICKS);
            entries.addBefore(LIME_BRICKS, YELLOW_BRICKS);
            entries.addBefore(GREEN_BRICKS, LIME_BRICKS);
            entries.addBefore(CYAN_BRICKS, GREEN_BRICKS);
            entries.addBefore(LIGHTBLUE_BRICKS, CYAN_BRICKS);
            entries.addBefore(BLUE_BRICKS, LIGHTBLUE_BRICKS);
            entries.addBefore(PURPLE_BRICKS, BLUE_BRICKS);
            entries.addBefore(MAGENTA_BRICKS, PURPLE_BRICKS);
            entries.addBefore(PINK_BRICKS, MAGENTA_BRICKS);
            entries.add(PINK_BRICKS);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.NETHERITE_HOE, RED_DYER);
            entries.addAfter(RED_DYER, ORANGE_DYER);
            entries.addAfter(ORANGE_DYER, YELLOW_DYER);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries-> {
            entries.addAfter(Items.PUMPKIN_PIE, EDIBLE_BRICK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.addAfter(Items.CHARCOAL, FUEL);
        });
    }
}