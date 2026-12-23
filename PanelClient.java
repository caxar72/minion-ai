package minionai.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class PanelClient implements ClientModInitializer {
    static KeyMapping key;
    static KeyMapping visualsKey;

    @Override
    public void onInitializeClient() {
        key = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "Панель миньонов", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, KeyMapping.Category.MISC));
        visualsKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "Blox Visuals", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (key.consumeClick()) {
                if (mc.screen == null && mc.player != null) mc.setScreen(new PanelScreen());
            }
            while (visualsKey.consumeClick()) {
                if (mc.screen == null && mc.player != null) mc.setScreen(new BloxVisualsScreen());
                else if (mc.screen instanceof BloxVisualsScreen) mc.screen.onClose();
            }
        });
    }
}
