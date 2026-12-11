package com.scouter.oceansdelight.datagen;
import com.scouter.oceansdelight.OceansDelight;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
@EventBusSubscriber(modid = OceansDelight.MODID)
public final class DataGenerators {
    @SubscribeEvent public static void gatherData(GatherDataEvent.Client event) {
        var generator = event.getGenerator(); var output = generator.getPackOutput(); var lookup = event.getLookupProvider();
        event.addProvider(new BlockTagsGenerator(output, lookup));
        event.addProvider(new ItemTagGenerator(output, lookup));
        event.addProvider(new BlockstateGenerator(output));
        event.addProvider(new ItemModelGenerator(output));
        event.addProvider(new LanguageGenerator(generator));
        event.addProvider(new RecipeGenerator.Runner(output, lookup));
        event.addProvider(new FarmerRecipeGenerator(output));
    }
}
