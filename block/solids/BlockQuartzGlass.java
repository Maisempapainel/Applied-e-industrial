/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.world.IBlockAccess
 */
package appeng.block.solids;

import appeng.block.AEBaseBlock;
import appeng.client.render.blocks.RenderQuartzGlass;
import appeng.core.features.AEFeature;
import appeng.helpers.AEGlassMaterial;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;

public class BlockQuartzGlass
extends AEBaseBlock {
    public BlockQuartzGlass() {
        super(Material.field_151592_s);
        this.func_149713_g(0);
        this.isOpaque = false;
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    @SideOnly(value=Side.CLIENT)
    public RenderQuartzGlass getRenderer() {
        return new RenderQuartzGlass();
    }

    public boolean func_149646_a(IBlockAccess w, int x, int y, int z, int side) {
        Material mat = w.func_147439_a(x, y, z).func_149688_o();
        if ((mat == Material.field_151592_s || mat == AEGlassMaterial.INSTANCE) && w.func_147439_a(x, y, z).func_149645_b() == this.func_149645_b()) {
            return false;
        }
        return super.func_149646_a(w, x, y, z, side);
    }
}

