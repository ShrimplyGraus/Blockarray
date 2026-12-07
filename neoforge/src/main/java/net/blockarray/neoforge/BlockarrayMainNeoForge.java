package net.blockarray.neoforge;

import net.blockarray.BlockarrayMain;
import net.blockarray.init.BlockInit;
import net.blockarray.init.ItemInit;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(BlockarrayMain.MOD_ID)
public class BlockarrayMainNeoForge {

    public BlockarrayMainNeoForge(IEventBus modBus) {
        BlockarrayMain.init();
        modBus.addListener(this::register);
        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(BlockInit::registerFlammables));
    }

    private void register(RegisterEvent event) {
        event.register(Registries.BLOCK, helper -> BlockInit.registerBlocks(helper::register));
        event.register(Registries.ITEM, helper -> {
            BlockInit.registerBlockItems(helper::register);
            ItemInit.registerItems(helper::register);
        });
        event.register(Registries.CREATIVE_MODE_TAB, helper -> ItemInit.registerCreativeModeTab(helper::register));
    }

}
