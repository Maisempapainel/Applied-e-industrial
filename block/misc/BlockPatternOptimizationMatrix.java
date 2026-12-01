/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.tile.misc.TilePatternOptimizationMatrix;
import java.util.EnumSet;
import net.minecraft.block.material.Material;

public class BlockPatternOptimizationMatrix
extends AEBaseTileBlock {
    public BlockPatternOptimizationMatrix() {
        super(Material.field_151573_f);
        this.setTileEntity(TilePatternOptimizationMatrix.class);
        this.setFeature(EnumSet.of(AEFeature.PatternsOptimizer));
    }
}

