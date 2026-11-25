package net.blockarray.init;

import net.blockarray.BlockarrayMain;
import net.blockarray.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class ItemInit {

    public static final ResourceKey<CreativeModeTab> BLOCKARRAY_ITEM_GROUP = ResourceKey.create(Registries.CREATIVE_MODE_TAB, BlockarrayMain.identifierOf("item_group"));
    public static final List<Item> TAB_ITEMS = new ArrayList<>();

    public static Item GARNET;

    public static void registerItems(BiConsumer<Identifier, Item> registrar) {
        GARNET = register(registrar, "garnet", Item::new, new Item.Properties());
    }

    public static void registerCreativeModeTab(BiConsumer<Identifier, CreativeModeTab> registrar) {
        registrar.accept(BLOCKARRAY_ITEM_GROUP.identifier(),
                Services.PLATFORM.createCreativeModeTab(Component.translatable("item.blockarray.item_group"), () -> new ItemStack(BlockInit.MARINE_TERRACOTTA), () -> TAB_ITEMS));
    }

    public static Item register(BiConsumer<Identifier, Item> registrar, String id, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Identifier identifier = BlockarrayMain.identifierOf(id);
        Item item = factory.apply(properties.setId(ResourceKey.create(Registries.ITEM, identifier)));
        registrar.accept(identifier, item);
        TAB_ITEMS.add(item);
        return item;
    }
}
