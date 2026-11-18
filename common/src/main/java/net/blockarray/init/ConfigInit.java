package net.blockarray.init;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.blockarray.config.BlockarrayConfig;

public class ConfigInit {

    public static BlockarrayConfig CONFIG = new BlockarrayConfig();

    public static void init(){
        AutoConfig.register(BlockarrayConfig.class, GsonConfigSerializer::new);
        CONFIG = AutoConfig.getConfigHolder(BlockarrayConfig.class).getConfig();
    }
}
