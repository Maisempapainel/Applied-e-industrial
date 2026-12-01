/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockStairs
 */
package appeng.block;

import appeng.core.features.AEFeature;
import appeng.core.features.IAEFeature;
import appeng.core.features.IFeatureHandler;
import appeng.core.features.StairBlockFeatureHandler;
import com.google.common.base.Optional;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;

public abstract class AEBaseStairBlock
extends BlockStairs
implements IAEFeature {
    private final IFeatureHandler features;

    protected AEBaseStairBlock(Block block, int meta, EnumSet<AEFeature> features) {
        super(block, meta);
        this.features = new StairBlockFeatureHandler(features, this, (Optional<String>)Optional.absent());
        this.func_149663_c(block.func_149739_a());
        this.func_149713_g(0);
    }

    @Override
    public IFeatureHandler handler() {
        return this.features;
    }

    @Override
    public void postInit() {
    }
}

