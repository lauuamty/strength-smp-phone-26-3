package gg.shervan.spphone;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class ShervanPhoneClient implements ClientModInitializer {
    private KeyBinding openPhone;
    @Override public void onInitializeClient() {
        openPhone = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.sp_shervan_phone.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_P,
            "category.sp_shervan_phone"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPhone.wasPressed()) {
                if (client.currentScreen == null && client.player != null)
                    client.setScreen(new PhoneScreen());
            }
        });
    }
}
