/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 */
package appeng.block.spatial;

import appeng.block.AEBaseBlock;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.BaseBlockRender;
import appeng.client.render.blocks.RenderSpatialNetworkRelay;
import appeng.core.features.AEFeature;
import appeng.tile.AEBaseTile;
import appeng.tile.spatial.TileSpatialNetworkRelay;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.material.Material;

public class BlockSpatialNetworkRelay
extends AEBaseTileBlock {
    public BlockSpatialNetworkRelay() {
        super(Material.field_151573_f);
        this.setTileEntity(TileSpatialNetworkRelay.class);
        this.setFeature(EnumSet.of(AEFeature.SpatialIO));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    protected BaseBlockRender<? extends AEBaseBlock, ? extends AEBaseTile> getRenderer() {
        return new RenderSpatialNetworkRelay();
    }
}

