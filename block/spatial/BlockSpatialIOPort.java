/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.spatial;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.spatial.TileSpatialIOPort;
import appeng.util.Platform;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockSpatialIOPort
extends AEBaseTileBlock {
    public BlockSpatialIOPort() {
        super(Material.field_151573_f);
        this.setTileEntity(TileSpatialIOPort.class);
        this.setFeature(EnumSet.of(AEFeature.SpatialIO));
    }

    public final void func_149695_a(World w, int x, int y, int z, Block junk) {
        TileSpatialIOPort te = (TileSpatialIOPort)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (te != null) {
            te.updateRedstoneState();
        }
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileSpatialIOPort tg = (TileSpatialIOPort)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_SPATIAL_IO_PORT);
            }
            return true;
        }
        return false;
    }
}

