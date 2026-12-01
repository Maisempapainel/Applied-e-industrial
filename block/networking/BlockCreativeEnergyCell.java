/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.StatCollector
 */
package appeng.block.networking;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.helpers.AEGlassMaterial;
import appeng.tile.networking.TileCreativeEnergyCell;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

public class BlockCreativeEnergyCell
extends AEBaseTileBlock {
    public BlockCreativeEnergyCell() {
        super(AEGlassMaterial.INSTANCE);
        this.setTileEntity(TileCreativeEnergyCell.class);
        this.setFeature(EnumSet.of(AEFeature.Creative));
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer player, List<String> lines, boolean advancedItemTooltips) {
        super.addInformation(is, player, lines, advancedItemTooltips);
        lines.add(StatCollector.func_74838_a((String)"gui.tooltips.appliedenergistics2.BlockCreativeEnergyCell"));
    }
}

