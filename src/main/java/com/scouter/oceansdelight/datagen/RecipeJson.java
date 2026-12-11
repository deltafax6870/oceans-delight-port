package com.scouter.oceansdelight.datagen;
import com.google.gson.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import java.nio.file.Path;
final class RecipeJson {
    static JsonObject stack(ItemLike item, int count) { JsonObject value = new JsonObject(); value.addProperty("id", BuiltInRegistries.ITEM.getKey(item.asItem()).toString()); value.addProperty("count", count); return value; }
    static JsonElement ingredient(ItemLike item) { return new JsonPrimitive(BuiltInRegistries.ITEM.getKey(item.asItem()).toString()); }
    static Path path(PackOutput output, Identifier id) { return output.getOutputFolder(PackOutput.Target.DATA_PACK).resolve(id.getNamespace()+"/recipe/"+id.getPath()+".json"); }
}
