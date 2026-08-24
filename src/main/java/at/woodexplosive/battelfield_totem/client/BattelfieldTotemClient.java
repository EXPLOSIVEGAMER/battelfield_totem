package at.woodexplosive.battelfield_totem.client;

import at.woodexplosive.battelfield_totem.BattelfieldTotem;
import at.woodexplosive.battelfield_totem.client.render.HealShader;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import software.bernie.geckolib.animatable.GeoItem;

import javax.swing.text.JTextComponent;

public class BattelfieldTotemClient implements ClientModInitializer {

    public static final Identifier HEAL_VIGNETTE_ID = BattelfieldTotem.id("heal_vignette");

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> HealShader.register());
        HudElementRegistry.addLast(HEAL_VIGNETTE_ID, HealShader::hudElement);

        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.t",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                new KeyBinding.Category(BattelfieldTotem.id("t"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (key.wasPressed()) {
                if (client.player != null) {
                    ItemStack stack = client.player.getMainHandStack();
                    if (stack.getItem() instanceof GeoItem item) {
                        item.triggerAnim(client.player, GeoItem.getId(stack), "totem_controller", "totem.use");
                    }
                }
            }
        });
    }
}
