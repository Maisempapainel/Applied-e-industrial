/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.StatCollector
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileSuperMEReplenisher;
import appeng.util.Platform;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockSuperMEReplenisher
extends AEBaseTileBlock {
    public BlockSuperMEReplenisher() {
        super(Material.field_151573_f);
        this.setTileEntity(TileSuperMEReplenisher.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
        this.func_149711_c(2.2f);
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileSuperMEReplenisher tile = (TileSuperMEReplenisher)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            if (Platform.isClient()) {
                return true;
            }
            Platform.openGUI(p, tile, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_SUPER_ME_REPLENISHER);
            return true;
        }
        return false;
    }

    @Override
    public IIcon func_149673_e(IBlockAccess w, int x, int y, int z, int s) {
        TileSuperMEReplenisher tile = (TileSuperMEReplenisher)this.getTileEntity(w, x, y, z);
        if (tile != null) {
            IIcon iIcon;
            switch (tile.getStatus()) {
                case 1: {
                    iIcon = ExtraBlockTextures.BlockSuperMEReplenisherDraw.getIcon();
                    break;
                }
                case -1: {
                    iIcon = ExtraBlockTextures.BlockSuperMEReplenisherExt.getIcon();
                    break;
                }
                default: {
                    iIcon = super.func_149673_e(w, x, y, z, s);
                }
            }
            return iIcon;
        }
        return super.func_149673_e(w, x, y, z, s);
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer player, List<String> lines, boolean advancedItemTooltips) {
        super.addInformation(is, player, lines, advancedItemTooltips);
        lines.addAll(Arrays.asList(StatCollector.func_74838_a((String)"gui.tooltips.appliedenergistics2.BlockSuperMEReplenisher").split("\\\\n")));
    }
}

