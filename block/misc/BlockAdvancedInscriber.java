/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.client.texture.FlippableIcon;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileAdvancedInscriber;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockAdvancedInscriber
extends AEBaseTileBlock {
    @SideOnly(value=Side.CLIENT)
    private IIcon topIcon;
    @SideOnly(value=Side.CLIENT)
    private IIcon sideIconOn;
    @SideOnly(value=Side.CLIENT)
    private IIcon sideIconOff;

    public BlockAdvancedInscriber() {
        super(Material.field_151573_f);
        this.setTileEntity(TileAdvancedInscriber.class);
        this.setFeature(EnumSet.of(AEFeature.Inscriber));
        this.func_149711_c(1.0f);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegistry) {
        this.topIcon = iconRegistry.func_94245_a("appliedenergistics2:BlockAdvancedInscriberTop");
        this.sideIconOn = iconRegistry.func_94245_a("appliedenergistics2:BlockAdvancedInscriberSideOn");
        this.sideIconOff = iconRegistry.func_94245_a("appliedenergistics2:BlockAdvancedInscriberSideOff");
        FlippableIcon top = new FlippableIcon(this.topIcon);
        FlippableIcon side = new FlippableIcon(this.sideIconOff);
        this.field_149761_L = this.topIcon;
        this.getRendererInstance().updateIcons(top, top, side, side, side, side);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int direction, int metadata) {
        if (direction == ForgeDirection.UP.ordinal() || direction == ForgeDirection.DOWN.ordinal()) {
            return this.topIcon;
        }
        return metadata == 1 ? this.sideIconOn : this.sideIconOff;
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileAdvancedInscriber tile = (TileAdvancedInscriber)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tile, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_ADVANCED_INSCRIBER);
            }
            return true;
        }
        return false;
    }
}

