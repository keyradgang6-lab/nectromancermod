package dev.lastnecromancer;

/** Client registration boundary for screens, renderers, keybindings and HUD. */
public final class ClientContent {
    private ClientContent() {}

    public static void register() {
        LastNecromancer.LOGGER.info("Client content registration boundary initialized.");
    }
}
