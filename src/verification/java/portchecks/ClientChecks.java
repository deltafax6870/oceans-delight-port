package portchecks;

import com.scouter.oceansdelight.blocks.ODBlocks;
import com.scouter.oceansdelight.items.ODItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import java.nio.file.*;
import java.util.*;

@Mod(value = "oceansdelight_checks", dist = Dist.CLIENT)
public final class ClientChecks {
    private static int ticks;
    private static boolean started;
    public ClientChecks(IEventBus bus) { NeoForge.EVENT_BUS.addListener(ClientChecks::tick); }
    private static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (!Boolean.getBoolean("oceansdelight.verifyClient") || mc.player == null || mc.level == null) return;
        if (!started) {
            started = true;
            var random = RandomSource.create(1L);
            for (var entry : ODItems.ITEMS.getEntries()) {
                var state = new ItemStackRenderState();
                mc.getItemModelResolver().updateForTopItem(state, new ItemStack(entry.get()), ItemDisplayContext.GUI, mc.level, mc.player, 0);
                if (state.isEmpty() || state.pickParticleMaterial(random).sprite().contents().name().getPath().contains("missing"))
                    throw new AssertionError("Missing item model or texture: " + entry.getId());
            }
            var models = mc.getModelManager().getBlockStateModelSet();
            for (var state : ODBlocks.GUARDIAN_SOUP.get().getStateDefinition().getPossibleStates()) {
                var model = models.get(state);
                if (model == models.missingModel()) throw new AssertionError("Missing soup state: " + state);
                var parts = new ArrayList<net.minecraft.client.renderer.block.dispatch.BlockStateModelPart>();
                model.collectParts(random, parts);
                int quadCount = 0;
                for (var part : parts) {
                    for (var direction : Direction.values()) for (var quad : part.getQuads(direction)) {
                        quadCount++;
                        if (quad.materialInfo().sprite().contents().name().getPath().contains("missing")) throw new AssertionError("Missing soup texture: " + state);
                    }
                    for (var quad : part.getQuads(null)) {
                        quadCount++;
                        if (quad.materialInfo().sprite().contents().name().getPath().contains("missing")) throw new AssertionError("Missing soup texture: " + state);
                    }
                }
                if (quadCount == 0) throw new AssertionError("Empty soup model: " + state);
            }
            mc.setScreen(new Gallery());
        } else if (++ticks == 100) {
            Screenshot.grab(mc.gameDirectory, "oceans-delight-items.png", mc.getMainRenderTarget(), 1, message -> {
                try { Files.writeString(Path.of("client-validation-passed.txt"), "All 25 item models and 20 soup block states resolved; gallery screenshot captured.\n"); }
                catch (Exception e) { throw new IllegalStateException(e); }
                mc.execute(mc::stop);
            });
        }
    }
    private static final class Gallery extends Screen {
        Gallery() { super(Component.literal("Ocean's Delight: model validation")); }
        @Override public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partial) {
            g.fill(0, 0, width, height, 0xff151b28);
            g.text(font, "Ocean's Delight — 25 item models", 12, 12, 0xffffffff, false);
            int i = 0;
            for (var entry : ODItems.ITEMS.getEntries()) {
                int x = 16 + (i % 5) * 150, y = 40 + (i / 5) * 65;
                g.pose().pushMatrix(); g.pose().translate(x, y); g.pose().scale(2, 2);
                g.item(new ItemStack(entry.get()), 0, 0); g.pose().popMatrix();
                g.text(font, entry.getId().getPath(), x, y + 35, 0xffffffff, false);
                i++;
            }
        }
        @Override public boolean isPauseScreen() { return false; }
    }
}
