/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package appeng.block.networking;

import appeng.api.util.AEColor;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockController;
import appeng.client.texture.ControllerLightTexture;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.features.AEFeature;
import appeng.core.settings.ControllerAnimation;
import appeng.tile.networking.TileController;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockController
extends AEBaseTileBlock {
    private static final int COLORED_TEXTURE_COUNT = 4;
    private static final String COLORED_TEXTURE_PATH = "appliedenergistics2:controller/";
    @SideOnly(value=Side.CLIENT)
    private IIcon[][] coloredTextures;
    @SideOnly(value=Side.CLIENT)
    private IIcon[][][] lightTextures;

    public BlockController() {
        super(Material.field_151573_f);
        this.setTileEntity(TileController.class);
        this.func_149711_c(6.0f);
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    public void func_149695_a(World w, int x, int y, int z, Block neighborBlock) {
        TileController tc = (TileController)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tc != null) {
            tc.onNeighborChange(false);
        }
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderBlockController getRenderer() {
        return new RenderBlockController();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister iconRegistry) {
        super.func_149651_a(iconRegistry);
        this.coloredTextures = new IIcon[4][AEColor.VALUES.length];
        this.lightTextures = new IIcon[ControllerAnimation.values().length][2][AEColor.VALUES.length];
        TextureMap map = (TextureMap)iconRegistry;
        for (ControllerAnimation animation : ControllerAnimation.values()) {
            if (animation.usesOriginalTexture()) continue;
            for (AEColor color : AEColor.VALUES) {
                for (int id = 0; id < 2; ++id) {
                    String source = id == 0 ? "BlockControllerLights" : "BlockControllerColumnLights";
                    ControllerLightTexture lights = new ControllerLightTexture(source, color, animation);
                    map.setTextureEntry(lights.func_94215_i(), (TextureAtlasSprite)lights);
                    this.lightTextures[animation.ordinal()][id][color.ordinal()] = map.getTextureExtry(lights.func_94215_i());
                }
            }
        }
        for (AEColor color : AEColor.VALID_COLORS) {
            this.coloredTextures[0][color.ordinal()] = iconRegistry.func_94245_a(this.func_149641_N().replace(":", ":controller/") + "_" + color.name());
            for (int id = 0; id < 3; ++id) {
                this.coloredTextures[id + 1][color.ordinal()] = iconRegistry.func_94245_a(COLORED_TEXTURE_PATH + this.getRenderTexture(id).getName() + "_" + color.name());
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon getLightTexture(int id, AEColor color, ControllerAnimation animation) {
        return this.lightTextures[animation.ordinal()][id][color.ordinal()];
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon getRenderTexture(int id, AEColor color) {
        if (color != AEColor.Transparent && id >= -1 && id < 3) {
            return this.coloredTextures[id + 1][color.ordinal()];
        }
        return id < 0 ? null : this.getRenderTexture(id).getIcon();
    }

    public ExtraBlockTextures getRenderTexture(int id) {
        ExtraBlockTextures extraBlockTextures;
        switch (id) {
            case 0: {
                extraBlockTextures = ExtraBlockTextures.BlockControllerPowered;
                break;
            }
            case 1: {
                extraBlockTextures = ExtraBlockTextures.BlockControllerColumnPowered;
                break;
            }
            case 2: {
                extraBlockTextures = ExtraBlockTextures.BlockControllerColumn;
                break;
            }
            case 3: {
                extraBlockTextures = ExtraBlockTextures.BlockControllerInsideA;
                break;
            }
            case 4: {
                extraBlockTextures = ExtraBlockTextures.BlockControllerInsideB;
                break;
            }
            default: {
                throw new IllegalStateException("Unexpected value: " + id);
            }
        }
        return extraBlockTextures;
    }
}

