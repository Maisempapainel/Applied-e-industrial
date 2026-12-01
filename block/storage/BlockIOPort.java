/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.storage;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderIOPort;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.storage.TileIOPort;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockIOPort
extends AEBaseTileBlock {
    public BlockIOPort() {
        super(Material.field_151573_f);
        this.setTileEntity(TileIOPort.class);
        this.setFeature(EnumSet.of(AEFeature.StorageCells, AEFeature.IOPort));
    }

    public final void func_149695_a(World w, int x, int y, int z, Block junk) {
        TileIOPort te = (TileIOPort)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (te != null) {
            te.updateRedstoneState();
        }
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderIOPort getRenderer() {
        return new RenderIOPort();
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileIOPort tg = (TileIOPort)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_IOPORT);
            }
            return true;
        }
        return false;
    }
}

