package net.blockarray;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.blockarray.config.BlockarrayConfig;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BlockarrayMain {

    public static final String MOD_ID = "blockarray";

    public static BlockarrayConfig CONFIG = new BlockarrayConfig();
    public static final Logger LOGGER = LogManager.getLogger("Blockarray");


    public static void init() {
        AutoConfig.register(BlockarrayConfig.class, GsonConfigSerializer::new);
        CONFIG = AutoConfig.getConfigHolder(BlockarrayConfig.class).getConfig();
    }

    public static Identifier identifierOf(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

}
