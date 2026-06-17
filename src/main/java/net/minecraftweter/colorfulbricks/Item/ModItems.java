package net.minecraftweter.colorfulbricks.Item;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraftweter.colorfulbricks.ColorfulBricks;
import net.minecraftweter.colorfulbricks.Colors;
import net.minecraftweter.colorfulbricks.Item.Custom.Dyer.Dyer;

public class ModItems {
    public static final Item RED_BRICK = registerItem("red_brick", new Item(new Item.Settings()));
    public static final Item ORANGE_BRICK = registerItem("orange_brick", new Item(new Item.Settings()));
    public static final Item YELLOW_BRICK = registerItem("yellow_brick", new Item(new Item.Settings()));
    public static final Item LIME_BRICK = registerItem("lime_brick", new Item(new Item.Settings()));
    public static final Item GREEN_BRICK = registerItem("green_brick", new Item(new Item.Settings()));
    public static final Item CYAN_BRICK = registerItem("cyan_brick", new Item(new Item.Settings()));
    public static final Item LIGHTBLUE_BRICK = registerItem("lightblue_brick", new Item(new Item.Settings()));
    public static final Item BLUE_BRICK = registerItem("blue_brick", new Item(new Item.Settings()));
    public static final Item PURPLE_BRICK = registerItem("purple_brick", new Item(new Item.Settings()));
    public static final Item MAGENTA_BRICK = registerItem("magenta_brick", new Item(new Item.Settings()));
    public static final Item PINK_BRICK = registerItem("pink_brick", new Item(new Item.Settings()));
    public static final Item BLACK_BRICK = registerItem("black_brick", new Item(new Item.Settings()));
    public static final Item LIGHTGRAY_BRICK = registerItem("lightgray_brick", new Item(new Item.Settings()));
    public static final Item GRAY_BRICK = registerItem("gray_brick", new Item(new Item.Settings()));
    public static final Item WHITE_BRICK = registerItem("white_brick", new Item(new Item.Settings()));

    public static final Item RED_DYER =  registerItem("red_dyer", new Dyer(new Item.Settings().maxDamage(24), Colors.RED));

    public static final Item EDIBLE_BRICK = registerItem("edible_brick", new Item(new Item.Settings().food(ModFoodComponents.EDIBLE_BRICK)));

    public static final Item FUEL = registerItem("fuel", new Item(new Item.Settings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ColorfulBricks.MOD_ID, name), item);
    }


    public static void registerModItems() {
        ColorfulBricks.LOGGER.info("Registering Mod Items for " + ColorfulBricks.MOD_ID);
        FuelRegistry.INSTANCE.add(ModItems.FUEL, 300);
    }
}
