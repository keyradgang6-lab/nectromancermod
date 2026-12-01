package dev.lastnecromancer;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common/server entrypoint for The Last Necromancer.
 *
 * Keep game logic and authoritative state on the logical server. Client code
 * belongs in LastNecromancerClient to avoid loading client-only classes on a server.
 */
public final class LastNecromancer implements ModInitializer {
    public static final String MOD_ID = "lastnecromancer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("The Last Necromancer is awakening...");
        ModContent.register();
        ModEvents.register();
        ModNetworking.register();
        LOGGER.info("The Last Necromancer common initialization complete.");
    }
}
