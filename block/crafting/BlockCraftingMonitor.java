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
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.crafting;

import appeng.api.AEApi;
import appeng.block.crafting.BlockCraftingUnit;
import appeng.client.render.blocks.RenderBlockCraftingCPUMonitor;
import appeng.client.texture.ExtraBlockTextures;
import appeng.tile.crafting.TileCraftingMonitorTile;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCraftingMonitor
extends BlockCraftingUnit {
    public BlockCraftingMonitor() {
        this.setTileEntity(TileCraftingMonitorTile.class);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    protected RenderBlockCraftingCPUMonitor getRenderer() {
        return new RenderBlockCraftingCPUMonitor();
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        Iterator iterator;
        if (direction != ForgeDirection.SOUTH.ordinal() && (iterator = AEApi.instance().definitions().blocks().craftingUnit().maybeBlock().asSet().iterator()).hasNext()) {
            Block craftingUnitBlock = (Block)iterator.next();
            return craftingUnitBlock.func_149691_a(direction, metadata);
        }
        switch (metadata) {
            default: {
                iIcon = super.func_149691_a(0, 0);
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingMonitorFit_Light.getIcon();
            }
        }
        return iIcon;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
        itemStacks.add(new ItemStack((Block)this, 1, 0));
    }
}

