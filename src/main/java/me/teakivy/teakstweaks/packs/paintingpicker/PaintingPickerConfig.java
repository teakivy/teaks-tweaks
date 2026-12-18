package me.teakivy.teakstweaks.packs.paintingpicker;

import me.teakivy.teakstweaks.utils.config.annotations.*;

@Config("packs/painting-picker")
public record PaintingPickerConfig(
        @ConfigOption("true")
        @Comment("Whether or not to suggest the Unique Painting Items Resource pack (from Vanilla Tweaks)")
        boolean suggestPack
) {}
