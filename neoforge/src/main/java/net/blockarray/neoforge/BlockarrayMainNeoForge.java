package net.blockarray.neoforge;

import net.blockarray.BlockarrayMain;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(BlockarrayMain.MOD_ID)
public class BlockarrayMainNeoForge {

    public BlockarrayMainNeoForge(IEventBus modBus) {
        BlockarrayMain.init();
    }

}
