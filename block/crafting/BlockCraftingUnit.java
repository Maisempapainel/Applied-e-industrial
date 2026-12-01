/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.crafting;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockCraftingCPU;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.crafting.TileCraftingTile;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCraftingUnit
extends AEBaseTileBlock {
    static final int FLAG_FORMED = 8;

    public BlockCraftingUnit() {
        super(Material.field_151573_f);
        this.hasSubtypes = true;
        this.setTileEntity(TileCraftingTile.class);
        this.setFeature(EnumSet.of(AEFeature.CraftingCPU));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockCraftingCPU<? extends BlockCraftingUnit, ? extends TileCraftingTile> getRenderer() {
        return new RenderBlockCraftingCPU();
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata) {
            default: {
                iIcon = super.func_149691_a(0, 0);
                break;
            }
            case 1: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator.getIcon();
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingUnitFit.getIcon();
                break;
            }
            case 9: {
                iIcon = ExtraBlockTextures.BlockCraftingAcceleratorFit.getIcon();
                break;
            }
            case 2: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator4x.getIcon();
                break;
            }
            case 10: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator4xFit.getIcon();
                break;
            }
            case 3: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator16x.getIcon();
                break;
            }
            case 11: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator16xFit.getIcon();
            }
        }
        return iIcon;
    }

    @Override
    public boolean func_149727_a(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        TileCraftingTile tg = (TileCraftingTile)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null && !p.func_70093_af() && tg.isFormed() && tg.isActive()) {
            if (Platform.isClient()) {
                return true;
            }
            Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_CRAFTING_CPU);
            return true;
        }
        return super.func_149727_a(w, x, y, z, p, side, hitX, hitY, hitZ);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
        itemStacks.add(new ItemStack((Block)this, 1, 0));
        itemStacks.add(new ItemStack((Block)this, 1, 1));
        itemStacks.add(new ItemStack((Block)this, 1, 2));
        itemStacks.add(new ItemStack((Block)this, 1, 3));
    }

    @Override
    public void setRenderStateByMeta(int itemDamage) {
        IIcon front = this.func_149691_a(ForgeDirection.SOUTH.ordinal(), itemDamage);
        IIcon other = this.func_149691_a(ForgeDirection.NORTH.ordinal(), itemDamage);
        this.getRendererInstance().setTemporaryRenderIcons(other, other, front, other, other, other);
    }

    @Override
    public void func_149749_a(World w, int x, int y, int z, Block a, int b) {
        TileCraftingTile cp = (TileCraftingTile)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (cp != null) {
            cp.breakCluster();
            cp.spillPreviousState();
        }
        super.func_149749_a(w, x, y, z, a, b);
    }

    @Override
    public String getUnlocalizedName(ItemStack is) {
        if (is.func_77960_j() == 1) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator";
        }
        if (is.func_77960_j() == 2) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator4x";
        }
        if (is.func_77960_j() == 3) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator16x";
        }
        return this.getItemUnlocalizedName(is);
    }

    protected String getItemUnlocalizedName(ItemStack is) {
        return super.getUnlocalizedName(is);
    }

    public void func_149695_a(World w, int x, int y, int z, Block junk) {
        TileCraftingTile cp = (TileCraftingTile)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (cp != null) {
            cp.updateMultiBlock();
        }
    }

    public int func_149692_a(int meta) {
        return meta & 3;
    }

    public int func_149643_k(World w, int x, int y, int z) {
        int meta = w.func_72805_g(x, y, z);
        return this.func_149692_a(meta);
    }
}

