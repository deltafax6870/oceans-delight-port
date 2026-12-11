package com.scouter.oceansdelight.datagen;
import com.google.gson.*;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import java.nio.file.Path;
import java.util.Map;
final class CuttingBoardRecipeBuilder {
    private final PackOutput output;
    private final JsonObject recipe = new JsonObject();
    private final JsonArray results = new JsonArray();
    CuttingBoardRecipeBuilder(PackOutput output, ItemLike ingredient, TagKey<Item> tool, ItemLike result, int count) {
        this.output = output; recipe.addProperty("type", "farmersdelight:cutting"); JsonArray inputs = new JsonArray(); inputs.add(RecipeJson.ingredient(ingredient)); recipe.add("ingredients", inputs);
        recipe.addProperty("tool", "#" + tool.location()); recipe.add("result", results); addResult(result, count);
    }
    private void addResult(ItemLike item, int count) { JsonObject result = new JsonObject(); result.add("item", RecipeJson.stack(item, count)); results.add(result); }
    CuttingBoardRecipeBuilder addResult(ItemLike item) { addResult(item, 1); return this; }
    void build(Map<Path, JsonElement> recipes, Identifier id) { recipes.put(RecipeJson.path(output, id.withPrefix("cutting/")), recipe); }
}
