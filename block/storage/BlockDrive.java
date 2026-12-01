/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Loader
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  gregtech.api.GregTechAPI
 *  gregtech.api.util.GTUtility
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.StatCollector
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.storage;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderDrive;
import appeng.core.features.AEFeature;
import appeng.core.localization.PlayerMessages;
import appeng.core.sync.GuiBridge;
import appeng.integration.IntegrationRegistry;
import appeng.integration.IntegrationType;
import appeng.tile.storage.TileDrive;
import appeng.util.Platform;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.GregTechAPI;
import gregtech.api.util.GTUtility;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockDrive
extends AEBaseTileBlock {
    public BlockDrive() {
        super(Material.field_151573_f);
        this.setTileEntity(TileDrive.class);
        this.setFeature(EnumSet.of(AEFeature.StorageCells, AEFeature.MEDrive));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderDrive getRenderer() {
        return new RenderDrive();
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileDrive tg = (TileDrive)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                if (Loader.isModLoaded((String)"dreamcraft") && IntegrationRegistry.INSTANCE.isEnabled(IntegrationType.GT) && GTUtility.isStackInList((ItemStack)p.func_70694_bm(), (Collection)GregTechAPI.sWireCutterList)) {
                    if (tg.toggleItemStorageCellLocking()) {
                        p.func_145747_a(PlayerMessages.DriveLockingToggled.toChat());
                    }
                    return true;
                }
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_DRIVE);
            }
            return true;
        }
        return false;
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer player, List<String> tooltip, boolean advancedItemTooltips) {
        super.addInformation(is, player, tooltip, advancedItemTooltips);
        tooltip.addAll(Arrays.asList(StatCollector.func_74838_a((String)"gui.tooltips.appliedenergistics2.BlockDriveWarning").split("\\\\n")));
    }
}

