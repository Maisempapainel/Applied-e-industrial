/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 */
package appeng.block.crafting;

import appeng.block.crafting.BlockCraftingStorage;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import appeng.tile.crafting.TileCraftingStorageTile;
import java.util.EnumSet;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

public class BlockAdvancedCraftingStorage
extends BlockCraftingStorage {
    public BlockAdvancedCraftingStorage() {
        this.setTileEntity(TileCraftingStorageTile.class);
        this.setFeature(EnumSet.of(AEFeature.XtremeCraftingCPU));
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
                iIcon = ExtraBlockTextures.BlockCraftingStorage1024k.getIcon();
                break;
            }
            case 2: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage4096k.getIcon();
                break;
            }
            case 3: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage16384k.getIcon();
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage256kFit.getIcon();
                break;
            }
            case 9: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage1024kFit.getIcon();
                break;
            }
            case 10: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage4096kFit.getIcon();
                break;
            }
            case 11: {
                iIcon = ExtraBlockTextures.BlockCraftingStorage16384kFit.getIcon();
            }
        }
        return iIcon;
    }

    @Override
    public String getUnlocalizedName(ItemStack is) {
        String string;
        switch (is.func_77960_j()) {
            case 0: {
                string = "tile.appliedenergistics2.BlockCraftingStorage256k";
                break;
            }
            case 1: {
                string = "tile.appliedenergistics2.BlockCraftingStorage1024k";
                break;
            }
            case 2: {
                string = "tile.appliedenergistics2.BlockCraftingStorage4096k";
                break;
            }
            case 3: {
                string = "tile.appliedenergistics2.BlockCraftingStorage16384k";
                break;
            }
            default: {
                string = this.getItemUnlocalizedName(is);
            }
        }
        return string;
    }

    public String func_149641_N() {
        return "appliedenergistics2:BlockCraftingStorage256k";
    }
}

