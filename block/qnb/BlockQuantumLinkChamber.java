/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.qnb;

import appeng.block.qnb.BlockQuantumBase;
import appeng.client.EffectType;
import appeng.core.CommonHelper;
import appeng.core.sync.GuiBridge;
import appeng.helpers.AEGlassMaterial;
import appeng.tile.qnb.TileQuantumBridge;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockQuantumLinkChamber
extends BlockQuantumBase {
    public BlockQuantumLinkChamber() {
        super(AEGlassMaterial.INSTANCE);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149734_b(World w, int bx, int by, int bz, Random r) {
        TileQuantumBridge bridge = (TileQuantumBridge)this.getTileEntity((IBlockAccess)w, bx, by, bz);
        if (bridge != null && bridge.hasQES() && CommonHelper.proxy.shouldAddParticles(r)) {
            CommonHelper.proxy.spawnEffect(EffectType.Energy, w, (double)bx + 0.5, (double)by + 0.5, (double)bz + 0.5, null);
        }
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileQuantumBridge tg = (TileQuantumBridge)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_QNB);
            }
            return true;
        }
        return false;
    }

    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(World w, int x, int y, int z, Entity e, boolean isVisual) {
        double onePixel = 0.125;
        return Collections.singletonList(AxisAlignedBB.func_72330_a((double)0.125, (double)0.125, (double)0.125, (double)0.875, (double)0.875, (double)0.875));
    }

    @Override
    public void addCollidingBlockToList(World w, int x, int y, int z, AxisAlignedBB bb, List<AxisAlignedBB> out, Entity e) {
        double onePixel = 0.125;
        out.add(AxisAlignedBB.func_72330_a((double)0.125, (double)0.125, (double)0.125, (double)0.875, (double)0.875, (double)0.875));
    }
}

