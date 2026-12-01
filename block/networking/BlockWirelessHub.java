/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 */
package appeng.block.networking;

import appeng.block.networking.BlockWirelessConnector;
import appeng.client.texture.WirelessTextures;
import appeng.tile.networking.TileWirelessHub;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

public class BlockWirelessHub
extends BlockWirelessConnector {
    public BlockWirelessHub() {
        this.setTileEntity(TileWirelessHub.class);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon iIcon;
        switch (metadata) {
            case 1: {
                iIcon = WirelessTextures.WirelessHubWhite.getOnIcon();
                break;
            }
            case 2: {
                iIcon = WirelessTextures.WirelessHubOrange.getOnIcon();
                break;
            }
            case 3: {
                iIcon = WirelessTextures.WirelessHubMagenta.getOnIcon();
                break;
            }
            case 4: {
                iIcon = WirelessTextures.WirelessHubLightBlue.getOnIcon();
                break;
            }
            case 5: {
                iIcon = WirelessTextures.WirelessHubYellow.getOnIcon();
                break;
            }
            case 6: {
                iIcon = WirelessTextures.WirelessHubLime.getOnIcon();
                break;
            }
            case 7: {
                iIcon = WirelessTextures.WirelessHubPink.getOnIcon();
                break;
            }
            case 8: {
                iIcon = WirelessTextures.WirelessHubGrey.getOnIcon();
                break;
            }
            case 9: {
                iIcon = WirelessTextures.WirelessHubLightGrey.getOnIcon();
                break;
            }
            case 10: {
                iIcon = WirelessTextures.WirelessHubCyan.getOnIcon();
                break;
            }
            case 11: {
                iIcon = WirelessTextures.WirelessHubPurple.getOnIcon();
                break;
            }
            case 12: {
                iIcon = WirelessTextures.WirelessHubBlue.getOnIcon();
                break;
            }
            case 13: {
                iIcon = WirelessTextures.WirelessHubBrown.getOnIcon();
                break;
            }
            case 14: {
                iIcon = WirelessTextures.WirelessHubGreen.getOnIcon();
                break;
            }
            case 15: {
                iIcon = WirelessTextures.WirelessHubRed.getOnIcon();
                break;
            }
            case 16: {
                iIcon = WirelessTextures.WirelessHubBlack.getOnIcon();
                break;
            }
            default: {
                iIcon = WirelessTextures.WirelessHubTransparent.getOnIcon();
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
            switch (((TileWirelessHub)w.func_147438_o(x, y, z)).getColor()) {
                case White: {
                    iIcon2 = WirelessTextures.WirelessHubWhite.getOffIcon();
                    break;
                }
                case Orange: {
                    iIcon2 = WirelessTextures.WirelessHubOrange.getOffIcon();
                    break;
                }
                case Magenta: {
                    iIcon2 = WirelessTextures.WirelessHubMagenta.getOffIcon();
                    break;
                }
                case LightBlue: {
                    iIcon2 = WirelessTextures.WirelessHubLightBlue.getOffIcon();
                    break;
                }
                case Yellow: {
                    iIcon2 = WirelessTextures.WirelessHubYellow.getOffIcon();
                    break;
                }
                case Lime: {
                    iIcon2 = WirelessTextures.WirelessHubLime.getOffIcon();
                    break;
                }
                case Pink: {
                    iIcon2 = WirelessTextures.WirelessHubPink.getOffIcon();
                    break;
                }
                case Gray: {
                    iIcon2 = WirelessTextures.WirelessHubGrey.getOffIcon();
                    break;
                }
                case LightGray: {
                    iIcon2 = WirelessTextures.WirelessHubLightGrey.getOffIcon();
                    break;
                }
                case Cyan: {
                    iIcon2 = WirelessTextures.WirelessHubCyan.getOffIcon();
                    break;
                }
                case Purple: {
                    iIcon2 = WirelessTextures.WirelessHubPurple.getOffIcon();
                    break;
                }
                case Blue: {
                    iIcon2 = WirelessTextures.WirelessHubBlue.getOffIcon();
                    break;
                }
                case Brown: {
                    iIcon2 = WirelessTextures.WirelessHubBrown.getOffIcon();
                    break;
                }
                case Green: {
                    iIcon2 = WirelessTextures.WirelessHubGreen.getOffIcon();
                    break;
                }
                case Red: {
                    iIcon2 = WirelessTextures.WirelessHubRed.getOffIcon();
                    break;
                }
                case Black: {
                    iIcon2 = WirelessTextures.WirelessHubBlack.getOffIcon();
                    break;
                }
                default: {
                    iIcon2 = WirelessTextures.WirelessHubTransparent.getOffIcon();
                }
            }
            return iIcon2;
        }
        switch (((TileWirelessHub)w.func_147438_o(x, y, z)).getColor()) {
            case White: {
                iIcon = WirelessTextures.WirelessHubWhite.getOnIcon();
                break;
            }
            case Orange: {
                iIcon = WirelessTextures.WirelessHubOrange.getOnIcon();
                break;
            }
            case Magenta: {
                iIcon = WirelessTextures.WirelessHubMagenta.getOnIcon();
                break;
            }
            case LightBlue: {
                iIcon = WirelessTextures.WirelessHubLightBlue.getOnIcon();
                break;
            }
            case Yellow: {
                iIcon = WirelessTextures.WirelessHubYellow.getOnIcon();
                break;
            }
            case Lime: {
                iIcon = WirelessTextures.WirelessHubLime.getOnIcon();
                break;
            }
            case Pink: {
                iIcon = WirelessTextures.WirelessHubPink.getOnIcon();
                break;
            }
            case Gray: {
                iIcon = WirelessTextures.WirelessHubGrey.getOnIcon();
                break;
            }
            case LightGray: {
                iIcon = WirelessTextures.WirelessHubLightGrey.getOnIcon();
                break;
            }
            case Cyan: {
                iIcon = WirelessTextures.WirelessHubCyan.getOnIcon();
                break;
            }
            case Purple: {
                iIcon = WirelessTextures.WirelessHubPurple.getOnIcon();
                break;
            }
            case Blue: {
                iIcon = WirelessTextures.WirelessHubBlue.getOnIcon();
                break;
            }
            case Brown: {
                iIcon = WirelessTextures.WirelessHubBrown.getOnIcon();
                break;
            }
            case Green: {
                iIcon = WirelessTextures.WirelessHubGreen.getOnIcon();
                break;
            }
            case Red: {
                iIcon = WirelessTextures.WirelessHubRed.getOnIcon();
                break;
            }
            case Black: {
                iIcon = WirelessTextures.WirelessHubBlack.getOnIcon();
                break;
            }
            default: {
                iIcon = WirelessTextures.WirelessHubTransparent.getOnIcon();
            }
        }
        return iIcon;
    }
}

