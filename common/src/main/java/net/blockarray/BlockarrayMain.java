package net.blockarray;

import net.blockarray.init.BlockInit;
import net.blockarray.init.ConfigInit;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BlockarrayMain {

    public static final String MOD_ID = "blockarray";

    public static final Logger LOGGER = LogManager.getLogger("Blockarray");

    public static void init() {
        ConfigInit.init();
    }

    public static Identifier identifierOf(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

}
