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
package appeng.block.grindstone;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.grindstone.TileGrinder;
import appeng.util.Platform;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockGrinder
extends AEBaseTileBlock {
    public BlockGrinder() {
        super(Material.field_151576_e);
        this.setTileEntity(TileGrinder.class);
        this.func_149711_c(3.2f);
        this.setFeature(EnumSet.of(AEFeature.GrindStone));
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        TileGrinder tg = (TileGrinder)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null && !p.func_70093_af()) {
            Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_GRINDER);
            return true;
        }
        return false;
    }
}

