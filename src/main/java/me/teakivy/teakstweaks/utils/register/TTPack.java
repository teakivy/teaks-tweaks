package me.teakivy.teakstweaks.utils.register;

import me.teakivy.teakstweaks.packs.BasePack;
import me.teakivy.teakstweaks.packs.ConfigurablePack;
import me.teakivy.teakstweaks.packs.afkdisplay.AFKDisplay;
import me.teakivy.teakstweaks.packs.alwaysactivebeacons.AlwaysActiveBeacons;
import me.teakivy.teakstweaks.packs.anticreepergrief.AntiCreeperGrief;
import me.teakivy.teakstweaks.packs.antiendermangrief.AntiEndermanGrief;
import me.teakivy.teakstweaks.packs.antighastgrief.AntiGhastGrief;
import me.teakivy.teakstweaks.packs.armoredelytra.ArmoredElytra;
import me.teakivy.teakstweaks.packs.back.Back;
import me.teakivy.teakstweaks.packs.backtobed.BackToBed;
import me.teakivy.teakstweaks.packs.batmembranes.BatMembranes;
import me.teakivy.teakstweaks.packs.betterbonemeal.BetterBoneMeal;
import me.teakivy.teakstweaks.packs.bettergoldendandelion.BetterGoldenDandelion;
import me.teakivy.teakstweaks.packs.cauldronconcrete.CauldronConcrete;
import me.teakivy.teakstweaks.packs.cauldroncopper.CauldronCopper;
import me.teakivy.teakstweaks.packs.cauldronmud.CauldronMud;
import me.teakivy.teakstweaks.packs.cauldronpotions.CauldronPotions;
import me.teakivy.teakstweaks.packs.chatcolors.ChatColors;
import me.teakivy.teakstweaks.packs.chunkloaders.ChunkLoaders;
import me.teakivy.teakstweaks.packs.classicfishingloot.ClassicFishingLoot;
import me.teakivy.teakstweaks.packs.collectibleblocks.CollectibleBlocks;
import me.teakivy.teakstweaks.packs.confetticreepers.ConfettiCreepers;
import me.teakivy.teakstweaks.packs.coordshud.CoordsHud;
import me.teakivy.teakstweaks.packs.countmobdeaths.CountMobDeaths;
import me.teakivy.teakstweaks.packs.customnetherportals.CustomNetherPortals;
import me.teakivy.teakstweaks.packs.dirttograss.DirtToGrass;
import me.teakivy.teakstweaks.packs.disposal.Disposal;
import me.teakivy.teakstweaks.packs.doubleshulkershells.DoubleShulkerShells;
import me.teakivy.teakstweaks.packs.dragondrops.DragonDrops;
import me.teakivy.teakstweaks.packs.durabilityping.DurabilityPing;
import me.teakivy.teakstweaks.packs.easieraxolotlbreeding.EasierAxolotlBreeding;
import me.teakivy.teakstweaks.packs.easiermending.EasierMending;
import me.teakivy.teakstweaks.packs.easiernametags.EasierNametags;
import me.teakivy.teakstweaks.packs.elevators.Elevators;
import me.teakivy.teakstweaks.packs.fastleafdecay.FastLeafDecay;
import me.teakivy.teakstweaks.packs.fixeditemframes.FixedItemFrames;
import me.teakivy.teakstweaks.packs.graves.Graves;
import me.teakivy.teakstweaks.packs.harderendprogression.HarderEndProgression;
import me.teakivy.teakstweaks.packs.homes.Homes;
import me.teakivy.teakstweaks.packs.huskdropssand.HuskDropsSand;
import me.teakivy.teakstweaks.packs.infestedvillagers.InfestedVillagers;
import me.teakivy.teakstweaks.packs.instamine.InstaMine;
import me.teakivy.teakstweaks.packs.invisibleitemframes.InvisibleItemFrames;
import me.teakivy.teakstweaks.packs.foreverinvisible.ForeverInvisible;
import me.teakivy.teakstweaks.packs.itemaverages.ItemAverages;
import me.teakivy.teakstweaks.packs.killboats.KillBoats;
import me.teakivy.teakstweaks.packs.lapislock.LapisLock;
import me.teakivy.teakstweaks.packs.largerphantoms.LargerPhantoms;
import me.teakivy.teakstweaks.packs.leadanything.LeadAnything;
import me.teakivy.teakstweaks.packs.lecternreset.LecternReset;
import me.teakivy.teakstweaks.packs.miniblocks.MiniBlocks;
import me.teakivy.teakstweaks.packs.moremobheads.MoreMobHeads;
import me.teakivy.teakstweaks.packs.musicdiscengraver.MusicDiscEngraver;
import me.teakivy.teakstweaks.packs.netherportalcoords.NetherPortalCoords;
import me.teakivy.teakstweaks.packs.paintingpicker.PaintingPicker;
import me.teakivy.teakstweaks.packs.peacefulbees.PeacefulBees;
import me.teakivy.teakstweaks.packs.playerheaddrops.PlayerHeadDrops;
import me.teakivy.teakstweaks.packs.quickcommands.QuickCommands;
import me.teakivy.teakstweaks.packs.realtimeclock.RealTimeClock;
import me.teakivy.teakstweaks.packs.rotationwrench.RotationWrench;
import me.teakivy.teakstweaks.packs.sawmill.Sawmill;
import me.teakivy.teakstweaks.packs.silencemobs.SilenceMobs;
import me.teakivy.teakstweaks.packs.slimecream.SlimeCream;
import me.teakivy.teakstweaks.packs.spawn.Spawn;
import me.teakivy.teakstweaks.packs.spawningspheres.SpawningSpheres;
import me.teakivy.teakstweaks.packs.spectatoralts.SpectatorAlts;
import me.teakivy.teakstweaks.packs.spectatorconduitpower.SpectatorConduitPower;
import me.teakivy.teakstweaks.packs.spectatornightvision.SpectatorNightVision;
import me.teakivy.teakstweaks.packs.stairchairs.StairChairs;
import me.teakivy.teakstweaks.packs.stormchanneling.StormChanneling;
import me.teakivy.teakstweaks.packs.sudoku.Sudoku;
import me.teakivy.teakstweaks.packs.thundershrine.ThunderShrine;
import me.teakivy.teakstweaks.packs.tpa.TPA;
import me.teakivy.teakstweaks.packs.trackrawstatistics.TrackRawStatistics;
import me.teakivy.teakstweaks.packs.trackstatistics.TrackStatistics;
import me.teakivy.teakstweaks.packs.transferablepets.TransferablePets;
import me.teakivy.teakstweaks.packs.unlockallrecipes.UnlockAllRecipes;
import me.teakivy.teakstweaks.packs.unstickypistons.UnstickyPistons;
import me.teakivy.teakstweaks.packs.unwaxsigns.UnwaxSigns;
import me.teakivy.teakstweaks.packs.villagerdeathmessages.VillagerDeathMessages;
import me.teakivy.teakstweaks.packs.wanderingtraderannouncements.WanderingTraderAnnouncements;
import me.teakivy.teakstweaks.packs.wanderingtrades.WanderingTrades;
import me.teakivy.teakstweaks.packs.workstationhighlights.WorkstationHighlights;
import me.teakivy.teakstweaks.packs.xpmanagement.XPManagement;
import me.teakivy.teakstweaks.utils.config.gen.MainConfig;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;

