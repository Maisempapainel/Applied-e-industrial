/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 */
package appeng.block.stair;

import appeng.block.AEBaseStairBlock;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import net.minecraft.block.Block;

public class SkyStoneSmallBrickStairBlock
extends AEBaseStairBlock {
    public SkyStoneSmallBrickStairBlock(Block block, int meta) {
        super(block, meta, EnumSet.of(AEFeature.DecorativeQuartzBlocks));
    }
}

