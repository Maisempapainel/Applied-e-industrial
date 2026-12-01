/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.misc;

import appeng.api.util.AEColor;
import appeng.api.util.IOrientable;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockInterface;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.AEConfig;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.misc.TileInterface;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockInterface
extends AEBaseTileBlock {
    private static final int COLORED_TEXTURE_COUNT = 3;
    private static final String COLORED_TEXTURE_PATH = "appliedenergistics2:interface/";
    @SideOnly(value=Side.CLIENT)
    private IIcon[][] coloredTextures;

    public BlockInterface() {
        super(Material.field_151573_f);
        this.setTileEntity(TileInterface.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockInterface getRenderer() {
        return new RenderBlockInterface();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegistry) {
        super.func_149651_a(iconRegistry);
        this.coloredTextures = new IIcon[3][AEColor.VALUES.length];
        for (AEColor color : AEColor.VALID_COLORS) {
            this.coloredTextures[0][color.ordinal()] = iconRegistry.func_94245_a(this.func_149641_N().replace(":", ":interface/") + "_" + color.name());
            for (int id = 0; id < 2; ++id) {
                this.coloredTextures[id + 1][color.ordinal()] = iconRegistry.func_94245_a(COLORED_TEXTURE_PATH + this.getRenderTexture(id).getName() + "_" + color.name());
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon getRenderTexture(int id, AEColor color) {
        if (color != AEColor.Transparent && id >= -1 && id < 2) {
            return this.coloredTextures[id + 1][color.ordinal()];
        }
        return id < 0 ? this.func_149691_a(0, 0) : this.getRenderTexture(id).getIcon();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149673_e(IBlockAccess world, int x, int y, int z, int side) {
        TileInterface tile = (TileInterface)this.getTileEntity(world, x, y, z);
        if (!(tile == null || tile.getForward() != ForgeDirection.UNKNOWN || tile.getColor() == AEColor.Transparent || AEConfig.instance.highlightWhenSomethingStuckInInterface && tile.isStuck())) {
            return this.getRenderTexture(-1, tile.getColor());
        }
        return super.func_149673_e(world, x, y, z, side);
    }

    private ExtraBlockTextures getRenderTexture(int id) {
        ExtraBlockTextures extraBlockTextures;
        switch (id) {
            case 0: {
                extraBlockTextures = ExtraBlockTextures.BlockInterfaceAlternate;
                break;
            }
            case 1: {
                extraBlockTextures = ExtraBlockTextures.BlockInterfaceAlternateArrow;
                break;
            }
            default: {
                throw new IllegalStateException("Unexpected value: " + id);
            }
        }
        return extraBlockTextures;
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        TileInterface tg = (TileInterface)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_INTERFACE);
            }
            return true;
        }
        return false;
    }

    public void func_149695_a(World worldIn, int x, int y, int z, Block neighbor) {
        TileInterface tile = (TileInterface)this.getTileEntity((IBlockAccess)worldIn, x, y, z);
        if (tile != null) {
            tile.getInterfaceDuality().updateRedstoneState();
        }
    }

    @Override
    protected boolean hasCustomRotation() {
        return true;
    }

    @Override
    protected void customRotateBlock(IOrientable rotatable, ForgeDirection axis) {
        if (rotatable instanceof TileInterface) {
            ((TileInterface)rotatable).setSide(axis);
        }
    }
}