public enum TTPack {
    AFK_DISPLAY("afk-display", AFKDisplay.class),
    ALWAYS_ACTIVE_BEACONS("always-active-beacons", AlwaysActiveBeacons.class),
    ANTI_CREEPER_GRIEF("anti-creeper-grief", AntiCreeperGrief.class),
    ANTI_ENDERMAN_GRIEF("anti-enderman-grief", AntiEndermanGrief.class),
    ANTI_GHAST_GRIEF("anti-ghast-grief", AntiGhastGrief.class),
    ARMORED_ELYTRA("armored-elytra", ArmoredElytra.class),
    BACK("back", Back.class),
    BACK_TO_BED("back-to-bed", BackToBed.class),
    BAT_MEMBRANES("bat-membranes", BatMembranes.class),
    BETTER_BONE_MEAL("better-bone-meal", BetterBoneMeal.class),
    BETTER_GOLDEN_DANDELION("better-golden-dandelion", BetterGoldenDandelion.class),
    CAULDRON_CONCRETE("cauldron-concrete", CauldronConcrete.class),
    CAULDRON_COPPER("cauldron-copper", CauldronCopper.class),
    CAULDRON_MUD("cauldron-mud", CauldronMud.class),
    CAULDRON_POTIONS("cauldron-potions", CauldronPotions.class),
    CHAT_COLORS("chat-colors", ChatColors.class),
    CHUNK_LOADERS("chunk-loaders", ChunkLoaders.class),
    CLASSIC_FISHING_LOOT("classic-fishing-loot", ClassicFishingLoot.class),
    COLLECTIBLE_BLOCKS("collectible-blocks", CollectibleBlocks.class),
    CONFETTI_CREEPERS("confetti-creepers", ConfettiCreepers.class),
    COORDS_HUD("coords-hud", CoordsHud.class),
    COUNT_MOB_DEATHS("count-mob-deaths", CountMobDeaths.class),
    CUSTOM_NETHER_PORTALS("custom-nether-portals", CustomNetherPortals.class),
    DIRT_TO_GRASS("dirt-to-grass", DirtToGrass.class),
    DISPOSAL("disposal", Disposal.class),
    DOUBLE_SHULKER_SHELLS("double-shulker-shells", DoubleShulkerShells.class),
    DRAGON_DROPS("dragon-drops", DragonDrops.class),
    DURABILITY_PING("durability-ping", DurabilityPing.class),
    EASIER_AXOLOTL_BREEDING("easier-axolotl-breeding", EasierAxolotlBreeding.class),
    EASIER_MENDING("easier-mending", EasierMending.class),
    EASIER_NAMETAGS("easier-nametags", EasierNametags.class),
    ELEVATORS("elevators", Elevators.class),
    FAST_LEAF_DECAY("fast-leaf-decay", FastLeafDecay.class),
    FIXED_ITEM_FRAMES("fixed-item-frames", FixedItemFrames.class),
    FOREVER_INVISIBLE("forever-invisible", ForeverInvisible.class),
    GRAVES("graves", Graves.class),
    HARDER_END_PROGRESSION("harder-end-progression", HarderEndProgression.class),
    HOMES("homes", Homes.class),
    HUSK_DROPS_SAND("husk-drops-sand", HuskDropsSand.class),
    INFESTED_VILLAGERS("infested-villagers", InfestedVillagers.class),
    INSTA_MINE("insta-mine", InstaMine.class),
    INVISIBLE_ITEM_FRAMES("invisible-item-frames", InvisibleItemFrames.class),
    ITEM_AVERAGES("item-averages", ItemAverages.class),
    KILL_BOATS("kill-boats", KillBoats.class),
    LAPIS_LOCK("lapis-lock", LapisLock.class),
    LARGER_PHANTOMS("larger-phantoms", LargerPhantoms.class),
    LEAD_ANYTHING("lead-anything", LeadAnything.class),
    LECTERN_RESET("lectern-reset", LecternReset.class),
    MINI_BLOCKS("mini-blocks", MiniBlocks.class),
    MORE_MOB_HEADS("more-mob-heads", MoreMobHeads.class),
    MUSIC_DISC_ENGRAVER("music-disc-engraver", MusicDiscEngraver.class),
    NETHER_PORTAL_COORDS("nether-portal-coords", NetherPortalCoords.class),
    PAINTING_PICKER("painting-picker", PaintingPicker.class),
    PEACEFUL_BEES("peaceful-bees", PeacefulBees.class),
    PLAYER_HEAD_DROPS("player-head-drops", PlayerHeadDrops.class),
    QUICK_COMMANDS("quick-commands", QuickCommands.class),
    REAL_TIME_CLOCK("real-time-clock", RealTimeClock.class),
    ROTATION_WRENCH("rotation-wrench", RotationWrench.class),
    SAWMILL("sawmill", Sawmill.class),
    SILENCE_MOBS("silence-mobs", SilenceMobs.class),
    SLIME_CREAM("slime-cream", SlimeCream.class),
    SPAWN("spawn", Spawn.class),
    SPAWNING_SPHERES("spawning-spheres", SpawningSpheres.class),
    SPECTATOR_ALTS("spectator-alts", SpectatorAlts.class),
    SPECTATOR_CONDUIT_POWER("spectator-conduit-power", SpectatorConduitPower.class),
    SPECTATOR_NIGHT_VISION("spectator-night-vision", SpectatorNightVision.class),
    STAIR_CHAIRS("stair-chairs", StairChairs.class),
    STORM_CHANNELING("storm-channeling", StormChanneling.class),
    SUDOKU("sudoku", Sudoku.class),
    THUNDER_SHRINE("thunder-shrine", ThunderShrine.class),
    TPA("tpa", TPA.class),
    TRACK_RAW_STATISTICS("track-raw-statistics", TrackRawStatistics.class),
    TRACK_STATISTICS("track-statistics", TrackStatistics.class),
    TRANSFERABLE_PETS("transferable-pets", TransferablePets.class),
    UNLOCK_ALL_RECIPES("unlock-all-recipes", UnlockAllRecipes.class),
    UNSTICKY_PISTONS("unsticky-pistons", UnstickyPistons.class),
    UNWAX_SIGNS("unwax-signs", UnwaxSigns.class),
    VILLAGER_DEATH_MESSAGES("villager-death-messages", VillagerDeathMessages.class),
    WANDERING_TRADER_ANNOUNCEMENTS("wandering-trader-announcements", WanderingTraderAnnouncements.class),
    WANDERING_TRADES("wandering-trades", WanderingTrades.class),
    WORKSTATION_HIGHLIGHTS("workstation-highlights", WorkstationHighlights.class),
    XP_MANAGEMENT("xp-management", XPManagement.class);

