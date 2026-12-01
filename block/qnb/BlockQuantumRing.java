/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package appeng.block.qnb;

import appeng.block.qnb.BlockQuantumBase;
import appeng.tile.qnb.TileQuantumBridge;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockQuantumRing
extends BlockQuantumBase {
    public BlockQuantumRing() {
        super(Material.field_151573_f);
    }

    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(World w, int x, int y, int z, Entity e, boolean isVisual) {
        double onePixel = 0.125;
        TileQuantumBridge bridge = (TileQuantumBridge)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (bridge != null && bridge.isCorner()) {
            onePixel = 0.25;
        } else if (bridge != null && bridge.isFormed()) {
            onePixel = 0.0625;
        }
        return Collections.singletonList(AxisAlignedBB.func_72330_a((double)onePixel, (double)onePixel, (double)onePixel, (double)(1.0 - onePixel), (double)(1.0 - onePixel), (double)(1.0 - onePixel)));
    }

    @Override
    public void addCollidingBlockToList(World w, int x, int y, int z, AxisAlignedBB bb, List<AxisAlignedBB> out, Entity e) {
        double onePixel = 0.125;
        TileQuantumBridge bridge = (TileQuantumBridge)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (bridge != null && bridge.isCorner()) {
            onePixel = 0.25;
        } else if (bridge != null && bridge.isFormed()) {
            onePixel = 0.0625;
        }
        out.add(AxisAlignedBB.func_72330_a((double)onePixel, (double)onePixel, (double)onePixel, (double)(1.0 - onePixel), (double)(1.0 - onePixel), (double)(1.0 - onePixel)));
    }
}

