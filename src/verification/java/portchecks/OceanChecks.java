package portchecks;

import com.scouter.oceansdelight.items.*;
import com.scouter.oceansdelight.blocks.*;
import com.scouter.oceansdelight.OceansDelight;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.*;
import net.minecraft.world.phys.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.crafting.*;
import vectorwing.farmersdelight.common.registry.*;
import java.nio.file.*;

@Mod("oceansdelight_checks")
public final class OceanChecks {
    private static int checks;
    public OceanChecks(IEventBus bus) { NeoForge.EVENT_BUS.addListener(OceanChecks::started); }
    private static void check(boolean success, String message) {
        checks++; if (!success) throw new AssertionError(message);
    }
    private static void started(ServerStartedEvent event) {
        if (!Boolean.getBoolean("oceansdelight.verifyServer")) return;
        MinecraftServer server = event.getServer();
        try {
            var level = server.overworld();
            check(ODItems.ITEMS.getEntries().size() == 25, "All 25 items must register");
            check(ODBlocks.BLOCKS.getEntries().size() == 1, "Serving block must register");
            for (var entry : ODItems.ITEMS.getEntries()) {
                ItemStack stack = new ItemStack(entry.get());
                check(stack.getMaxStackSize() == 64, "Stack limit changed: " + entry.getId());
                if (stack.has(DataComponents.FOOD)) {
                    check(stack.has(DataComponents.CONSUMABLE), "Food lost consumability: " + entry.getId());
                    check(stack.get(DataComponents.CONSUMABLE).consumeSeconds() > 0, "Invalid consume duration");
                }
            }
            var recipes = server.getRecipeManager().getRecipes().stream().filter(r -> r.id().identifier().getNamespace().equals("oceansdelight")).toList();
            check(recipes.size() == 31, "Expected 31 recipes, got " + recipes.size());
            int cooking = 0, cutting = 0;
            for (var holder : recipes) {
                if (holder.value() instanceof CookingPotRecipe recipe) {
                    cooking++;
                    check(!recipe.getResultItem().isEmpty(), "Empty cooking result");
                    check(recipe.getCookTime() == 200, "Cooking duration changed");
                    for (var ingredient : recipe.getIngredients()) check(!ingredient.isEmpty(), "Empty cooking ingredient: " + holder.id());
                }
                if (holder.value() instanceof CuttingBoardRecipe recipe) {
                    cutting++;
                    check(!recipe.getResults().isEmpty(), "Empty cutting result");
                    check(!recipe.getTool().isEmpty(), "Knife tag is empty");
                }
            }
            check(cooking == 5 && cutting == 4, "Farmer's Delight recipe integration incomplete");
            var player = FakePlayerFactory.getMinecraft(level);
            player.getFoodData().setFoodLevel(0);
            new ItemStack(ODItems.TENTACLES.get()).finishUsingItem(level, player);
            check(player.hasEffect(MobEffects.BLINDNESS), "Tentacles lost blindness effect");
            player.removeAllEffects();
            var remainder = new ItemStack(ODItems.BOWL_OF_GUARDIAN_SOUP.get()).finishUsingItem(level, player);
            check(player.hasEffect(ModEffects.COMFORT), "Soup lost comfort effect");
            check(remainder.is(Items.BOWL), "Soup must return a bowl");
            check(new ItemStack(ODItems.FUGU_SLICE.get()).get(DataComponents.CONSUMABLE).consumeSeconds() == 0.8F, "Fast food consume duration changed");
            var feast = (GuardianSoupBlock)ODBlocks.GUARDIAN_SOUP.get();
            BlockPos pos = new BlockPos(0, 120, 0);
            level.setBlockAndUpdate(pos, feast.defaultBlockState());
            int servings = feast.getMaxServings();
            for (int i = servings; i > 0; i--) {
                ItemStack bowls = new ItemStack(Items.BOWL);
                player.setItemInHand(InteractionHand.MAIN_HAND, bowls);
                feast.useItemOn(bowls, level.getBlockState(pos), level, pos, player, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false));
                check(level.getBlockState(pos).getValue(feast.getServingsProperty()) == i - 1, "Feast serving did not decrement");
            }
            check(level.getBlockState(pos).is(feast), "Leftover serving block must remain");
            level.removeBlock(pos, false);
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.FLINT_KNIFE.get()));
            for (var type : new EntityType<?>[]{EntityType.SQUID, EntityType.GLOW_SQUID, EntityType.GUARDIAN, EntityType.ELDER_GUARDIAN}) {
                var entity = type.create(level, EntitySpawnReason.COMMAND);
                var table = server.reloadableRegistries().getLootTable(type.getDefaultLootTable().orElseThrow());
                var parameters = new LootParams.Builder(level).withParameter(LootContextParams.THIS_ENTITY, entity)
                    .withParameter(LootContextParams.ORIGIN, entity.position()).withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().playerAttack(player))
                    .withParameter(LootContextParams.ATTACKING_ENTITY, player).withParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, player).withParameter(LootContextParams.LAST_DAMAGE_PLAYER, player).create(LootContextParamSets.ENTITY);
                var drops = table.getRandomItems(parameters);
                check(drops.stream().anyMatch(s -> BuiltInRegistries.ITEM.getKey(s.getItem()).getNamespace().equals("oceansdelight")), "Missing ocean loot for " + type);
            }
            String result = "Ocean's Delight server validation passed: " + checks + " checks, 25 items, 31 recipes, food effects, bowl return, feast serving, four entity loot integrations\n";
            Files.writeString(Path.of("validation-passed.txt"), result);
            OceansDelight.LOGGER.info(result);
        } catch (Exception exception) { throw new IllegalStateException(exception); }
        finally { server.execute(() -> server.halt(false)); }
    }
}