    private final String key;
    private final Class<? extends BasePack> clazz;
    private BasePack pack;

    TTPack(String key, Class<? extends BasePack> clazz) {
        this.key = key;
        this.clazz = clazz;
    }

    public void instantiate() {
        if (isRegistered()) throw new IllegalStateException("Cannot replace active pack: " + key);
        try {
            Constructor<? extends BasePack> constructor = clazz.getConstructor();
            this.pack = constructor.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to instantiate pack: " + name(), e);
        }
    }

    public Class<? extends Record> getConfigType() {
        if (!ConfigurablePack.class.isAssignableFrom(clazz)) {
            return null;
        }

        if (clazz.getGenericSuperclass() instanceof ParameterizedType type
                && type.getRawType() == ConfigurablePack.class
                && type.getActualTypeArguments()[0] instanceof Class<?> configType
                && configType.isRecord()) {

            return configType.asSubclass(Record.class);
        }

        throw new IllegalStateException(
                "Unable to determine config type for " + key
        );
    }

    public String getKey() {
        return key;
    }

    public BasePack getPack() {
        return pack;
    }

    public static TTPack fromKey(String key) {
        for (TTPack pack : values()) {
            if (pack.getKey().equalsIgnoreCase(key)) {
                return pack;
            }
        }
        return null;
    }

    public void register() {
        if (isRegistered() || !isEnabled()) return;

        getPack().init();
    }

    public boolean isEnabled() {
        return MainConfig.isPackEnabled(key) || MainConfig.internal().devMode();
    }

    public ItemStack getItem() {
        return getPack().getItem();
    }

    @Override
    public String toString() {
        return key;
    }

    public boolean isRegistered() {
        return pack != null && pack.isRegistered();
    }

    public void unregister() {
        if (!isRegistered()) return;

        pack.unregister();
    }
}

