package com.scouter.oceansdelight.datagen;
import com.google.gson.JsonElement;
import com.scouter.oceansdelight.items.*;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import java.nio.file.Path;
import java.util.*;
import static com.scouter.oceansdelight.OceansDelight.prefix;
public final class FarmerRecipeGenerator extends JsonProvider {
    private static final int NORMAL_COOKING = 200;
    public FarmerRecipeGenerator(PackOutput output) { super(output); }
    @Override protected Map<Path, JsonElement> generate() {
        Map<Path, JsonElement> recipes = new LinkedHashMap<>();
        cookMeals(recipes); cuttingAnimalItems(recipes); return recipes;
    }
    @Override public String getName() { return "Ocean's Delight Farmer's Delight recipes"; }
    private void cookMeals(java.util.Map<java.nio.file.Path, com.google.gson.JsonElement> consumer) {
        new CookingPotRecipeBuilder(this.output, ODItems.SQUID_RINGS.get(), 1, NORMAL_COOKING, 0.35F, Items.BOWL)
                        .addIngredient(ODItems.CUT_TENTACLES.get())
                        .addIngredient(ODTags.FOODS_DOUGH)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(
                        consumer,prefix("cooking/squid_rings")
                );

        new CookingPotRecipeBuilder(this.output, ODItems.HONEY_FRIED_KELP.get(), 1, NORMAL_COOKING, 0.35F)
                .addIngredient(Items.HONEY_BOTTLE)
                .addIngredient(Items.DRIED_KELP)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(
                        consumer,prefix("cooking/honey_fried_kelp")
                );

        new CookingPotRecipeBuilder(this.output, ODItems.BRAISED_SEA_PICKLE.get(), 1, NORMAL_COOKING, 0.35F, Items.BOWL)
                        .addIngredient(Items.SEA_PICKLE)
                        .addIngredient(Items.BROWN_MUSHROOM)
                        .addIngredient(Items.BROWN_MUSHROOM)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(
                        consumer, prefix("cooking/braised_sea_pickle")
                );

        new CookingPotRecipeBuilder(this.output, ODItems.GUARDIAN_SOUP.get(), 1, NORMAL_COOKING, 0.35F, Items.BOWL)
                        .addIngredient(ODItems.GUARDIAN.get())
                        .addIngredient(ODTags.CROPS_ONION)
                        .addIngredient(Tags.Items.EGGS)
                        .addIngredient(Tags.Items.EGGS)
                        .addIngredient(ODTags.CROPS_TOMATO)
                        .addIngredient(ODTags.CROPS_TOMATO)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(
                        consumer,prefix("cooking/guardian_soup")
                );

        new CookingPotRecipeBuilder(this.output, ODItems.KELP_ENCRUSTED_COD.get(), 1, NORMAL_COOKING, 0.35F)
                .addIngredient(ModItems.COD_SLICE.get())
                .addIngredient(Tags.Items.EGGS)
                .addIngredient(Items.KELP)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(
                        consumer,prefix("cooking/kelp_encrusted_cod")
                );



    }

    private void cuttingAnimalItems(java.util.Map<java.nio.file.Path, com.google.gson.JsonElement> consumer) {
        new CuttingBoardRecipeBuilder(this.output, Items.PUFFERFISH, ODTags.TOOLS_KNIFE, ODItems.FUGU_SLICE.get(), 6)
                        .addResult(Items.BONE_MEAL).build(
                                consumer , prefix("cutting/pufferfish"
                ));
        new CuttingBoardRecipeBuilder(this.output, ODItems.TENTACLES.get(), ODTags.TOOLS_KNIFE, ODItems.CUT_TENTACLES.get(), 3)
                .build(consumer, prefix("cutting/tentacles"));
        new CuttingBoardRecipeBuilder(this.output, ODItems.GUARDIAN.get(), ODTags.TOOLS_KNIFE, ODItems.GUARDIAN_TAIL.get(), 1)
                        .addResult(Items.BONE_MEAL).build(consumer, prefix("cutting/guardian"));
        new CuttingBoardRecipeBuilder(this.output, ODItems.ELDER_GUARDIAN_SLAB.get(), ODTags.TOOLS_KNIFE, ODItems.ELDER_GUARDIAN_SLICE.get(), 9)
                        .addResult(Items.BONE_MEAL).build(consumer, prefix("cutting/elder_guardian_slab"));
    }


}
