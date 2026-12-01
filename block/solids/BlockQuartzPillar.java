/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.world.IBlockAccess
 */
package appeng.block.solids;

import appeng.api.util.IOrientable;
import appeng.api.util.IOrientableBlock;
import appeng.block.AEBaseBlock;
import appeng.core.features.AEFeature;
import appeng.helpers.MetaRotation;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;

public class BlockQuartzPillar
extends AEBaseBlock
implements IOrientableBlock {
    public BlockQuartzPillar() {
        super(Material.field_151576_e);
        this.setFeature(EnumSet.of(AEFeature.DecorativeQuartzBlocks));
    }

    @Override
    public boolean usesMetadata() {
        return true;
    }

    @Override
    public IOrientable getOrientable(IBlockAccess w, int x, int y, int z) {
        return new MetaRotation(w, x, y, z);
    }
}

