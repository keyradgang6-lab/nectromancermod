package dev.lastnecromancer;

/**
 * Networking registration boundary.
 *
 * Future gameplay packets must validate all requested actions on the server.
 * Clients may request actions, but must never authoritatively set XP, souls,
 * mana, summon ownership, quest completion or cooldown state.
 */
public final class ModNetworking {
    private ModNetworking() {}

    public static void register() {
        LastNecromancer.LOGGER.info("Networking boundary initialized (no gameplay payloads in Phase 1).");
    }
}
