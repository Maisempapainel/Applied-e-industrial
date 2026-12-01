/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.crafting;

import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockAssembler;
import appeng.core.features.AEFeature;
import appeng.core.sync.GuiBridge;
import appeng.tile.crafting.TileMolecularAssembler;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockMolecularAssembler
extends AEBaseTileBlock {
    public BlockMolecularAssembler() {
        super(Material.field_151573_f);
        this.setTileEntity(TileMolecularAssembler.class);
        this.isOpaque = false;
        this.field_149786_r = 1;
        this.setFeature(EnumSet.of(AEFeature.MolecularAssembler));
    }

    public int func_149701_w() {
        return 1;
    }

    public boolean canRenderInPass(int pass) {
        return pass == 0 || pass == 1;
    }

    @SideOnly(value=Side.CLIENT)
    public RenderBlockAssembler getRenderer() {
        return new RenderBlockAssembler();
    }

    @Override
    public boolean func_149727_a(World w, int x, int y, int z, EntityPlayer p, int side, float hitX, float hitY, float hitZ) {
        TileMolecularAssembler tg = (TileMolecularAssembler)this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tg != null && !p.func_70093_af()) {
            Platform.openGUI(p, tg, ForgeDirection.getOrientation((int)side), GuiBridge.GUI_MAC);
            return true;
        }
        return super.func_149727_a(w, x, y, z, p, side, hitX, hitY, hitZ);
    }
}

