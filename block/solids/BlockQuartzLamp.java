/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.world.World
 */
package appeng.block.solids;

import appeng.block.solids.BlockQuartzGlass;
import appeng.client.render.effects.VibrantFX;
import appeng.core.AEConfig;
import appeng.core.CommonHelper;
import appeng.core.features.AEFeature;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public class BlockQuartzLamp
extends BlockQuartzGlass {
    public BlockQuartzLamp() {
        this.func_149715_a(1.0f);
        this.func_149658_d("BlockQuartzGlass");
        this.setFeature(EnumSet.of(AEFeature.DecorativeQuartzBlocks, AEFeature.DecorativeLights));
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149734_b(World w, int x, int y, int z, Random r) {
        if (!AEConfig.instance.enableEffects) {
            return;
        }
        if (CommonHelper.proxy.shouldAddParticles(r)) {
            double d0 = (double)(r.nextFloat() - 0.5f) * 0.96;
            double d1 = (double)(r.nextFloat() - 0.5f) * 0.96;
            double d2 = (double)(r.nextFloat() - 0.5f) * 0.96;
            VibrantFX fx = new VibrantFX(w, 0.5 + (double)x + d0, 0.5 + (double)y + d1, 0.5 + (double)z + d2, 0.0, 0.0, 0.0);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx);
        }
    }
}

