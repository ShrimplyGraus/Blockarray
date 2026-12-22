package net.blockarray.init;

import net.blockarray.BlockarrayMain;
import net.blockarray.block.*;
import net.blockarray.mixin.FireBlockAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public class BlockInit {

    private static final Map<String, Block> BLOCKS = new LinkedHashMap<>();

    public static Block MARINE_CLAY;
    public static Block MARINE_TERRACOTTA;
    public static Block MARINE_TERRACOTTA_PILLAR;
    public static Block GLAZED_TERRACOTTA_PILLAR;
    public static Block CHISELED_MARINE_TERRACOTTA_PILLAR;
    public static final Map<DyeColor, Block> DYED_MARINE_TERRACOTTA = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_MARINE_TERRACOTTA_PILLAR = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Block> DYED_CHISELED_MARINE_TERRACOTTA_PILLAR = new EnumMap<>(DyeColor.class);
    public static Block GLAZED_MARINE_TERRACOTTA;
    public static final Map<DyeColor, Block> DYED_GLAZED_MARINE_TERRACOTTA = new EnumMap<>(DyeColor.class);
    public static Block FEATHER;
    public static Block IRON_GRATE;
    public static Block STICKMESH;

    public static Block PERIWINKLE;
    public static Block PERIWINKLE_STAIRS;
    public static Block PERIWINKLE_SLAB;
    public static Block PERIWINKLE_WALL;
    public static Block POLISHED_PERIWINKLE;
    public static Block POLISHED_PERIWINKLE_STAIRS;
    public static Block POLISHED_PERIWINKLE_SLAB;
    public static Block POLISHED_PERIWINKLE_WALL;
    public static Block PERIWINKLE_BRICKS;
    public static Block PERIWINKLE_BRICK_STAIRS;
    public static Block PERIWINKLE_BRICK_SLAB;
    public static Block PERIWINKLE_BRICK_WALL;
    public static Block CHISELED_PERIWINKLE;
    public static Block PERIWINKLE_TILES;
    public static Block PERIWINKLE_TILE_STAIRS;
    public static Block PERIWINKLE_TILE_SLAB;

    public static Block GARNET_BLOCK;
    public static Block BUDDING_GARNET;
    public static Block POLISHED_GARNET;
    public static Block SMALL_GARNET_BUD;
    public static Block MEDIUM_GARNET_BUD;
    public static Block LARGE_GARNET_BUD;
    public static Block GARNET_CLUSTER;
    public static Block GARNET_LAMP;

    public static Block HOLLOW_SANDY_SHELL;
    public static Block HOLLOW_SPUME_SHELL;
    public static Block HOLLOW_INTERTIDAL_SHELL;
    public static Block HOLLOW_BATHYAL_SHELL;
    public static Block HOLLOW_ABYSSAL_SHELL;

    public static final Map<Block, Block> DECORATED_PLANKS = new LinkedHashMap<>();

    public static Block SEASTONE;
    public static Block SEASTONE_STAIRS;
    public static Block SEASTONE_SLAB;
    public static Block SEASTONE_WALL;
    public static Block SEASTONE_BRICKS;
    public static Block SEASTONE_BRICK_STAIRS;
    public static Block SEASTONE_BRICK_SLAB;
    public static Block SEASTONE_BRICK_WALL;
    public static Block POLISHED_SEASTONE;
    public static Block POLISHED_SEASTONE_STAIRS;
    public static Block POLISHED_SEASTONE_SLAB;
    public static Block POLISHED_SEASTONE_WALL;
    public static Block SEASTONE_PILLAR;

    private static final Set<Block> SIZZLE_ROCK_BLOCKS = Collections.newSetFromMap(new IdentityHashMap<>());

    public static Block SIZZLE_ROCK;
    public static Block SIZZLE_ROCK_STAIRS;
    public static Block SIZZLE_ROCK_SLAB;
    public static Block SIZZLE_ROCK_WALL;
    public static Block SIZZLE_ROCK_BRICKS;
    public static Block SIZZLE_ROCK_BRICK_STAIRS;
    public static Block SIZZLE_ROCK_BRICK_SLAB;
    public static Block SIZZLE_ROCK_BRICK_WALL;
    public static Block POLISHED_SIZZLE_ROCK;
    public static Block POLISHED_SIZZLE_ROCK_STAIRS;
    public static Block POLISHED_SIZZLE_ROCK_SLAB;
    public static Block POLISHED_SIZZLE_ROCK_WALL;
    public static Block CHISELED_SIZZLE_ROCK;
    public static Block SIZZLE_ROCK_LANTERN;

    public static void registerBlocks(BiConsumer<Identifier, Block> registrar) {
        MARINE_CLAY = register(registrar, "marine_clay", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.CLAY).instrument(NoteBlockInstrument.FLUTE).strength(0.6F).sound(SoundType.GRAVEL));
        MARINE_TERRACOTTA = register(registrar, "marine_terracotta", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F));
        MARINE_TERRACOTTA_PILLAR = register(registrar, "marine_terracotta_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F));
        CHISELED_MARINE_TERRACOTTA_PILLAR = register(registrar, "chiseled_marine_terracotta_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F));
        for (DyeColor color : DyeColor.values()) {
            DYED_MARINE_TERRACOTTA.put(color, register(registrar, color.getName() + "_marine_terracotta", Block::new, BlockBehaviour.Properties.of().mapColor(color.getTerracottaColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
        }
        for (DyeColor color : DyeColor.values()) {
            DYED_MARINE_TERRACOTTA_PILLAR.put(color, register(registrar, color.getName() + "_marine_terracotta_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(color.getTerracottaColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
        }
        for (DyeColor color : DyeColor.values()) {
            DYED_CHISELED_MARINE_TERRACOTTA_PILLAR.put(color, register(registrar, color.getName() + "_chiseled_marine_terracotta_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(color.getTerracottaColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
        }
        for (DyeColor color : DyeColor.values()) {
            DYED_GLAZED_MARINE_TERRACOTTA.put(color, register(registrar, color.getName() + "_glazed_marine_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(color.getMapColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.4F).pushReaction(PushReaction.PUSH)));
        }
        GLAZED_MARINE_TERRACOTTA = register(registrar, "glazed_marine_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.4F).pushReaction(PushReaction.PUSH));

        FEATHER = register(registrar, "feather", FeatherBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.FLUTE).strength(0.8F).sound(SoundType.WOOL).ignitedByLava());
        IRON_GRATE = register(registrar, "iron_grate", IronGrateBlock::new, BlockBehaviour.Properties.of().requiresCorrectToolForDrops().mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.IRON_XYLOPHONE).strength(5F, 6F).sound(SoundType.IRON).noOcclusion().isValidSpawn((state, level, pos, entityType) -> false).isRedstoneConductor((state, level, pos) -> false).isSuffocating((state, level, pos) -> false));
        STICKMESH = register(registrar, "stickmesh", StickmeshBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).instabreak().noOcclusion().isValidSpawn((state, level, pos, entityType) -> false).isRedstoneConductor((state, level, pos) -> false).isSuffocating((state, level, pos) -> false));

        PERIWINKLE = register(registrar, "periwinkle", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(0.8F).requiresCorrectToolForDrops());
        PERIWINKLE_STAIRS = registerStairs(registrar, "periwinkle_stairs", PERIWINKLE);
        PERIWINKLE_SLAB = registerSlab(registrar, "periwinkle_slab", PERIWINKLE);
        PERIWINKLE_WALL = registerWall(registrar, "periwinkle_wall", PERIWINKLE);
        POLISHED_PERIWINKLE = register(registrar, "polished_periwinkle", Block::new, BlockBehaviour.Properties.ofLegacyCopy(PERIWINKLE));
        POLISHED_PERIWINKLE_STAIRS = registerStairs(registrar, "polished_periwinkle_stairs", POLISHED_PERIWINKLE);
        POLISHED_PERIWINKLE_SLAB = registerSlab(registrar, "polished_periwinkle_slab", POLISHED_PERIWINKLE);
        POLISHED_PERIWINKLE_WALL = registerWall(registrar, "polished_periwinkle_wall", POLISHED_PERIWINKLE);
        PERIWINKLE_BRICKS = register(registrar, "periwinkle_bricks", Block::new, BlockBehaviour.Properties.ofLegacyCopy(PERIWINKLE));
        PERIWINKLE_BRICK_STAIRS = registerStairs(registrar, "periwinkle_brick_stairs", PERIWINKLE_BRICKS);
        PERIWINKLE_BRICK_SLAB = registerSlab(registrar, "periwinkle_brick_slab", PERIWINKLE_BRICKS);
        PERIWINKLE_BRICK_WALL = registerWall(registrar, "periwinkle_brick_wall", PERIWINKLE_BRICKS);
        CHISELED_PERIWINKLE = register(registrar, "chiseled_periwinkle", Block::new, BlockBehaviour.Properties.ofLegacyCopy(PERIWINKLE));
        PERIWINKLE_TILES = register(registrar, "periwinkle_tiles", Block::new, BlockBehaviour.Properties.ofLegacyCopy(PERIWINKLE));
        PERIWINKLE_TILE_STAIRS = registerStairs(registrar, "periwinkle_tile_stairs", PERIWINKLE_TILES);
        PERIWINKLE_TILE_SLAB = registerSlab(registrar, "periwinkle_tile_slab", PERIWINKLE_TILES);

        GARNET_BLOCK = register(registrar, "garnet_block", AmethystBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(1.5F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops());
        BUDDING_GARNET = register(registrar, "budding_garnet", BuddingGarnetBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).randomTicks().strength(1.5F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops().pushReaction(PushReaction.POPPED));
        POLISHED_GARNET = register(registrar, "polished_garnet", AmethystBlock::new, BlockBehaviour.Properties.ofLegacyCopy(GARNET_BLOCK));
        SMALL_GARNET_BUD = registerGarnetCluster(registrar, "small_garnet_bud", 3.0F, 8.0F, SoundType.SMALL_AMETHYST_BUD, 1);
        MEDIUM_GARNET_BUD = registerGarnetCluster(registrar, "medium_garnet_bud", 4.0F, 10.0F, SoundType.LARGE_AMETHYST_BUD, 2);
        LARGE_GARNET_BUD = registerGarnetCluster(registrar, "large_garnet_bud", 5.0F, 10.0F, SoundType.MEDIUM_AMETHYST_BUD, 4);
        GARNET_CLUSTER = registerGarnetCluster(registrar, "garnet_cluster", 7.0F, 10.0F, SoundType.AMETHYST_CLUSTER, 5);
        GARNET_LAMP = register(registrar, "garnet_lamp", GarnetLampBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.3F).sound(SoundType.GLASS).lightLevel(state -> state.getValue(GarnetLampBlock.LIT) ? 15 : 0));

        HOLLOW_SANDY_SHELL = registerShell(registrar, "hollow_sandy_shell", MapColor.SAND);
        HOLLOW_SPUME_SHELL = registerShell(registrar, "hollow_spume_shell", MapColor.QUARTZ);
        HOLLOW_INTERTIDAL_SHELL = registerShell(registrar, "hollow_intertidal_shell", MapColor.COLOR_LIGHT_BLUE);
        HOLLOW_BATHYAL_SHELL = registerShell(registrar, "hollow_bathyal_shell", MapColor.COLOR_BLUE);
        HOLLOW_ABYSSAL_SHELL = registerShell(registrar, "hollow_abyssal_shell", MapColor.COLOR_BLACK);

        for (Block planks : List.of(Blocks.OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.BIRCH_PLANKS, Blocks.JUNGLE_PLANKS, Blocks.ACACIA_PLANKS, Blocks.DARK_OAK_PLANKS, Blocks.MANGROVE_PLANKS, Blocks.CHERRY_PLANKS, Blocks.PALE_OAK_PLANKS, Blocks.POPLAR_PLANKS, Blocks.BAMBOO_PLANKS, Blocks.CRIMSON_PLANKS, Blocks.WARPED_PLANKS)) {
            DECORATED_PLANKS.put(planks, register(registrar, "decorated_" + BuiltInRegistries.BLOCK.getKey(planks).getPath(), Block::new, BlockBehaviour.Properties.ofLegacyCopy(planks)));
        }

        SEASTONE = register(registrar, "seastone", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F));
        SEASTONE_STAIRS = registerStairs(registrar, "seastone_stairs", SEASTONE);
        SEASTONE_SLAB = registerSlab(registrar, "seastone_slab", SEASTONE);
        SEASTONE_WALL = registerWall(registrar, "seastone_wall", SEASTONE);
        SEASTONE_BRICKS = register(registrar, "seastone_bricks", Block::new, BlockBehaviour.Properties.ofLegacyCopy(SEASTONE));
        SEASTONE_BRICK_STAIRS = registerStairs(registrar, "seastone_brick_stairs", SEASTONE_BRICKS);
        SEASTONE_BRICK_SLAB = registerSlab(registrar, "seastone_brick_slab", SEASTONE_BRICKS);
        SEASTONE_BRICK_WALL = registerWall(registrar, "seastone_brick_wall", SEASTONE_BRICKS);
        POLISHED_SEASTONE = register(registrar, "polished_seastone", Block::new, BlockBehaviour.Properties.ofLegacyCopy(SEASTONE));
        POLISHED_SEASTONE_STAIRS = registerStairs(registrar, "polished_seastone_stairs", POLISHED_SEASTONE);
        POLISHED_SEASTONE_SLAB = registerSlab(registrar, "polished_seastone_slab", POLISHED_SEASTONE);
        POLISHED_SEASTONE_WALL = registerWall(registrar, "polished_seastone_wall", POLISHED_SEASTONE);
        SEASTONE_PILLAR = register(registrar, "seastone_pillar", RotatedPillarBlock::new, BlockBehaviour.Properties.ofLegacyCopy(SEASTONE));

        SIZZLE_ROCK = register(registrar, "sizzle_rock", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F));
        SIZZLE_ROCK_STAIRS = registerStairs(registrar, "sizzle_rock_stairs", SIZZLE_ROCK);
        SIZZLE_ROCK_SLAB = registerSlab(registrar, "sizzle_rock_slab", SIZZLE_ROCK);
        SIZZLE_ROCK_WALL = registerWall(registrar, "sizzle_rock_wall", SIZZLE_ROCK);
        SIZZLE_ROCK_BRICKS = register(registrar, "sizzle_rock_bricks", Block::new, BlockBehaviour.Properties.ofLegacyCopy(SIZZLE_ROCK));
        SIZZLE_ROCK_BRICK_STAIRS = registerStairs(registrar, "sizzle_rock_brick_stairs", SIZZLE_ROCK_BRICKS);
        SIZZLE_ROCK_BRICK_SLAB = registerSlab(registrar, "sizzle_rock_brick_slab", SIZZLE_ROCK_BRICKS);
        SIZZLE_ROCK_BRICK_WALL = registerWall(registrar, "sizzle_rock_brick_wall", SIZZLE_ROCK_BRICKS);
        POLISHED_SIZZLE_ROCK = register(registrar, "polished_sizzle_rock", Block::new, BlockBehaviour.Properties.ofLegacyCopy(SIZZLE_ROCK));
        POLISHED_SIZZLE_ROCK_STAIRS = registerStairs(registrar, "polished_sizzle_rock_stairs", POLISHED_SIZZLE_ROCK);
        POLISHED_SIZZLE_ROCK_SLAB = registerSlab(registrar, "polished_sizzle_rock_slab", POLISHED_SIZZLE_ROCK);
        POLISHED_SIZZLE_ROCK_WALL = registerWall(registrar, "polished_sizzle_rock_wall", POLISHED_SIZZLE_ROCK);
        CHISELED_SIZZLE_ROCK = register(registrar, "chiseled_sizzle_rock", Block::new, BlockBehaviour.Properties.ofLegacyCopy(SIZZLE_ROCK));
        SIZZLE_ROCK_LANTERN = register(registrar, "sizzle_rock_lantern", SizzleRockLanternBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(1.5F).sound(SoundType.STONE).lightLevel(state -> state.getValue(GarnetLampBlock.LIT) ? 15 : 0));

        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_STAIRS);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_SLAB);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_WALL);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_BRICKS);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_BRICK_STAIRS);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_BRICK_SLAB);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_BRICK_WALL);
        SIZZLE_ROCK_BLOCKS.add(POLISHED_SIZZLE_ROCK);
        SIZZLE_ROCK_BLOCKS.add(POLISHED_SIZZLE_ROCK_STAIRS);
        SIZZLE_ROCK_BLOCKS.add(POLISHED_SIZZLE_ROCK_SLAB);
        SIZZLE_ROCK_BLOCKS.add(POLISHED_SIZZLE_ROCK_WALL);
        SIZZLE_ROCK_BLOCKS.add(CHISELED_SIZZLE_ROCK);
        SIZZLE_ROCK_BLOCKS.add(SIZZLE_ROCK_LANTERN);
    }

    public static void registerFlammables() {
        DECORATED_PLANKS.forEach((planks, decorated) -> {
            if (planks.defaultBlockState().ignitedByLava()) {
                ((FireBlockAccessor) Blocks.FIRE).blockarray$setFlammable(decorated, 5, 20);
            }
        });
    }

    public static void registerBlockItems(BiConsumer<Identifier, Item> registrar) {
        BLOCKS.forEach((id, block) -> registerBlockItem(registrar, id, block, BlockItem::new));
    }

    private static Block register(BiConsumer<Identifier, Block> registrar, String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Identifier identifier = BlockarrayMain.identifierOf(id);
        Block block = factory.apply(properties.setId(ResourceKey.create(Registries.BLOCK, identifier)));
        registrar.accept(identifier, block);
        BLOCKS.put(id, block);
        return block;
    }

    private static Block registerStairs(BiConsumer<Identifier, Block> registrar, String id, Block base) {
        return register(registrar, id, properties -> new BlockarrayStairBlock(base.defaultBlockState(), properties), BlockBehaviour.Properties.ofLegacyCopy(base).isViewBlocking(BlockInit::nearPlaneIntersectsOutline));
    }

    private static Block registerSlab(BiConsumer<Identifier, Block> registrar, String id, Block base) {
        return register(registrar, id, SlabBlock::new, BlockBehaviour.Properties.ofLegacyCopy(base).isViewBlocking(BlockInit::nearPlaneIntersectsOutline));
    }

    private static Block registerWall(BiConsumer<Identifier, Block> registrar, String id, Block base) {
        return register(registrar, id, WallBlock::new, BlockBehaviour.Properties.ofLegacyCopy(base).forceSolidOn());
    }

    private static Block registerGarnetCluster(BiConsumer<Identifier, Block> registrar, String id, float height, float width, SoundType sound, int light) {
        return register(registrar, id, properties -> new AmethystClusterBlock(height, width, properties), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).forceSolidOn().noOcclusion().sound(sound).strength(1.5F).lightLevel(state -> light).pushReaction(PushReaction.POPPED));
    }

    private static Block registerShell(BiConsumer<Identifier, Block> registrar, String id, MapColor mapColor) {
        return register(registrar, id, Block::new, BlockBehaviour.Properties.of().mapColor(mapColor).instrument(NoteBlockInstrument.XYLOPHONE).requiresCorrectToolForDrops().strength(2.0F).sound(SoundType.BONE_BLOCK));
    }

    private static boolean nearPlaneIntersectsOutline(BlockState state, BlockGetter level, BlockPos pos, AABB nearPlaneBox) {
        for (AABB outlineBox : state.getOcclusionShape().toAabbs()) {
            if (outlineBox.move(pos).intersects(nearPlaneBox)) {
                return true;
            }
        }
        return false;
    }

    private static void registerBlockItem(BiConsumer<Identifier, Item> registrar, String id, Block block, BiFunction<Block, Item.Properties, Item> itemFactory) {
        Identifier identifier = BlockarrayMain.identifierOf(id);
        Item.Properties properties = new Item.Properties().setId(ResourceKey.create(Registries.ITEM, identifier)).useBlockDescriptionPrefix();
        if (SIZZLE_ROCK_BLOCKS.contains(block)) {
            properties = properties.fireResistant();
        }
        Item item = itemFactory.apply(block, properties);
        registrar.accept(identifier, item);
        ItemInit.TAB_ITEMS.add(item);
    }
}
