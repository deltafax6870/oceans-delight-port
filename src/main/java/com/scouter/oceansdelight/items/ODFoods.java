package com.scouter.oceansdelight.items;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class ODFoods {

    public static final int BRIEF_DURATION = 600;    // 30 seconds
    public static final int SHORT_DURATION = 1200;    // 1 minute
    public static final int MEDIUM_DURATION = 3600;    // 3 minutes
    public static final int LONG_DURATION = 6000;    // 5 minutes
    public static final Meal TENTACLES = new Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final Meal CUT_TENTACLES = new Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .build();

    public static final Meal SQUID_RINGS = new Builder()
            .nutrition(5)
            .saturationModifier(0.5F)
            .build();

    public static final Meal TENTACLE_ON_A_STICK = new Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .build();

    public static final Meal BAKED_TENTACLE_ON_A_STICK = new Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .build();

    public static final Meal STUFFED_SQUID = new Builder()
            .nutrition(5)
            .saturationModifier(0.2F)
            .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final Meal COOKED_STUFFED_SQUID = new Builder()
            .nutrition(8)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, SHORT_DURATION, 0), 1.0F)
            .build();

    public static final Meal GUARDIAN_TAIL = new Builder()
            .nutrition(2)
            .saturationModifier(0.2F)
            .build();

    public static final Meal COOKED_GUARDIAN_TAIL = new Builder()
            .nutrition(6)
            .saturationModifier(0.4F)
            .build();

    public static final Meal BOWL_OF_GUARDIAN_SOUP = new Builder()
            .nutrition(15)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F)
            .build();
    public static final Meal ELDER_GUARDIAN_SLAB = new Builder()
            .nutrition(9)
            .saturationModifier(0.4F)
            .build();

    public static final Meal ELDER_GUARDIAN_SLICE = new Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .effect(() -> new MobEffectInstance(MobEffects.MINING_FATIGUE, 3000, 0), 0.5F)
            .build();

    public static final Meal COOKED_ELDER_GUARDIAN_SLICE = new Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .fast()
            .build();
    public static final Meal ELDER_GUARDIAN_ROLL = new Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();

    public static final Meal CABBAGE_WRAPPED_ELDER_GUARDIAN = new Builder()
            .nutrition(15)
            .saturationModifier(1F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final Meal BRAISED_SEA_PICKLE = new Builder()
            .nutrition(8)
            .saturationModifier(0.5F)
            .build();

    public static final Meal FUGU_SLICE = new Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .fast()
            .build();
    public static final Meal STUFFED_COD = new Builder()
            .nutrition(3)
            .saturationModifier(0.2F)
            .build();

    public static final Meal KELP_CRUSTED_COD = new Builder()
            .nutrition(5)
            .saturationModifier(0.6F)
            //.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final Meal COOKED_STUFFED_COD = new Builder()
            .nutrition(6)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final Meal HONEY_FRIED_KELP = new Builder()
            .nutrition(4)
            .saturationModifier(0.1F)
            .alwaysEdible()
            .fast()
            .build();

    public static final Meal SEAGRASS_SALAD = new Builder()
            .nutrition(2)
            .saturationModifier(0.4F)
            .build();
    public static final Meal FUGU_ROLL = new Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();
    public record Meal(FoodProperties food, net.minecraft.world.item.component.Consumable consumable) {}
    private static final class Builder {
        private final FoodProperties.Builder food = new FoodProperties.Builder();
        private final net.minecraft.world.item.component.Consumable.Builder consumable = net.minecraft.world.item.component.Consumable.builder();
        Builder nutrition(int value) { food.nutrition(value); return this; }
        Builder saturationModifier(float value) { food.saturationModifier(value); return this; }
        Builder alwaysEdible() { food.alwaysEdible(); return this; }
        Builder fast() { consumable.consumeSeconds(0.8F); return this; }
        Builder effect(java.util.function.Supplier<MobEffectInstance> effect, float chance) {
            consumable.onConsume(new net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect(effect.get(), chance));
            return this;
        }
        Meal build() { return new Meal(food.build(), consumable.build()); }
    }

}


