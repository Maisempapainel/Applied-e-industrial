/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.IIcon
 */
package appeng.block.networking;

import appeng.api.config.PowerMultiplier;
import appeng.block.networking.BlockEnergyCell;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import appeng.tile.networking.TileDenseEnergyCell;
import java.util.EnumSet;
import net.minecraft.util.IIcon;

public class BlockDenseEnergyCell
extends BlockEnergyCell {
    public BlockDenseEnergyCell() {
        this.setTileEntity(TileDenseEnergyCell.class);
        this.setFeature(EnumSet.of(AEFeature.DenseEnergyCells));
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata) {
            case 0: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell0.getIcon();
                break;
            }
            case 1: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell1.getIcon();
                break;
            }
            case 2: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell2.getIcon();
                break;
            }
            case 3: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell3.getIcon();
                break;
            }
            case 4: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell4.getIcon();
                break;
            }
            case 5: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell5.getIcon();
                break;
            }
            case 6: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell6.getIcon();
                break;
            }
            case 7: {
                iIcon = ExtraBlockTextures.MEDenseEnergyCell7.getIcon();
                break;
            }
            default: {
                iIcon = super.func_149691_a(direction, metadata);
            }
        }
        return iIcon;
    }

    @Override
    public double getMaxPower() {
        return 1600000.0 * PowerMultiplier.CONFIG.multiplier;
    }
}

