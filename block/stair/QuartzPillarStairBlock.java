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

public class QuartzPillarStairBlock
extends AEBaseStairBlock {
    public QuartzPillarStairBlock(Block block) {
        super(block, 0, EnumSet.of(AEFeature.DecorativeQuartzBlocks));
    }
}

