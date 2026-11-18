package net.blockarray.config;

import java.util.ArrayList;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment;

@Config(name = "blockarray")
@Config.Gui.Background("minecraft:textures/block/stone.png")
public class BlockarrayConfig implements ConfigData {

    public int test = 0;
}
