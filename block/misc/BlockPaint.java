/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.material.MaterialLiquid
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockPaint;
import appeng.core.features.AEFeature;
import appeng.tile.misc.TilePaint;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPaint
extends AEBaseTileBlock {
    public BlockPaint() {
        super((Material)new MaterialLiquid(MapColor.field_151660_b));
        this.setTileEntity(TilePaint.class);
        this.func_149713_g(0);
        this.isFullSize = false;
        this.isOpaque = false;
        this.setFeature(EnumSet.of(AEFeature.PaintBalls));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockPaint getRenderer() {
        return new RenderBlockPaint();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
    }

    public AxisAlignedBB func_149668_a(World world, int x, int y, int z) {
        return null;
    }

    public boolean func_149678_a(int metadata, boolean isHoldingRightClick) {
        return false;
    }

    public void func_149695_a(World w, int x, int y, int z, Block junk) {
        TilePaint tp = (TilePaint)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tp != null) {
            tp.onNeighborBlockChange();
        }
    }

    public Item func_149650_a(int meta, Random random, int fortune) {
        return null;
    }

    public void func_149690_a(World world, int x, int y, int z, int meta, float chance, int fortune) {
    }

    public void func_149639_l(World w, int x, int y, int z) {
        if (Platform.isServer()) {
            w.func_147465_d(x, y, z, Platform.AIR_BLOCK, 0, 3);
        }
    }

    public int getLightValue(IBlockAccess w, int x, int y, int z) {
        TilePaint tp = (TilePaint)this.getTileEntity(w, x, y, z);
        if (tp != null) {
            return tp.getLightLevel();
        }
        return 0;
    }

    public boolean isReplaceable(IBlockAccess world, int x, int y, int z) {
        return true;
    }

    public boolean isAir(IBlockAccess world, int x, int y, int z) {
        return true;
    }
}

