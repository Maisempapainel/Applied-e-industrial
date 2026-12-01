/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 */
package appeng.block.crafting;

import appeng.block.crafting.BlockCraftingUnit;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

public class BlockAdvancedCraftingUnit
extends BlockCraftingUnit {
    public BlockAdvancedCraftingUnit() {
        this.setFeature(EnumSet.of(AEFeature.XtremeCraftingCPU));
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata) {
            default: {
                iIcon = super.func_149691_a(0, 0);
                break;
            }
            case 8: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator64xFit.getIcon();
                break;
            }
            case 1: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator256x.getIcon();
                break;
            }
            case 9: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator256xFit.getIcon();
                break;
            }
            case 2: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator1024x.getIcon();
                break;
            }
            case 10: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator1024xFit.getIcon();
                break;
            }
            case 3: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator4096x.getIcon();
                break;
            }
            case 11: {
                iIcon = ExtraBlockTextures.BlockCraftingAccelerator4096xFit.getIcon();
            }
        }
        return iIcon;
    }

    @Override
    public String getUnlocalizedName(ItemStack is) {
        if (is.func_77960_j() == 0) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator64x";
        }
        if (is.func_77960_j() == 1) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator256x";
        }
        if (is.func_77960_j() == 2) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator1024x";
        }
        if (is.func_77960_j() == 3) {
            return "tile.appliedenergistics2.BlockCraftingAccelerator4096x";
        }
        return this.getItemUnlocalizedName(is);
    }

    public String func_149641_N() {
        return "appliedenergistics2:BlockCraftingAccelerator64x";
    }
}

