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

import appeng.block.crafting.BlockCraftingUnit;
import appeng.block.crafting.ItemCraftingStorage;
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

public class BlockCraftingStorage
extends BlockCraftingUnit {
    public BlockCraftingStorage() {
        this.setTileEntity(TileCraftingStorageTile.class);
    }

    public Class<ItemCraftingStorage> getItemBlockClass() {
        return ItemCraftingStorage.class;
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata & 0xFFFFFFFB) {
            default: {
                iIcon = super.func_149691_a(0, 0);
                break;
            }
            case 1: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage4k.getIcon();
                break;
            }
            case 2: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage16k.getIcon();
                break;
            }
            case 3: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage64k.getIcon();
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage1kFit.getIcon();
                break;
            }
            case 9: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage4kFit.getIcon();
                break;
            }
            case 10: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage16kFit.getIcon();
                break;
            }
            case 11: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage64kFit.getIcon();
            }
        }
        return iIcon;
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
    public String getUnlocalizedName(ItemStack is) {
        String string;
        switch (is.func_77960_j()) {
            case 1: {
                string = "tile.appliedenergistics2.BlockCraftingStorage4k";
                break;
            }
            case 2: {
                string = "tile.appliedenergistics2.BlockCraftingStorage16k";
                break;
            }
            case 3: {
                string = "tile.appliedenergistics2.BlockCraftingStorage64k";
                break;
            }
            default: {
                string = this.getItemUnlocalizedName(is);
            }
        }
        return string;
    }
}

