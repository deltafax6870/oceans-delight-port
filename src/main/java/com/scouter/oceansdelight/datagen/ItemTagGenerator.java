package com.scouter.oceansdelight.datagen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import java.util.concurrent.CompletableFuture;
public final class ItemTagGenerator extends ItemTagsProvider {
    public ItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) { super(output, registries, "oceansdelight"); }
    @Override protected void addTags(HolderLookup.Provider registries) {}
}
