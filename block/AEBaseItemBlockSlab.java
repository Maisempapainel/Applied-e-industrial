/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.item.ItemSlab
 */
package appeng.block;

import appeng.block.AEBaseSlabBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.item.ItemSlab;

public class AEBaseItemBlockSlab
extends ItemSlab {
    public AEBaseItemBlockSlab(Block block, AEBaseSlabBlock singleSlab, AEBaseSlabBlock doubleSlab, Boolean isDoubleSlab) {
        super(block, (BlockSlab)singleSlab, (BlockSlab)doubleSlab, isDoubleSlab.booleanValue());
    }
}

