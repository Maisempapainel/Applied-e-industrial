/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.api.AEApi;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockCharger;
import appeng.client.render.effects.LightningFX;
import appeng.core.AEConfig;
import appeng.core.CommonHelper;
import appeng.core.features.AEFeature;
import appeng.helpers.ICustomCollision;
import appeng.tile.misc.TileCharger;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCharger
extends AEBaseTileBlock
implements ICustomCollision {
    public BlockCharger() {
        super(Material.field_151573_f);
        this.setTileEntity(TileCharger.class);
        this.func_149713_g(2);
        this.isOpaque = false;
        this.isFullSize = false;
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockCharger getRenderer() {
        return new RenderBlockCharger();
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        TileCharger tc;
        if (player.func_70093_af()) {
            return false;
        }
        if (Platform.isServer() && (tc = (TileCharger)this.getTileEntity((IBlockAccess)w, x, y, z)) != null) {
            tc.activate(player);
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149734_b(World w, int x, int y, int z, Random r) {
        if (!AEConfig.instance.enableEffects) {
            return;
        }
        if ((double)r.nextFloat() < 0.98) {
            return;
        }
        Object tile = this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile instanceof TileCharger) {
            TileCharger tc = (TileCharger)tile;
            if (AEApi.instance().definitions().materials().certusQuartzCrystalCharged().isSameAs(tc.func_70301_a(0))) {
                double xOff = 0.0;
                double yOff = 0.0;
                double zOff = 0.0;
                for (int bolts = 0; bolts < 3; ++bolts) {
                    if (!CommonHelper.proxy.shouldAddParticles(r)) continue;
                    LightningFX fx = new LightningFX(w, 0.5 + (double)x, 0.5 + (double)y, 0.5 + (double)z, 0.0, 0.0, 0.0);
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx);
                }
            }
        }
    }

    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(World w, int x, int y, int z, Entity e, boolean isVisual) {
        TileCharger tile = (TileCharger)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            double twoPixels = 0.125;
            ForgeDirection up = tile.getUp();
            ForgeDirection forward = tile.getForward();
            AxisAlignedBB bb = AxisAlignedBB.func_72330_a((double)0.125, (double)0.125, (double)0.125, (double)0.875, (double)0.875, (double)0.875);
            if (up.offsetX != 0) {
                bb.field_72340_a = 0.0;
                bb.field_72336_d = 1.0;
            }
            if (up.offsetY != 0) {
                bb.field_72338_b = 0.0;
                bb.field_72337_e = 1.0;
            }
            if (up.offsetZ != 0) {
                bb.field_72339_c = 0.0;
                bb.field_72334_f = 1.0;
            }
            switch (forward) {
                case DOWN: {
                    bb.field_72337_e = 1.0;
                    break;
                }
                case UP: {
                    bb.field_72338_b = 0.0;
                    break;
                }
                case NORTH: {
                    bb.field_72334_f = 1.0;
                    break;
                }
                case SOUTH: {
                    bb.field_72339_c = 0.0;
                    break;
                }
                case EAST: {
                    bb.field_72340_a = 0.0;
                    break;
                }
                case WEST: {
                    bb.field_72336_d = 1.0;
                    break;
                }
            }
            return Collections.singletonList(bb);
        }
        return Collections.singletonList(AxisAlignedBB.func_72330_a((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0));
    }

    @Override
    public void addCollidingBlockToList(World w, int x, int y, int z, AxisAlignedBB bb, List<AxisAlignedBB> out, Entity e) {
        out.add(AxisAlignedBB.func_72330_a((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0));
    }
}

