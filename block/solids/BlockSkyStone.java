/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.player.PlayerEvent$BreakSpeed
 */
package appeng.block.solids;

import appeng.api.util.IOrientable;
import appeng.api.util.IOrientableBlock;
import appeng.block.AEBaseBlock;
import appeng.core.features.AEFeature;
import appeng.core.worlddata.WorldData;
import appeng.helpers.LocationRotation;
import appeng.helpers.NullRotation;
import appeng.util.Platform;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class BlockSkyStone
extends AEBaseBlock
implements IOrientableBlock {
    private static final float BLOCK_RESISTANCE = 150.0f;
    private static final double BREAK_SPEAK_SCALAR = 0.1;
    private static final double BREAK_SPEAK_THRESHOLD = 7.0;
    @SideOnly(value=Side.CLIENT)
    private IIcon block;
    @SideOnly(value=Side.CLIENT)
    private IIcon brick;
    @SideOnly(value=Side.CLIENT)
    private IIcon smallBrick;

    public BlockSkyStone() {
        super(Material.field_151576_e);
        this.func_149711_c(50.0f);
        this.hasSubtypes = true;
        this.field_149781_w = 150.0f;
        this.setHarvestLevel("pickaxe", 3, 0);
        this.setFeature(EnumSet.of(AEFeature.Core));
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
    }

    public int func_149692_a(int meta) {
        return meta;
    }

    public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player) {
        ItemStack is = super.getPickBlock(target, world, x, y, z, player);
        is.func_77964_b(world.func_72805_g(x, y, z));
        return is;
    }

    public void func_149726_b(World w, int x, int y, int z) {
        super.func_149726_b(w, x, y, z);
        if (Platform.isServer()) {
            WorldData.instance().compassData().service().updateArea(w, x, y, z);
        }
    }

    @Override
    public boolean usesMetadata() {
        return false;
    }

    @Override
    public IOrientable getOrientable(IBlockAccess w, int x, int y, int z) {
        if (w.func_72805_g(x, y, z) == 0) {
            return new LocationRotation(w, x, y, z);
        }
        return new NullRotation();
    }

    @Override
    public String getUnlocalizedName(ItemStack is) {
        if (is.func_77960_j() == 1) {
            return this.func_149739_a() + ".Block";
        }
        if (is.func_77960_j() == 2) {
            return this.func_149739_a() + ".Brick";
        }
        if (is.func_77960_j() == 3) {
            return this.func_149739_a() + ".SmallBrick";
        }
        return this.func_149739_a();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void func_149651_a(IIconRegister ir) {
        super.func_149651_a(ir);
        this.block = ir.func_94245_a(this.func_149641_N() + ".Block");
        this.brick = ir.func_94245_a(this.func_149641_N() + ".Brick");
        this.smallBrick = ir.func_94245_a(this.func_149641_N() + ".SmallBrick");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public IIcon func_149691_a(int direction, int metadata) {
        if (metadata == 1) {
            return this.block;
        }
        if (metadata == 2) {
            return this.brick;
        }
        if (metadata == 3) {
            return this.smallBrick;
        }
        return super.func_149691_a(direction, metadata);
    }

    @Override
    public void setRenderStateByMeta(int metadata) {
        this.getRendererInstance().setTemporaryRenderIcon(this.func_149691_a(0, metadata));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
        super.getCheckedSubBlocks(item, tabs, itemStacks);
        itemStacks.add(new ItemStack(item, 1, 1));
        itemStacks.add(new ItemStack(item, 1, 2));
        itemStacks.add(new ItemStack(item, 1, 3));
    }

    public void func_149749_a(World w, int x, int y, int z, Block b, int metadata) {
        super.func_149749_a(w, x, y, z, b, metadata);
        if (Platform.isServer()) {
            WorldData.instance().compassData().service().updateArea(w, x, y, z);
        }
    }

    public class EventHandler {
        @SubscribeEvent
        public void breakFaster(PlayerEvent.BreakSpeed event) {
            if (event.block == BlockSkyStone.this && event.entityPlayer != null) {
                ItemStack is = event.entityPlayer.field_71071_by.func_70448_g();
                int level = -1;
                if (is != null && is.func_77973_b() != null) {
                    level = is.func_77973_b().getHarvestLevel(is, "pickaxe");
                }
                if (event.metadata > 0 || level >= 3 || (double)event.originalSpeed > 7.0) {
                    event.newSpeed = (float)((double)event.newSpeed / 0.1);
                }
            }
        }
    }
}

