/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RendererStorageReshuffle;
import appeng.client.texture.FlippableIcon;
import appeng.core.features.AEFeature;
import appeng.core.localization.GuiText;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileStorageReshuffle;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockStorageReshuffle
extends AEBaseTileBlock {
    public BlockStorageReshuffle() {
        super(Material.field_151573_f);
        this.setTileEntity(TileStorageReshuffle.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
        this.func_149711_c(2.2f);
    }

    @SideOnly(value=Side.CLIENT)
    protected RendererStorageReshuffle getRenderer() {
        return new RendererStorageReshuffle();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegistry) {
        FlippableIcon topIcon = new FlippableIcon(iconRegistry.func_94245_a("appliedenergistics2:BlockReshuffleTop"));
        FlippableIcon bottomIcon = new FlippableIcon(iconRegistry.func_94245_a("appliedenergistics2:BlockReshuffleBottom"));
        FlippableIcon frontIcon = new FlippableIcon(iconRegistry.func_94245_a("appliedenergistics2:BlockReshuffleFrontAll"));
        FlippableIcon backIcon = new FlippableIcon(iconRegistry.func_94245_a("appliedenergistics2:BlockReshuffleBack"));
        FlippableIcon sideIcon = new FlippableIcon(iconRegistry.func_94245_a("appliedenergistics2:BlockReshuffleSide"));
        this.field_149761_L = topIcon.getOriginal();
        this.getRendererInstance().updateIcons(bottomIcon, topIcon, backIcon, frontIcon, sideIcon, sideIcon);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void addInformation(ItemStack stack, EntityPlayer player, List<String> lines, boolean advancedItemTooltips) {
        lines.add(GuiText.ReshuffleTooltipDesc1.getLocal(EnumChatFormatting.GRAY));
        lines.add(GuiText.ReshuffleTooltipDesc2.getLocal(EnumChatFormatting.GRAY));
        lines.add(GuiText.ReshuffleTooltipDesc3.getLocal(EnumChatFormatting.GRAY));
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileStorageReshuffle tile = (TileStorageReshuffle)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            if (Platform.isClient()) {
                return true;
            }
            Platform.openGUI(p, tile, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_STORAGE_RESHUFFLE);
            return true;
        }
        return false;
    }
}

