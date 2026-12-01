package dev.lastnecromancer;

import net.fabricmc.api.ClientModInitializer;

/** Client-only entrypoint. Renderers, screens, keybindings and HUD hooks go here. */
public final class LastNecromancerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LastNecromancer.LOGGER.info("The Last Necromancer client initialized.");
        ClientContent.register();
    }
}
