package com.scouter.oceansdelight.datagen;
import com.google.gson.*;
import com.scouter.oceansdelight.items.ODItems;
import net.minecraft.data.PackOutput;
import java.nio.file.Path;
import java.util.*;
public final class ItemModelGenerator extends JsonProvider {
    public ItemModelGenerator(PackOutput output) { super(output); }
    @Override protected Map<Path, JsonElement> generate() {
        Map<Path, JsonElement> models = new LinkedHashMap<>();
        Path assets = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve("oceansdelight");
        for (var item : ODItems.ITEMS.getEntries()) {
            String name = item.getId().getPath();
            JsonObject model = new JsonObject(); model.addProperty("parent", "minecraft:item/generated");
            JsonObject textures = new JsonObject(); textures.addProperty("layer0", "oceansdelight:item/" + name); model.add("textures", textures);
            models.put(assets.resolve("models/item/" + name + ".json"), model);
            JsonObject definition = new JsonObject(); JsonObject reference = new JsonObject();
            reference.addProperty("type", "minecraft:model"); reference.addProperty("model", "oceansdelight:item/" + name); definition.add("model", reference);
            models.put(assets.resolve("items/" + name + ".json"), definition);
        }
        return models;
    }
    @Override public String getName() { return "Ocean's Delight item models"; }
}
