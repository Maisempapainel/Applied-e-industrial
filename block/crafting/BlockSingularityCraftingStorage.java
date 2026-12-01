/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 */
package appeng.block.crafting;

import appeng.block.crafting.BlockCraftingStorage;
import appeng.client.texture.ExtraBlockTextures;
import appeng.tile.crafting.TileCraftingStorageTile;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

public class BlockSingularityCraftingStorage
extends BlockCraftingStorage {
    public BlockSingularityCraftingStorage() {
        this.setTileEntity(TileCraftingStorageTile.class);
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata & 0xFFFFFFF9) {
            default: {
                iIcon = super.func_149691_a(0, 0);
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingStorageSingularityFit.getIcon();
            }
        }
        return iIcon;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
        itemStacks.add(new ItemStack((Block)this, 1, 0));
    }

    @Override
    public String getUnlocalizedName(ItemStack is) {
        return "tile.appliedenergistics2.BlockCraftingStorageSingularity";
    }

    public String func_149641_N() {
        return "appliedenergistics2:BlockCraftingStorageSingularity";
    }
}

