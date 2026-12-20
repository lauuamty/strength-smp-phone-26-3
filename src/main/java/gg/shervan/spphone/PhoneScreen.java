package gg.shervan.spphone;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PhoneScreen extends Screen {
    private static final int BG = 0xFF090711;
    private static final int PANEL = 0xFF191425;
    private static final int PURPLE = 0xFFAA83FF;
    private static final int WHITE = 0xFFF8F5FF;
    private static final int MUTED = 0xFFB8AFC8;
    private final String app;

    public PhoneScreen() {
        this("HOME");
    }

    private PhoneScreen(String app) {
        super(Component.literal("SP-SHERVAN PHONE"));
        this.app = app;
    }

    @Override
    protected void init() {
        int x = (width - 310) / 2;
        int y = (height - 520) / 2;
        if ("HOME".equals(app)) {
            String[][] apps = {
                {"Messages", "Calls", "Contacts"},
                {"My Number", "Photos", "Google"},
                {"YouTube", "Cases", "Settings"}
            };
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    String name = apps[row][col];
                    addRenderableWidget(Button.builder(Component.literal(name), button -> {
                        if (minecraft != null) minecraft.setScreen(new PhoneScreen(name));
                    }).bounds(x + 16 + col * 94, y + 205 + row * 72, 84, 48).build());
                }
            }
        } else {
            addRenderableWidget(Button.builder(Component.literal("‹  BACK"), button -> {
                if (minecraft != null) minecraft.setScreen(new PhoneScreen());
            }).bounds(x + 18, y + 450, 274, 24).build());
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int w = 310, h = 520;
        int x = (width - w) / 2, y = (height - h) / 2;
        g.fill(0, 0, width, height, 0x99030008);
        rounded(g, x - 7, y - 7, w + 14, h + 14, 0xFF393342);
        rounded(g, x - 3, y - 3, w + 6, h + 6, 0xFF050409);
        rounded(g, x, y, w, h, BG);
        rounded(g, x + 111, y + 10, 88, 22, 0xFF020204);
        g.drawString(font, "9:41", x + 18, y + 17, WHITE, true);
        g.drawString(font, "●  ▮  ▰", x + w - 66, y + 17, WHITE, true);

        if ("HOME".equals(app)) {
            g.drawString(font, "SHERVAN NETWORK", x + 20, y + 55, MUTED, true);
            g.drawString(font, "Your world. Your people.", x + 20, y + 76, WHITE, true);
            rounded(g, x + 18, y + 105, w - 36, 83, 0xFF29213A);
            g.drawString(font, "YOUR SHERVAN LINE", x + 32, y + 120, PURPLE, true);
            g.drawString(font, phoneNumber(), x + 32, y + 143, WHITE, true);
            g.drawString(font, "Bound to this Minecraft account", x + 32, y + 164, MUTED, true);
            rounded(g, x + 18, y + h - 86, w - 36, 48, 0xFF30263F);
            g.drawCenteredString(font, Component.literal("SP-SHERVAN PHONE"), x + w / 2, y + h - 68, WHITE);
        } else {
            g.drawString(font, app.toUpperCase(), x + 20, y + 64, WHITE, true);
            g.drawString(font, "SP-SHERVAN PHONE", x + 20, y + 88, MUTED, true);
            rounded(g, x + 16, y + 115, w - 32, 230, PANEL);
            g.drawString(font, appDescription(), x + 30, y + 145, MUTED, true);
            if ("My Number".equals(app)) {
                g.drawString(font, phoneNumber(), x + 30, y + 185, WHITE, true);
                g.drawString(font, "Account-linked identifier", x + 30, y + 215, MUTED, true);
            }
        }
        rounded(g, x + 111, y + h - 14, 88, 4, WHITE);
        super.render(g, mouseX, mouseY, partialTick);
    }

    private String phoneNumber() {
        return minecraft != null && minecraft.player != null
            ? PhoneIdentity.number(minecraft.player.getUUID())
            : "Join a world to view your line";
    }

    private String appDescription() {
        return switch (app) {
            case "Messages" -> "Messaging service is not connected.";
            case "Calls" -> "Voice calling service is not connected.";
            case "Contacts" -> "Contact sync needs server support.";
            case "My Number" -> "Your Shervan line";
            case "Photos" -> "Minecraft screenshots are saved by the game.";
            case "Google" -> "Browser integration is not connected.";
            case "YouTube" -> "Video integration is not connected.";
            case "Cases" -> "Obsidian  ·  Violet Glass  ·  Midnight  ·  Aurora";
            default -> "AMOLED Purple  ·  PhoneLink credit retained.";
        };
    }

    private void rounded(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x + 4, y, x + w - 4, y + h, color);
        g.fill(x, y + 4, x + w, y + h - 4, color);
        g.fill(x + 2, y + 2, x + w - 2, y + h - 2, color);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
