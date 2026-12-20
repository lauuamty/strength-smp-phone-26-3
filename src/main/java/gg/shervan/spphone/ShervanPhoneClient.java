package gg.shervan.spphone;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class ShervanPhoneClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("sp_shervan_phone", "main")
    );
    private KeyMapping openPhone;

    @Override
    public void onInitializeClient() {
        openPhone = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.sp_shervan_phone.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            CATEGORY
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPhone.consumeClick()) {
                if (client.player != null && client.gui.screen() == null) {
                    client.setScreenAndShow(new PhoneScreen());
                }
            }
        });
    }
}
