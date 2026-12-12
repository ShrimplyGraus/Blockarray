package net.blockarray.fabric;

import net.blockarray.BlockarrayMain;
import net.blockarray.init.BlockInit;
import net.blockarray.init.ItemInit;
import net.blockarray.init.WorldInit;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

public class BlockarrayMainFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        BlockarrayMain.init();
        BlockInit.registerBlocks((id, block) -> Registry.register(BuiltInRegistries.BLOCK, id, block));
        BlockInit.registerFlammables();
        BlockInit.registerBlockItems((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ItemInit.registerItems((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ItemInit.registerCreativeModeTab((id, tab) -> Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id, tab));
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES, WorldInit.DISK_MARINE_CLAY);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES, WorldInit.ORE_SEASTONE);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES, WorldInit.ORE_SIZZLE_ROCK);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.LOCAL_MODIFICATIONS, WorldInit.ORE_PERIWINKLE);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.LOCAL_MODIFICATIONS, WorldInit.GARNET_GEODE);
    }

}
