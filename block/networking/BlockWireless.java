/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.StatCollector
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.networking;

import appeng.api.AEApi;
import appeng.api.features.INetworkEncodable;
import appeng.api.features.IWirelessTermHandler;
import appeng.api.networking.security.PlayerSource;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockWireless;
import appeng.core.features.AEFeature;
import appeng.core.localization.PlayerMessages;
import appeng.core.sync.GuiBridge;
import appeng.helpers.AEGlassMaterial;
import appeng.helpers.ICustomCollision;
import appeng.tile.networking.TileWireless;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockWireless
extends AEBaseTileBlock
implements ICustomCollision {
    public BlockWireless() {
        super(AEGlassMaterial.INSTANCE);
        this.setTileEntity(TileWireless.class);
        this.func_149713_g(0);
        this.isFullSize = false;
        this.isOpaque = false;
        this.setFeature(EnumSet.of(AEFeature.Core, AEFeature.WirelessAccessTerminal));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockWireless getRenderer() {
        return new RenderBlockWireless();
    }

    @Override
    public boolean func_149727_a(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (Platform.isServer() && !p.func_70093_af()) {
            TileWireless tg = (TileWireless)this.getTileEntity((IBlockAccess)w, x, y, z);
            if (tg != null && Platform.canAccess(tg.getProxy(), new PlayerSource(p, tg))) {
                ItemStack term = p.func_70694_bm();
                INetworkEncodable networkEncodable = null;
                if (term != null) {
                    IWirelessTermHandler wTermHandler;
                    if (term.func_77973_b() instanceof INetworkEncodable) {
                        networkEncodable = (INetworkEncodable)term.func_77973_b();
                    }
                    if ((wTermHandler = AEApi.instance().registries().wireless().getWirelessTerminalHandler(term)) != null) {
                        networkEncodable = wTermHandler;
                    }
                }
                if (networkEncodable != null) {
                    networkEncodable.setEncryptionKey(term, String.valueOf(tg.getLocatableSerial()), "");
                    p.func_145747_a(PlayerMessages.DeviceSuccessLinked.toChat());
                } else {
                    Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_WIRELESS);
                }
            }
            return true;
        }
        return super.func_149727_a(w, x, y, z, p, side, hitX, hitY, hitZ);
    }

    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(World w, int x, int y, int z, Entity e, boolean isVisual) {
        TileWireless tile = (TileWireless)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            ForgeDirection forward = tile.getForward();
            double minX = 0.0;
            double minY = 0.0;
            double minZ = 0.0;
            double maxX = 1.0;
            double maxY = 1.0;
            double maxZ = 1.0;
            switch (forward) {
                case DOWN: {
                    minX = 0.1875;
                    minZ = 0.1875;
                    maxX = 0.8125;
                    maxZ = 0.8125;
                    maxY = 1.0;
                    minY = 0.3125;
                    break;
                }
                case EAST: {
                    minY = 0.1875;
                    minZ = 0.1875;
                    maxY = 0.8125;
                    maxZ = 0.8125;
                    maxX = 0.6875;
                    minX = 0.0;
                    break;
                }
                case NORTH: {
                    minX = 0.1875;
                    minY = 0.1875;
                    maxX = 0.8125;
                    maxY = 0.8125;
                    maxZ = 1.0;
                    minZ = 0.3125;
                    break;
                }
                case SOUTH: {
                    minX = 0.1875;
                    minY = 0.1875;
                    maxX = 0.8125;
                    maxY = 0.8125;
                    maxZ = 0.6875;
                    minZ = 0.0;
                    break;
                }
                case UP: {
                    minX = 0.1875;
                    minZ = 0.1875;
                    maxX = 0.8125;
                    maxZ = 0.8125;
                    maxY = 0.6875;
                    minY = 0.0;
                    break;
                }
                case WEST: {
                    minY = 0.1875;
                    minZ = 0.1875;
                    maxY = 0.8125;
                    maxZ = 0.8125;
                    maxX = 1.0;
                    minX = 0.3125;
                    break;
                }
            }
            return Collections.singletonList(AxisAlignedBB.func_72330_a((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ));
        }
        return Collections.singletonList(AxisAlignedBB.func_72330_a((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0));
    }

    @Override
    public void addCollidingBlockToList(World w, int x, int y, int z, AxisAlignedBB bb, List<AxisAlignedBB> out, Entity e) {
        TileWireless tile = (TileWireless)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile != null) {
            ForgeDirection forward = tile.getForward();
            double minX = 0.0;
            double minY = 0.0;
            double minZ = 0.0;
            double maxX = 1.0;
            double maxY = 1.0;
            double maxZ = 1.0;
            switch (forward) {
                case DOWN: {
                    minX = 0.1875;
                    minZ = 0.1875;
                    maxX = 0.8125;
                    maxZ = 0.8125;
                    maxY = 1.0;
                    minY = 0.3125;
                    break;
                }
                case EAST: {
                    minY = 0.1875;
                    minZ = 0.1875;
                    maxY = 0.8125;
                    maxZ = 0.8125;
                    maxX = 0.6875;
                    minX = 0.0;
                    break;
                }
                case NORTH: {
                    minX = 0.1875;
                    minY = 0.1875;
                    maxX = 0.8125;
                    maxY = 0.8125;
                    maxZ = 1.0;
                    minZ = 0.3125;
                    break;
                }
                case SOUTH: {
                    minX = 0.1875;
                    minY = 0.1875;
                    maxX = 0.8125;
                    maxY = 0.8125;
                    maxZ = 0.6875;
                    minZ = 0.0;
                    break;
                }
                case UP: {
                    minX = 0.1875;
                    minZ = 0.1875;
                    maxX = 0.8125;
                    maxZ = 0.8125;
                    maxY = 0.6875;
                    minY = 0.0;
                    break;
                }
                case WEST: {
                    minY = 0.1875;
                    minZ = 0.1875;
                    maxY = 0.8125;
                    maxZ = 0.8125;
                    maxX = 1.0;
                    minX = 0.3125;
                    break;
                }
            }
            out.add(AxisAlignedBB.func_72330_a((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ));
        } else {
            out.add(AxisAlignedBB.func_72330_a((double)0.0, (double)0.0, (double)0.0, (double)1.0, (double)1.0, (double)1.0));
        }
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer player, List<String> lines, boolean advancedItemTooltips) {
        super.addInformation(is, player, lines, advancedItemTooltips);
        lines.add(StatCollector.func_74838_a((String)"tile.appliedenergistics2.BlockWireless.desc"));
    }
}

