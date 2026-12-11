package com.scouter.oceansdelight.items;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
public final class ODTags {
    private static TagKey<Item> common(String path) { return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path)); }
    public static final TagKey<Item> CROPS_ONION = common("crops/onion");
    public static final TagKey<Item> CROPS_TOMATO = common("crops/tomato");
    public static final TagKey<Item> FOODS_CABBAGE = common("foods/cabbage");
    public static final TagKey<Item> FOODS_DOUGH = common("foods/dough");
    public static final TagKey<Item> TOOLS_KNIFE = common("tools/knife");
}
