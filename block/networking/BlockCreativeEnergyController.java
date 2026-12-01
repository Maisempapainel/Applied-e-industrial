/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.StatCollector
 */
package appeng.block.networking;

import appeng.block.networking.BlockController;
import appeng.client.texture.ExtraBlockTextures;
import appeng.tile.networking.TileCreativeEnergyController;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

public class BlockCreativeEnergyController
extends BlockController {
    public BlockCreativeEnergyController() {
        this.setTileEntity(TileCreativeEnergyController.class);
    }

    @Override
    public ExtraBlockTextures getRenderTexture(int id) {
        ExtraBlockTextures extraBlockTextures;
        switch (id) {
            case 0: {
                extraBlockTextures = ExtraBlockTextures.BlockCreativeEnergyControllerPowered;
                break;
            }
            case 1: {
                extraBlockTextures = ExtraBlockTextures.BlockCreativeEnergyControllerColumnPowered;
                break;
            }
            case 2: {
                extraBlockTextures = ExtraBlockTextures.BlockCreativeEnergyControllerColumn;
                break;
            }
            case 3: {
                extraBlockTextures = ExtraBlockTextures.BlockCreativeEnergyControllerInsideA;
                break;
            }
            case 4: {
                extraBlockTextures = ExtraBlockTextures.BlockCreativeEnergyControllerInsideB;
                break;
            }
            default: {
                throw new IllegalStateException("Unexpected value: " + id);
            }
        }
        return extraBlockTextures;
    }

    @Override
    public void addInformation(ItemStack is, EntityPlayer player, List<String> lines, boolean advancedItemTooltips) {
        super.addInformation(is, player, lines, advancedItemTooltips);
        lines.add(StatCollector.func_74838_a((String)"gui.tooltips.appliedenergistics2.BlockCreativeEnergyController"));
    }
}

