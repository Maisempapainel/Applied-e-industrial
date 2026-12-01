/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.world.World
 */
package appeng.block;

import appeng.block.AEBaseBlock;
import appeng.core.features.AEFeature;
import appeng.core.features.IAEFeature;
import appeng.core.features.IFeatureHandler;
import appeng.core.features.SlabBlockFeatureHandler;
import java.util.EnumSet;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class AEBaseSlabBlock
extends BlockSlab
implements IAEFeature {
    private final IFeatureHandler features;
    private final AEBaseBlock block;
    private final int meta;
    private AEBaseSlabBlock slabs;
    private AEBaseSlabBlock doubleSlabs;
    private final String name;

    public AEBaseSlabBlock(AEBaseBlock block, int meta, EnumSet<AEFeature> features, boolean isDoubleSlab, String name) {
        super(isDoubleSlab, block.func_149688_o());
        this.block = block;
        this.meta = meta;
        this.name = name;
        this.func_149663_c("appliedenergistics2." + name);
        this.func_149711_c(block.func_149712_f(null, 0, 0, 0));
        this.func_149752_b(block.func_149638_a(null) * 5.0f / 3.0f);
        this.func_149672_a(block.field_149762_H);
        this.field_149783_u = true;
        if (!this.field_150004_a) {
            this.doubleSlabs = new AEBaseSlabBlock(block, meta, features, true, name + ".double").setSlabs(this);
        }
        this.features = !this.field_150004_a ? new SlabBlockFeatureHandler(features, this) : null;
    }

    private AEBaseSlabBlock setSlabs(AEBaseSlabBlock slabs) {
        this.slabs = slabs;
        return this;
    }

    public AEBaseSlabBlock slabs() {
        return this.slabs;
    }

    public AEBaseSlabBlock doubleSlabs() {
        return this.doubleSlabs;
    }

    @Override
    public IFeatureHandler handler() {
        return this.features;
    }

    @Override
    public void postInit() {
    }

    public IIcon func_149691_a(int dir, int meta) {
        return this.block.func_149691_a(dir, this.meta);
    }

    public String func_150002_b(int p_150002_1_) {
        return this.func_149739_a();
    }

    public void func_149651_a(IIconRegister reg) {
    }

    public Item func_149650_a(int meta, Random rand, int fortune) {
        return this.field_150004_a ? Item.func_150898_a((Block)this.slabs) : Item.func_150898_a((Block)this);
    }

    public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z) {
        AEBaseSlabBlock block = (AEBaseSlabBlock)world.func_147439_a(x, y, z);
        if (block == null) {
            return null;
        }
        if (block.field_150004_a) {
            block = this.slabs;
        }
        int meta = world.func_72805_g(x, y, z) & 7;
        return new ItemStack((Block)block, 1, meta);
    }

    public String name() {
        return this.name;
    }
}

