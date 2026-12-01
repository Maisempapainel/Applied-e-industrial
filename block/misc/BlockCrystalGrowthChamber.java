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
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileCrystalGrowthChamber;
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

public class BlockCrystalGrowthChamber
extends AEBaseTileBlock {
    @SideOnly(value=Side.CLIENT)
    private IIcon off;

    public BlockCrystalGrowthChamber() {
        super(Material.field_151573_f);
        this.setTileEntity(TileCrystalGrowthChamber.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
        this.func_149711_c(1.0f);
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileCrystalGrowthChamber tg = (TileCrystalGrowthChamber)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_CRYSTAL_GROWTH_CHAMBER);
            }
            return true;
        }
        return false;
    }

    @Override
    public void func_149651_a(IIconRegister ir) {
        super.func_149651_a(ir);
        this.off = ir.func_94245_a("appliedenergistics2:CrystalGrowthChamber/main_off");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int direction, int metadata) {
        return this.field_149761_L;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149673_e(IBlockAccess w, int x, int y, int z, int s) {
        if (w.func_72805_g(x, y, z) == 0) {
            return this.off;
        }
        return this.field_149761_L;
    }

    protected String func_149641_N() {
        return "appliedenergistics2:CrystalGrowthChamber/main_on";
    }
}

