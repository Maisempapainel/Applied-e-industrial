/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.networking;

import appeng.api.util.AEColor;
import appeng.api.util.IOrientable;
import appeng.block.AEBaseTileBlock;
import appeng.client.texture.WirelessTextures;
import appeng.core.features.AEFeature;
import appeng.helpers.NullRotation;
import appeng.tile.networking.TileWirelessBase;
import appeng.tile.networking.TileWirelessConnector;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockWirelessConnector
extends AEBaseTileBlock {
    public BlockWirelessConnector() {
        super(Material.field_151573_f);
        this.hasSubtypes = true;
        this.setTileEntity(TileWirelessConnector.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
        this.func_149711_c(1.0f);
    }

    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        TileWirelessBase twc;
        ItemStack is = new ItemStack((Block)this);
        TileEntity tileEntity = world.func_147438_o(x, y, z);
        if (tileEntity instanceof TileWirelessBase && (twc = (TileWirelessBase)tileEntity).getColor() != AEColor.Transparent) {
            is.func_77964_b(twc.getColor().ordinal() + 1);
        }
        ArrayList<ItemStack> arr = new ArrayList<ItemStack>();
        arr.add(is);
        return arr;
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer p, List<String> lines, boolean advancedItemTooltips) {
        if (is.func_77960_j() == 0) {
            lines.add(AEColor.Transparent.toString());
        } else {
            lines.add(AEColor.VALUES[is.func_77960_j() - 1].toString());
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
        for (int i = 0; i < AEColor.VALUES.length; ++i) {
            itemStacks.add(new ItemStack((Block)this, 1, i));
        }
    }

    public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player) {
        TileWirelessBase twc;
        AEColor color;
        ItemStack is = new ItemStack((Block)this);
        TileEntity tileEntity = world.func_147438_o(x, y, z);
        if (tileEntity instanceof TileWirelessBase && (color = (twc = (TileWirelessBase)tileEntity).getColor()) != AEColor.Transparent) {
            is.func_77964_b(color.ordinal() + 1);
        }
        return is;
    }

    @Override
    public void func_149689_a(World w, int x, int y, int z, EntityLivingBase player, ItemStack is) {
        TileEntity tileEntity;
        int damage = is.func_77960_j();
        if (damage > 0 && (tileEntity = w.func_147438_o(x, y, z)) instanceof TileWirelessBase) {
            TileWirelessBase twc = (TileWirelessBase)tileEntity;
            twc.recolourBlock(ForgeDirection.UNKNOWN, AEColor.VALUES[damage - 1], (EntityPlayer)player);
            w.func_72921_c(x, y, z, 0, 3);
        }
        super.func_149689_a(w, x, y, z, player, is);
    }

    @Override
    public void func_149749_a(World w, int x, int y, int z, Block a, int b) {
        TileEntity tileEntity = w.func_147438_o(x, y, z);
        if (tileEntity instanceof TileWirelessBase) {
            TileWirelessBase twc = (TileWirelessBase)tileEntity;
            twc.unlinkAll();
        }
        super.func_149749_a(w, x, y, z, a, b);
    }

    @Override
    public IOrientable getOrientable(IBlockAccess w, int x, int y, int z) {
        return new NullRotation();
    }

    @Override
    public void setRenderStateByMeta(int metadata) {
        this.getRendererInstance().setTemporaryRenderIcon(this.func_149691_a(0, metadata));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata) {
            case 1: {
                iIcon = WirelessTextures.WirelessConnectorWhite.getOnIcon();
                break;
            }
            case 2: {
                iIcon = WirelessTextures.WirelessConnectorOrange.getOnIcon();
                break;
            }
            case 3: {
                iIcon = WirelessTextures.WirelessConnectorMagenta.getOnIcon();
                break;
            }
            case 4: {
                iIcon = WirelessTextures.WirelessConnectorLightBlue.getOnIcon();
                break;
            }
            case 5: {
                iIcon = WirelessTextures.WirelessConnectorYellow.getOnIcon();
                break;
            }
            case 6: {
                iIcon = WirelessTextures.WirelessConnectorLime.getOnIcon();
                break;
            }
            case 7: {
                iIcon = WirelessTextures.WirelessConnectorPink.getOnIcon();
                break;
            }
            case 8: {
                iIcon = WirelessTextures.WirelessConnectorGrey.getOnIcon();
                break;
            }
            case 9: {
                iIcon = WirelessTextures.WirelessConnectorLightGrey.getOnIcon();
                break;
            }
            case 10: {
                iIcon = WirelessTextures.WirelessConnectorCyan.getOnIcon();
                break;
            }
            case 11: {
                iIcon = WirelessTextures.WirelessConnectorPurple.getOnIcon();
                break;
            }
            case 12: {
                iIcon = WirelessTextures.WirelessConnectorBlue.getOnIcon();
                break;
            }
            case 13: {
                iIcon = WirelessTextures.WirelessConnectorBrown.getOnIcon();
                break;
            }
            case 14: {
                iIcon = WirelessTextures.WirelessConnectorGreen.getOnIcon();
                break;
            }
            case 15: {
                iIcon = WirelessTextures.WirelessConnectorRed.getOnIcon();
                break;
            }
            case 16: {
                iIcon = WirelessTextures.WirelessConnectorBlack.getOnIcon();
                break;
            }
            default: {
                iIcon = WirelessTextures.WirelessConnectorTransparent.getOnIcon();
            }
        }
        return iIcon;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149673_e(IBlockAccess w, int x, int y, int z, int s) {
        IIcon iIcon;
        if (w.func_72805_g(x, y, z) == 0) {
            IIcon iIcon2;
            switch (((TileWirelessConnector)Objects.requireNonNull(this.getTileEntity(w, x, y, z))).getColor()) {
                case White: {
                    iIcon2 = WirelessTextures.WirelessConnectorWhite.getOffIcon();
                    break;
                }
                case Orange: {
                    iIcon2 = WirelessTextures.WirelessConnectorOrange.getOffIcon();
                    break;
                }
                case Magenta: {
                    iIcon2 = WirelessTextures.WirelessConnectorMagenta.getOffIcon();
                    break;
                }
                case LightBlue: {
                    iIcon2 = WirelessTextures.WirelessConnectorLightBlue.getOffIcon();
                    break;
                }
                case Yellow: {
                    iIcon2 = WirelessTextures.WirelessConnectorYellow.getOffIcon();
                    break;
                }
                case Lime: {
                    iIcon2 = WirelessTextures.WirelessConnectorLime.getOffIcon();
                    break;
                }
                case Pink: {
                    iIcon2 = WirelessTextures.WirelessConnectorPink.getOffIcon();
                    break;
                }
                case Gray: {
                    iIcon2 = WirelessTextures.WirelessConnectorGrey.getOffIcon();
                    break;
                }
                case LightGray: {
                    iIcon2 = WirelessTextures.WirelessConnectorLightGrey.getOffIcon();
                    break;
                }
                case Cyan: {
                    iIcon2 = WirelessTextures.WirelessConnectorCyan.getOffIcon();
                    break;
                }
                case Purple: {
                    iIcon2 = WirelessTextures.WirelessConnectorPurple.getOffIcon();
                    break;
                }
                case Blue: {
                    iIcon2 = WirelessTextures.WirelessConnectorBlue.getOffIcon();
                    break;
                }
                case Brown: {
                    iIcon2 = WirelessTextures.WirelessConnectorBrown.getOffIcon();
                    break;
                }
                case Green: {
                    iIcon2 = WirelessTextures.WirelessConnectorGreen.getOffIcon();
                    break;
                }
                case Red: {
                    iIcon2 = WirelessTextures.WirelessConnectorRed.getOffIcon();
                    break;
                }
                case Black: {
                    iIcon2 = WirelessTextures.WirelessConnectorBlack.getOffIcon();
                    break;
                }
                default: {
                    iIcon2 = WirelessTextures.WirelessConnectorTransparent.getOffIcon();
                }
            }
            return iIcon2;
        }
        switch (((TileWirelessConnector)w.func_147438_o(x, y, z)).getColor()) {
            case White: {
                iIcon = WirelessTextures.WirelessConnectorWhite.getOnIcon();
                break;
            }
            case Orange: {
                iIcon = WirelessTextures.WirelessConnectorOrange.getOnIcon();
                break;
            }
            case Magenta: {
                iIcon = WirelessTextures.WirelessConnectorMagenta.getOnIcon();
                break;
            }
            case LightBlue: {
                iIcon = WirelessTextures.WirelessConnectorLightBlue.getOnIcon();
                break;
            }
            case Yellow: {
                iIcon = WirelessTextures.WirelessConnectorYellow.getOnIcon();
                break;
            }
            case Lime: {
                iIcon = WirelessTextures.WirelessConnectorLime.getOnIcon();
                break;
            }
            case Pink: {
                iIcon = WirelessTextures.WirelessConnectorPink.getOnIcon();
                break;
            }
            case Gray: {
                iIcon = WirelessTextures.WirelessConnectorGrey.getOnIcon();
                break;
            }
            case LightGray: {
                iIcon = WirelessTextures.WirelessConnectorLightGrey.getOnIcon();
                break;
            }
            case Cyan: {
                iIcon = WirelessTextures.WirelessConnectorCyan.getOnIcon();
                break;
            }
            case Purple: {
                iIcon = WirelessTextures.WirelessConnectorPurple.getOnIcon();
                break;
            }
            case Blue: {
                iIcon = WirelessTextures.WirelessConnectorBlue.getOnIcon();
                break;
            }
            case Brown: {
                iIcon = WirelessTextures.WirelessConnectorBrown.getOnIcon();
                break;
            }
            case Green: {
                iIcon = WirelessTextures.WirelessConnectorGreen.getOnIcon();
                break;
            }
            case Red: {
                iIcon = WirelessTextures.WirelessConnectorRed.getOnIcon();
                break;
            }
            case Black: {
                iIcon = WirelessTextures.WirelessConnectorBlack.getOnIcon();
                break;
            }
            default: {
                iIcon = WirelessTextures.WirelessConnectorTransparent.getOnIcon();
            }
        }
        return iIcon;
    }
}

