package com.scouter.oceansdelight.datagen;
import com.google.gson.*;
import com.scouter.oceansdelight.blocks.ODBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.core.Direction;
import vectorwing.farmersdelight.common.block.FeastBlock;
import java.nio.file.Path;
import java.util.*;
public final class BlockstateGenerator extends JsonProvider {
    public BlockstateGenerator(PackOutput output) { super(output); }
    @Override protected Map<Path, JsonElement> generate() {
        FeastBlock block = (FeastBlock) ODBlocks.GUARDIAN_SOUP.get();
        JsonObject variants = new JsonObject();
        for (Direction facing : Direction.Plane.HORIZONTAL) for (int servings : block.getServingsProperty().getPossibleValues()) {
            String suffix = servings == 0 && block.hasLeftovers ? "_leftover" : "_stage" + (block.getMaxServings() - servings);
            JsonObject model = new JsonObject();
            model.addProperty("model", "oceansdelight:block/guardian_soup" + suffix);
            model.addProperty("y", ((int)facing.toYRot() + 180) % 360);
            variants.add("facing=" + facing.getSerializedName() + ",servings=" + servings, model);
        }
        JsonObject root = new JsonObject(); root.add("variants", variants);
        return Map.of(output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve("oceansdelight/blockstates/guardian_soup.json"), root);
    }
    @Override public String getName() { return "Ocean's Delight block states"; }
}
