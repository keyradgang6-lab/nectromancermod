package dev.lastnecromancer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/** Server lifecycle hooks. Player progression hooks are added in Phase 2. */
public final class ModEvents {
    private ModEvents() {}

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server ->
                LastNecromancer.LOGGER.info("The Last Necromancer is active on server '{}'.",
                        server.getSaveProperties().getLevelName()));
        ServerLifecycleEvents.SERVER_STOPPING.register(server ->
                LastNecromancer.LOGGER.info("The Last Necromancer is saving its world state."));
    }
}
