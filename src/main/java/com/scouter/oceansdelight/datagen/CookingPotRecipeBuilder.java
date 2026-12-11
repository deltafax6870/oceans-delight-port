package com.scouter.oceansdelight.datagen;
import com.google.gson.*;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import java.nio.file.Path;
import java.util.Map;
final class CookingPotRecipeBuilder {
    private final PackOutput output;
    private final JsonObject recipe = new JsonObject();
    private final JsonArray ingredients = new JsonArray();
    CookingPotRecipeBuilder(PackOutput output, ItemLike result, int count, int time, float experience) { this(output, result, count, time, experience, Items.AIR); }
    CookingPotRecipeBuilder(PackOutput output, ItemLike result, int count, int time, float experience, ItemLike container) {
        this.output = output; recipe.addProperty("type", "farmersdelight:cooking"); recipe.addProperty("cookingtime", time); recipe.addProperty("experience", experience);
        recipe.add("result", RecipeJson.stack(result, count)); if (container != Items.AIR) recipe.add("container", RecipeJson.stack(container, 1)); recipe.add("ingredients", ingredients);
    }
    CookingPotRecipeBuilder addIngredient(ItemLike item) { ingredients.add(RecipeJson.ingredient(item)); return this; }
    CookingPotRecipeBuilder addIngredient(TagKey<Item> tag) { ingredients.add("#" + tag.location()); return this; }
    CookingPotRecipeBuilder setRecipeBookTab(CookingPotRecipeBookTab tab) { recipe.addProperty("recipe_book_tab", tab.toString().toLowerCase(java.util.Locale.ROOT)); return this; }
    void save(Map<Path, JsonElement> recipes, Identifier id) { recipes.put(RecipeJson.path(output, id.withPrefix("cooking/")), recipe); }
}
