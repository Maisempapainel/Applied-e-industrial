/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileCondenser;
import appeng.util.Platform;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCondenser
extends AEBaseTileBlock {
    public BlockCondenser() {
        super(Material.field_151573_f);
        this.setTileEntity(TileCondenser.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        TileCondenser tc;
        if (player.func_70093_af()) {
            return false;
        }
        if (Platform.isServer() && (tc = (TileCondenser)this.getTileEntity((IBlockAccess)w, x, y, z)) != null && !player.func_70093_af()) {
            Platform.openGUI(player, tc, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_CONDENSER);
            return true;
        }
        return true;
    }
}

