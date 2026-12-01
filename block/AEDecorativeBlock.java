/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.IBlockAccess
 */
package appeng.block;

import appeng.block.AEBaseBlock;
import net.minecraft.block.material.Material;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

public class AEDecorativeBlock
extends AEBaseBlock {
    public AEDecorativeBlock(Material mat) {
        super(mat);
    }

    @Override
    public int func_149645_b() {
        return 0;
    }

    @Override
    public IIcon func_149673_e(IBlockAccess w, int x, int y, int z, int s) {
        return super.unmappedGetIcon(w, x, y, z, s);
    }
}

