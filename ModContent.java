package dev.lastnecromancer;

/**
 * Central registration point for blocks, items, entities, sounds and components.
 * Registrations are intentionally split by content type as those systems are added.
 */
public final class ModContent {
    private ModContent() {}

    public static void register() {
        LastNecromancer.LOGGER.info("Registering mod content.");
        // Phase 2+: register RPG items, blocks, entity types and sounds here.
    }
}
