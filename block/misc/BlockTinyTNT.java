/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.EntityRegistry
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDispenser
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.IIcon
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.World
 */
package appeng.block.misc;

import appeng.block.AEBaseBlock;
import appeng.client.render.blocks.RenderTinyTNT;
import appeng.client.texture.FullIcon;
import appeng.core.AppEng;
import appeng.core.features.AEFeature;
import appeng.entity.EntityIds;
import appeng.entity.EntityTinyTNTPrimed;
import appeng.helpers.ICustomCollision;
import appeng.hooks.DispenserBehaviorTinyTNT;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class BlockTinyTNT
extends AEBaseBlock
implements ICustomCollision {
    public BlockTinyTNT() {
        super(Material.field_151590_u);
        this.func_149713_g(1);
        this.func_149676_a(0.25f, 0.0f, 0.25f, 0.75f, 0.5f, 0.75f);
        this.isOpaque = false;
        this.isFullSize = false;
        this.func_149672_a(field_149779_h);
        this.func_149711_c(0.0f);
        this.setFeature(EnumSet.of(AEFeature.TinyTNT));
        EntityRegistry.registerModEntity(EntityTinyTNTPrimed.class, (String)"EntityTinyTNTPrimed", (int)EntityIds.get(EntityTinyTNTPrimed.class), (Object)AppEng.instance(), (int)16, (int)4, (boolean)true);
    }

    @SideOnly(value=Side.CLIENT)
    protected RenderTinyTNT getRenderer() {
        return new RenderTinyTNT();
    }

    @Override
    public void postInit() {
        super.postInit();
        BlockDispenser.field_149943_a.func_82595_a((Object)Item.func_150898_a((Block)this), (Object)new DispenserBehaviorTinyTNT());
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        return new FullIcon(Blocks.field_150335_W.func_149691_a(direction, metadata));
    }

    public boolean func_149727_a(World w, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        if (player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() == Items.field_151033_d) {
            this.startFuse(w, x, y, z, (EntityLivingBase)player);
            w.func_147468_f(x, y, z);
            player.func_71045_bC().func_77972_a(1, (EntityLivingBase)player);
            return true;
        }
        return super.func_149727_a(w, x, y, z, player, side, hitX, hitY, hitZ);
    }

    @Override
    public void func_149651_a(IIconRegister iconRegistry) {
    }

    public void func_149726_b(World w, int x, int y, int z) {
        super.func_149726_b(w, x, y, z);
        if (w.func_72864_z(x, y, z)) {
            this.startFuse(w, x, y, z, null);
            w.func_147468_f(x, y, z);
        }
    }

    public void func_149695_a(World w, int x, int y, int z, Block id) {
        if (w.func_72864_z(x, y, z)) {
            this.startFuse(w, x, y, z, null);
            w.func_147468_f(x, y, z);
        }
    }

    public void func_149723_a(World w, int x, int y, int z, Explosion exp) {
        if (!w.field_72995_K) {
            EntityTinyTNTPrimed primedTinyTNTEntity = new EntityTinyTNTPrimed(w, (float)x + 0.5f, (float)y + 0.5f, (float)z + 0.5f, exp.func_94613_c());
            primedTinyTNTEntity.field_70516_a = w.field_73012_v.nextInt(primedTinyTNTEntity.field_70516_a / 4) + primedTinyTNTEntity.field_70516_a / 8;
            w.func_72838_d((Entity)primedTinyTNTEntity);
        }
    }

    public void func_149670_a(World w, int x, int y, int z, Entity entity) {
        if (entity instanceof EntityArrow) {
            EntityArrow entityarrow = (EntityArrow)entity;
            if (!w.field_72995_K && entityarrow.func_70027_ad()) {
                this.startFuse(w, x, y, z, entityarrow.field_70250_c instanceof EntityLivingBase ? (EntityLivingBase)entityarrow.field_70250_c : null);
                w.func_147468_f(x, y, z);
            }
        }
    }

    public boolean func_149659_a(Explosion exp) {
        return false;
    }

    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(World w, int x, int y, int z, Entity e, boolean isVisual) {
        return Collections.singletonList(AxisAlignedBB.func_72330_a((double)0.25, (double)0.0, (double)0.25, (double)0.75, (double)0.5, (double)0.75));
    }

    @Override
    public void addCollidingBlockToList(World w, int x, int y, int z, AxisAlignedBB bb, List<AxisAlignedBB> out, Entity e) {
        out.add(AxisAlignedBB.func_72330_a((double)0.25, (double)0.0, (double)0.25, (double)0.75, (double)0.5, (double)0.75));
    }

    public void startFuse(World w, int x, int y, int z, EntityLivingBase igniter) {
        if (!w.field_72995_K) {
            EntityTinyTNTPrimed primedTinyTNTEntity = new EntityTinyTNTPrimed(w, (float)x + 0.5f, (float)y + 0.5f, (float)z + 0.5f, igniter);
            w.func_72838_d((Entity)primedTinyTNTEntity);
            w.func_72956_a((Entity)primedTinyTNTEntity, "game.tnt.primed", 1.0f, 1.0f);
        }
    }
}

