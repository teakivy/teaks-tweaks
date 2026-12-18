package me.teakivy.teakstweaks.packs.villagerdeathmessages;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/villager-death-messages")
public record VillagerDeathMessagesConfig(
        @ConfigOption("true")
        @Comment("Whether or not to announce the death in chat, or only in console.")
        boolean showInChat
) {}
