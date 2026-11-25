package net.blockarray.init;

import net.blockarray.BlockarrayMain;
import net.blockarray.block.BlockarrayStairBlock;
import net.blockarray.block.FeatherBlock;
import net.blockarray.block.IronGrateBlock;
import net.blockarray.block.StickmeshBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GlazedTerracottaBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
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
        Item item = itemFactory.apply(block, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, identifier)).useBlockDescriptionPrefix());
        registrar.accept(identifier, item);
        ItemInit.TAB_ITEMS.add(item);
    }
}
