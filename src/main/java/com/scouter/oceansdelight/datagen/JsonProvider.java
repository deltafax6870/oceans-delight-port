package com.scouter.oceansdelight.datagen;
import com.google.gson.JsonElement;
import net.minecraft.data.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.CompletableFuture;
abstract class JsonProvider implements DataProvider {
    protected final PackOutput output;
    JsonProvider(PackOutput output) { this.output = output; }
    protected abstract Map<Path, JsonElement> generate();
    @Override public CompletableFuture<?> run(CachedOutput cache) {
        return CompletableFuture.allOf(generate().entrySet().stream().map(e -> DataProvider.saveStable(cache, e.getValue(), e.getKey())).toArray(CompletableFuture[]::new));
    }
}
