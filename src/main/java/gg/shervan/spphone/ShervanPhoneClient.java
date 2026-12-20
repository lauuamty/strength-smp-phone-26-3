package gg.shervan.spphone;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class ShervanPhoneClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
        Identifier.fromNamespaceAndPath("sp_shervan_phone", "main")
    );
    private KeyMapping openPhone;

    @Override
    public void onInitializeClient() {
        openPhone = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.sp_shervan_phone.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            CATEGORY
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPhone.consumeClick()) {
                if (client.player != null && client.screen == null) {
                    client.setScreen(new PhoneScreen());
                }
            }
        });
    }
}
