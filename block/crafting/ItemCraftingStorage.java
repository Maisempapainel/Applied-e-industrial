/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.item.ItemStack
 */
package appeng.block.crafting;

import appeng.api.AEApi;
import appeng.block.AEBaseItemBlock;
import appeng.core.AEConfig;
import appeng.core.features.AEFeature;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

public class ItemCraftingStorage
extends AEBaseItemBlock {
    public ItemCraftingStorage(Block id) {
        super(id);
    }

    public ItemStack getContainerItem(ItemStack itemStack) {
        Iterator iterator = AEApi.instance().definitions().blocks().craftingUnit().maybeStack(1).asSet().iterator();
        if (iterator.hasNext()) {
            ItemStack stack = (ItemStack)iterator.next();
            return stack;
        }
        return null;
    }

    public boolean hasContainerItem(ItemStack stack) {
        return AEConfig.instance.isFeatureEnabled(AEFeature.EnableDisassemblyCrafting);
    }
}

