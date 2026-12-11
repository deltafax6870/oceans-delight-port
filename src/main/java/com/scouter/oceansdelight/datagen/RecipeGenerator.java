package com.scouter.oceansdelight.datagen;

import com.scouter.oceansdelight.OceansDelight;
import com.scouter.oceansdelight.items.ODItems;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.Tags;

import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import com.scouter.oceansdelight.items.ODTags;
import vectorwing.farmersdelight.common.tag.ModTags;



import java.util.concurrent.CompletableFuture;

import static com.scouter.oceansdelight.OceansDelight.prefix;
import static net.minecraft.advancements.criterion.InventoryChangeTrigger.TriggerInstance.hasItems;

public class RecipeGenerator extends RecipeProvider {
    public RecipeGenerator(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static final int FAST_COOKING = 100;        // 5 seconds
    public static final int NORMAL_COOKING = 200;    // 10 seconds
    public static final int SLOW_COOKING = 400;        // 20 seconds

    @Override
    protected void buildRecipes() {
        RecipeOutput pRecipeOutput = this.output;
        shapeless(RecipeCategory.FOOD, ODItems.TENTACLE_ON_A_STICK.get(), 1)
                .requires(Items.STICK)
                .requires(ODItems.TENTACLES.get())
                .unlockedBy("has_tentacles", has(ODItems.TENTACLES.get()))
                .save(pRecipeOutput);

        shapeless(RecipeCategory.FOOD,ODItems.CABBAGE_WRAPPED_ELDER_GUARDIAN.get(), 1)
                .requires(ODTags.FOODS_CABBAGE)
                .requires(ODTags.CROPS_ONION)
                .requires(ODTags.CROPS_TOMATO)
                .requires(ODItems.COOKED_ELDER_GUARDIAN_SLICE.get())
                .unlockedBy("has_cooked_elder_guardian_slice", has(ODItems.COOKED_ELDER_GUARDIAN_SLICE.get()))
                .save(pRecipeOutput);

        shapeless(RecipeCategory.FOOD,ODItems.STUFFED_COD.get(), 1)
                .requires(Items.KELP)
                .requires(ODTags.CROPS_ONION)
                .requires(ODTags.CROPS_TOMATO)
                .requires(Items.BROWN_MUSHROOM)
                .requires(ModItems.ROPE.get())
                .requires(Items.COD)
                .unlockedBy("has_kelp", has(Items.KELP))
                .unlockedBy("has_cod", has(Items.COD))
                .unlockedBy("has_onion", has(ODTags.CROPS_ONION))
                .unlockedBy("has_brown_mushroom", has(Items.BROWN_MUSHROOM))
                .unlockedBy("has_rope", has(ModItems.ROPE.get()))
                .save(pRecipeOutput);

        shapeless(RecipeCategory.FOOD,ODItems.SEAGRASS_SALAD.get(), 1)
                .requires(Items.SEAGRASS)
                .requires(Items.BOWL)
                .unlockedBy("has_seagrass", has(Items.SEAGRASS))
                .unlockedBy("has_bowl", has(Items.BOWL))
                .save(pRecipeOutput);

        shapeless(RecipeCategory.FOOD,ODItems.STUFFED_SQUID.get(), 1)
                .requires(ODItems.TENTACLES)
                .requires(ModItems.RICE.get())
                .requires(Items.KELP)
                .unlockedBy("has_tentacle", has(ODItems.TENTACLES.get()))
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .unlockedBy("has_kelp", has(Items.KELP))
                .save(pRecipeOutput);


        farmersDelightRecipes(pRecipeOutput);
        smeltingRecipes(pRecipeOutput);
    }

    private void farmersDelightRecipes(RecipeOutput consumer) {
        shapeless(RecipeCategory.FOOD,ODItems.ELDER_GUARDIAN_ROLL.get())
                        .requires(ODItems.ELDER_GUARDIAN_SLICE.get(), 2)
                        .requires(ModItems.COOKED_RICE.get())
                        .unlockedBy("has_elder_guardian_slice", hasItems(ODItems.ELDER_GUARDIAN_SLICE.get()))
                .save(consumer, recipeKey(prefix("food/elder_guardian_roll")));
        shapeless(RecipeCategory.FOOD,ODItems.FUGU_ROLL.get())
                        .requires(ODItems.FUGU_SLICE.get(), 2)
                        .requires(ModItems.COOKED_RICE.get())
                        .unlockedBy("has_fugu_slice", hasItems(ODItems.FUGU_SLICE.get()))
                .save(consumer, recipeKey(prefix("food/fugu_roll")));
    }

    private void smeltingRecipes(RecipeOutput consumer) {
        foodSmeltingRecipes("cooked_guardian_tail", ODItems.GUARDIAN_TAIL.get(), ODItems.COOKED_GUARDIAN_TAIL.get(), 0.45F, consumer);
        foodSmeltingRecipes("cooked_elder_guardian_slice", ODItems.ELDER_GUARDIAN_SLICE.get(), ODItems.COOKED_ELDER_GUARDIAN_SLICE.get(), 0.65F, consumer);
        foodSmeltingRecipes("baked_tentacle_on_a_stick", ODItems.TENTACLE_ON_A_STICK.get(), ODItems.BAKED_TENTACLE_ON_A_STICK.get(), 0.35F, consumer);
        foodSmeltingRecipes("cooked_stuffed_cod", ODItems.STUFFED_COD.get(), ODItems.COOKED_STUFFED_COD.get(), 0.35F, consumer);
        foodSmeltingRecipes("cooked_stuffed_squid", ODItems.STUFFED_SQUID.get(), ODItems.COOKED_STUFFED_SQUID.get(), 0.35F, consumer);

    }

    private void foodSmeltingRecipes(String name, ItemLike ingredient, ItemLike result, float experience, RecipeOutput output) {
        String namePrefix = Identifier.fromNamespaceAndPath(OceansDelight.MODID, name).toString();
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ingredient), RecipeCategory.FOOD, net.minecraft.world.item.crafting.CookingBookCategory.FOOD, result, experience, 200)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(output);
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, experience, 600)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(output, recipeKey(Identifier.parse(namePrefix + "_from_campfire_cooking")));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, experience, 100)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(output, recipeKey(Identifier.parse(namePrefix + "_from_smoking")));
    }


    static net.minecraft.resources.ResourceKey<net.minecraft.world.item.crafting.Recipe<?>> recipeKey(Identifier id) {
        return net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.RECIPE, id);
    }
    public static final class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) { super(output, registries); }
        @Override protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) { return new RecipeGenerator(registries, output); }
        @Override public String getName() { return "Ocean's Delight recipes"; }
    }

}
