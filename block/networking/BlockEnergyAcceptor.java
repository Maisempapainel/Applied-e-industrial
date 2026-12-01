/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 */
package appeng.block.networking;

import appeng.block.AEBaseTileBlock;
import appeng.core.features.AEFeature;
import appeng.tile.networking.TileEnergyAcceptor;
import java.util.EnumSet;
import net.minecraft.block.material.Material;

public class BlockEnergyAcceptor
extends AEBaseTileBlock {
    public BlockEnergyAcceptor() {
        super(Material.field_151573_f);
        this.setTileEntity(TileEnergyAcceptor.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
    }
}

