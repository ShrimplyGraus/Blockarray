package net.blockarray.fabric;

import net.blockarray.BlockarrayMain;
import net.fabricmc.api.ModInitializer;

public class BlockarrayMainFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        BlockarrayMain.init();
    }

}
