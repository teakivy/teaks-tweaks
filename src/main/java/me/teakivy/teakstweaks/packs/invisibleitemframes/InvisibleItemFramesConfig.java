package me.teakivy.teakstweaks.packs.invisibleitemframes;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/invisible-item-frames")
public record InvisibleItemFramesConfig(
        @ConfigOption("BRUSH")
        @Comment({
            "The item to use when changing the item frame's visibility",
            "(If the item is a tool, one durability will be used, else the item will be consumed)"
        })
        String itemToUse
) {}
