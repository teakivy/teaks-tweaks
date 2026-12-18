package me.teakivy.teakstweaks.packs.fixeditemframes;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/fixed-item-frames")
public record FixedItemFramesConfig(
        @ConfigOption("SHEARS")
        @Comment({
            "The item to use when \"fixing\"/\"unfixing\" the item frame",
            "(If the item is a tool, one durability will be used, else the item will be consumed)"
        })
        String itemToUse
) {}
