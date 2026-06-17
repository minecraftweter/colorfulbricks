package net.minecraftweter.colorfulbricks.Item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;


public class ModFoodComponents {
    public static final FoodComponent EDIBLE_BRICK = new FoodComponent
    .Builder()
            .nutrition(1)
            .alwaysEdible()
            .saturationModifier(0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 20, 3), 0.33f)
            .build();
}
