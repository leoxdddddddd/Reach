package reach;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class ReachMod implements ClientModInitializer {
    public static boolean enabled = true;
    public static double reach = 3.0;

    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("Menu Reach", GLFW.GLFW_KEY_RIGHT_SHIFT, "Reach"));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (key.wasPressed()) mc.setScreen(new ReachScreen());
        });
    }
}
