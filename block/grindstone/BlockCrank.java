/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.FakePlayer
 *  net.minecraftforge.common.util.ForgeDirection
 */
package appeng.block.grindstone;

import appeng.api.implementations.tiles.ICrankable;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.blocks.RenderBlockCrank;
import appeng.core.features.AEFeature;
import appeng.core.stats.Stats;
import appeng.tile.AEBaseTile;
import appeng.tile.grindstone.TileCrank;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCrank
extends AEBaseTileBlock {
    public BlockCrank() {
        super(Material.field_151575_d);
        this.setTileEntity(TileCrank.class);
        this.func_149713_g(0);
        this.setHarvestLevel("axe", 0);
        this.isOpaque = false;
        this.isFullSize = false;
        this.setFeature(EnumSet.of(AEFeature.GrindStone));
    }

    @SideOnly(value=Side.CLIENT)
    public RenderBlockCrank getRenderer() {
        return new RenderBlockCrank();
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (player instanceof FakePlayer || player == null) {
            this.dropCrank(w, x, y, z);
            return true;
        }
        Object tile = this.getTileEntity((IBlockAccess)w, x, y, z);
        if (tile instanceof TileCrank && ((TileCrank)tile).power()) {
            Stats.TurnedCranks.addToPlayer(player, 1);
        }
        return true;
    }

    private void dropCrank(World world, int x, int y, int z) {
        world.func_147480_a(x, y, z, true);
        world.func_147471_g(x, y, z);
    }

    @Override
    public void func_149689_a(World world, int x, int y, int z, EntityLivingBase placer, ItemStack itemStack) {
        Object tile = this.getTileEntity((IBlockAccess)world, x, y, z);
        if (tile != null) {
            ForgeDirection mnt = this.findCrankable(world, x, y, z);
            ForgeDirection forward = ForgeDirection.UP;
            if (mnt == ForgeDirection.UP || mnt == ForgeDirection.DOWN) {
                forward = ForgeDirection.SOUTH;
            }
            ((AEBaseTile)tile).setOrientation(forward, mnt.getOpposite());
        } else {
            this.dropCrank(world, x, y, z);
        }
    }

    @Override
    public boolean isValidOrientation(World world, int x, int y, int z, ForgeDirection forward, ForgeDirection up) {
        TileEntity te = world.func_147438_o(x, y, z);
        return !(te instanceof TileCrank) || this.isCrankable(world, x, y, z, up.getOpposite());
    }

    private ForgeDirection findCrankable(World world, int x, int y, int z) {
        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            if (!this.isCrankable(world, x, y, z, dir)) continue;
            return dir;
        }
        return ForgeDirection.UNKNOWN;
    }

    private boolean isCrankable(World world, int x, int y, int z, ForgeDirection offset) {
        TileEntity te = world.func_147438_o(x + offset.offsetX, y + offset.offsetY, z + offset.offsetZ);
        return te instanceof ICrankable && ((ICrankable)te).canCrankAttach(offset.getOpposite());
    }

    public void func_149695_a(World world, int x, int y, int z, Block block) {
        Object tile = this.getTileEntity((IBlockAccess)world, x, y, z);
        if (tile != null) {
            if (!this.isCrankable(world, x, y, z, ((AEBaseTile)tile).getUp().getOpposite())) {
                this.dropCrank(world, x, y, z);
            }
        } else {
            this.dropCrank(world, x, y, z);
        }
    }

    public boolean func_149742_c(World world, int x, int y, int z) {
        return this.findCrankable(world, x, y, z) != ForgeDirection.UNKNOWN;
    }
}

