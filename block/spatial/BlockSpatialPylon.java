/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package appeng.block.spatial;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderSpatialPylon;
import appeng.core.features.AEFeature;
import appeng.helpers.AEGlassMaterial;
import appeng.tile.spatial.TileSpatialPylon;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSpatialPylon
extends AEBaseTileBlock {
    public BlockSpatialPylon() {
        super(AEGlassMaterial.INSTANCE);
        this.setTileEntity(TileSpatialPylon.class);
        this.setFeature(EnumSet.of(AEFeature.SpatialIO));
    }

    public void func_149695_a(World w, int x, int y, int z, Block junk) {
        TileSpatialPylon tsp = (TileSpatialPylon)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tsp != null) {
            tsp.onNeighborBlockChange();
        }
    }

    public int getLightValue(IBlockAccess w, int x, int y, int z) {
        TileSpatialPylon tsp = (TileSpatialPylon)this.getTileEntity(w, x, y, z);
        if (tsp != null) {
            return tsp.getLightValue();
        }
        return super.getLightValue(w, x, y, z);
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderSpatialPylon getRenderer() {
        return new RenderSpatialPylon();
    }
}

