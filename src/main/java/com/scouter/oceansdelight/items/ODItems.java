package com.scouter.oceansdelight.items;


import com.scouter.oceansdelight.OceansDelight;
import com.scouter.oceansdelight.blocks.ODBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ODItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OceansDelight.MODID);

    //From Blocks

    public static final DeferredItem<Item> TENTACLES = ITEMS.registerItem("tentacles", properties -> new Item(properties
            .food(ODFoods.TENTACLES.food(), ODFoods.TENTACLES.consumable())));

    public static final DeferredItem<Item> CUT_TENTACLES = ITEMS.registerItem("cut_tentacles", properties -> new Item(properties
            .food(ODFoods.CUT_TENTACLES.food(), ODFoods.CUT_TENTACLES.consumable())));

    public static final DeferredItem<Item> SQUID_RINGS = ITEMS.registerItem("squid_rings", properties -> new Item(properties
            .food(ODFoods.SQUID_RINGS.food(), ODFoods.SQUID_RINGS.consumable()).craftRemainder(Items.BOWL).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> TENTACLE_ON_A_STICK = ITEMS.registerItem("tentacle_on_a_stick", properties -> new Item(properties
            .food(ODFoods.TENTACLE_ON_A_STICK.food(), ODFoods.TENTACLE_ON_A_STICK.consumable())));

    public static final DeferredItem<Item> BAKED_TENTACLE_ON_A_STICK = ITEMS.registerItem("baked_tentacle_on_a_stick", properties -> new Item(properties
            .food(ODFoods.BAKED_TENTACLE_ON_A_STICK.food(), ODFoods.BAKED_TENTACLE_ON_A_STICK.consumable())));

    public static final DeferredItem<Item> STUFFED_SQUID = ITEMS.registerItem("stuffed_squid", properties -> new Item(properties
            .food(ODFoods.STUFFED_SQUID.food(), ODFoods.STUFFED_SQUID.consumable())));

    public static final DeferredItem<Item> COOKED_STUFFED_SQUID = ITEMS.registerItem("cooked_stuffed_squid", properties -> new Item(properties
            .food(ODFoods.COOKED_STUFFED_SQUID.food(), ODFoods.COOKED_STUFFED_SQUID.consumable())));



    public static final DeferredItem<Item> GUARDIAN = ITEMS.registerItem("guardian", properties -> new Item(properties));
    public static final DeferredItem<Item> GUARDIAN_SOUP = fromBlock(ODBlocks.GUARDIAN_SOUP);
    public static final DeferredItem<Item> GUARDIAN_TAIL = ITEMS.registerItem("guardian_tail", properties -> new Item(properties
            .food(ODFoods.GUARDIAN_TAIL.food(), ODFoods.GUARDIAN_TAIL.consumable())));

    public static final DeferredItem<Item> COOKED_GUARDIAN_TAIL = ITEMS.registerItem("cooked_guardian_tail", properties -> new Item(properties
            .food(ODFoods.COOKED_GUARDIAN_TAIL.food(), ODFoods.COOKED_GUARDIAN_TAIL.consumable())));


    public static final DeferredItem<Item> BOWL_OF_GUARDIAN_SOUP = ITEMS.registerItem("bowl_of_guardian_soup", properties -> new Item(properties.craftRemainder(Items.BOWL).usingConvertsTo(Items.BOWL)
            .food(ODFoods.BOWL_OF_GUARDIAN_SOUP.food(), ODFoods.BOWL_OF_GUARDIAN_SOUP.consumable()).craftRemainder(Items.BOWL).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> ELDER_GUARDIAN_SLAB = ITEMS.registerItem("elder_guardian_slab", properties -> new Item(properties
            .food(ODFoods.ELDER_GUARDIAN_SLAB.food(), ODFoods.ELDER_GUARDIAN_SLAB.consumable())));

    public static final DeferredItem<Item> ELDER_GUARDIAN_SLICE = ITEMS.registerItem("elder_guardian_slice", properties -> new Item(properties
            .food(ODFoods.ELDER_GUARDIAN_SLICE.food(), ODFoods.ELDER_GUARDIAN_SLICE.consumable())));

    public static final DeferredItem<Item> COOKED_ELDER_GUARDIAN_SLICE = ITEMS.registerItem("cooked_elder_guardian_slice", properties -> new Item(properties
            .food(ODFoods.COOKED_ELDER_GUARDIAN_SLICE.food(), ODFoods.COOKED_ELDER_GUARDIAN_SLICE.consumable())));

    public static final DeferredItem<Item> ELDER_GUARDIAN_ROLL = ITEMS.registerItem("elder_guardian_roll", properties -> new Item(properties
            .food(ODFoods.ELDER_GUARDIAN_ROLL.food(), ODFoods.ELDER_GUARDIAN_ROLL.consumable())));

    public static final DeferredItem<Item> CABBAGE_WRAPPED_ELDER_GUARDIAN = ITEMS.registerItem("cabbage_wrapped_elder_guardian", properties -> new Item(properties
            .food(ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN.food(), ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN.consumable())));

    public static final DeferredItem<Item> FUGU_SLICE = ITEMS.registerItem("fugu_slice", properties -> new Item(properties
            .food(ODFoods.FUGU_SLICE.food(), ODFoods.FUGU_SLICE.consumable())));

    public static final DeferredItem<Item> FUGU_ROLL = ITEMS.registerItem("fugu_roll", properties -> new Item(properties
            .food(ODFoods.FUGU_ROLL.food(), ODFoods.FUGU_ROLL.consumable())));

    public static final DeferredItem<Item> BRAISED_SEA_PICKLE = ITEMS.registerItem("braised_sea_pickle", properties -> new Item(properties
            .food(ODFoods.BRAISED_SEA_PICKLE.food(), ODFoods.BRAISED_SEA_PICKLE.consumable()).craftRemainder(Items.BOWL).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> STUFFED_COD = ITEMS.registerItem("stuffed_cod", properties -> new Item(properties
            .food(ODFoods.STUFFED_COD.food(), ODFoods.STUFFED_COD.consumable())));

    public static final DeferredItem<Item> KELP_ENCRUSTED_COD = ITEMS.registerItem("kelp_encrusted_cod", properties -> new Item(properties
            .food(ODFoods.KELP_CRUSTED_COD.food(), ODFoods.KELP_CRUSTED_COD.consumable())));

    public static final DeferredItem<Item> COOKED_STUFFED_COD = ITEMS.registerItem("cooked_stuffed_cod", properties -> new Item(properties
            .food(ODFoods.COOKED_STUFFED_COD.food(), ODFoods.COOKED_STUFFED_COD.consumable())));

    public static final DeferredItem<Item> HONEY_FRIED_KELP = ITEMS.registerItem("honey_fried_kelp", properties -> new Item(properties
            .food(ODFoods.HONEY_FRIED_KELP.food(), ODFoods.HONEY_FRIED_KELP.consumable())));

    public static final DeferredItem<Item> SEAGRASS_SALAD = ITEMS.registerItem("seagrass_salad", properties -> new Item(properties
            .food(ODFoods.SEAGRASS_SALAD.food(), ODFoods.SEAGRASS_SALAD.consumable()).craftRemainder(Items.BOWL).usingConvertsTo(Items.BOWL)));

    public static <B extends Block> DeferredItem<Item> fromBlock(DeferredBlock<B> block) {
        return ITEMS.<Item>registerItem(block.getId().getPath(), properties -> new BlockItem(block.get(), properties));
    }
}
