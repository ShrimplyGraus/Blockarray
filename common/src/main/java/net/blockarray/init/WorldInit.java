package net.blockarray.init;

import net.blockarray.BlockarrayMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class WorldInit {

    public static final ResourceKey<PlacedFeature> DISK_MARINE_CLAY = ResourceKey.create(Registries.PLACED_FEATURE, BlockarrayMain.identifierOf("disk_marine_clay"));
    public static final ResourceKey<PlacedFeature> ORE_PERIWINKLE = ResourceKey.create(Registries.PLACED_FEATURE, BlockarrayMain.identifierOf("ore_periwinkle"));
    public static final ResourceKey<PlacedFeature> GARNET_GEODE = ResourceKey.create(Registries.PLACED_FEATURE, BlockarrayMain.identifierOf("garnet_geode"));
    public static final ResourceKey<PlacedFeature> ORE_SEASTONE = ResourceKey.create(Registries.PLACED_FEATURE, BlockarrayMain.identifierOf("ore_seastone"));
    public static final ResourceKey<PlacedFeature> ORE_SIZZLE_ROCK = ResourceKey.create(Registries.PLACED_FEATURE, BlockarrayMain.identifierOf("ore_sizzle_rock"));

}
