/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 */
package appeng.block.solids;

import appeng.block.AEDecorativeBlock;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import net.minecraft.block.material.Material;

public class BlockQuartzChiseled
extends AEDecorativeBlock {
    public BlockQuartzChiseled() {
        super(Material.field_151576_e);
        this.setFeature(EnumSet.of(AEFeature.DecorativeQuartzBlocks));
    }
}

