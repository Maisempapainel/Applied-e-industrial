/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package appeng.block.solids;

import appeng.api.AEApi;
import appeng.api.exceptions.MissingDefinition;
import appeng.block.solids.OreQuartz;
import appeng.client.render.effects.ChargedOreFX;
import appeng.core.AEConfig;
import appeng.core.CommonHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class OreQuartzCharged
extends OreQuartz {
    public OreQuartzCharged() {
        this.setBoostBrightnessLow(2);
        this.setBoostBrightnessHigh(5);
    }

    @Override
    @Nullable
    public Item func_149650_a(int id, Random rand, int meta) {
        Iterator iterator = AEApi.instance().definitions().materials().certusQuartzCrystalCharged().maybeItem().asSet().iterator();
        if (iterator.hasNext()) {
            Item charged = (Item)iterator.next();
            return charged;
        }
        throw new MissingDefinition("Tried to access charged certus quartz crystal, even though they are disabled");
    }

    @Override
    public int func_149692_a(int id) {
        Iterator iterator = AEApi.instance().definitions().materials().certusQuartzCrystalCharged().maybeStack(1).asSet().iterator();
        if (iterator.hasNext()) {
            ItemStack crystalStack = (ItemStack)iterator.next();
            return crystalStack.func_77960_j();
        }
        throw new MissingDefinition("Tried to access charged certus quartz crystal, even though they are disabled");
    }

    @SideOnly(value=Side.CLIENT)
    public void func_149734_b(World w, int x, int y, int z, Random r) {
        if (!AEConfig.instance.enableEffects) {
            return;
        }
        double xOff = r.nextFloat();
        double yOff = r.nextFloat();
        double zOff = r.nextFloat();
        switch (r.nextInt(6)) {
            case 0: {
                xOff = -0.01;
                break;
            }
            case 1: {
                yOff = -0.01;
                break;
            }
            case 2: {
                xOff = -0.01;
                break;
            }
            case 3: {
                zOff = -0.01;
                break;
            }
            case 4: {
                xOff = 1.01;
                break;
            }
            case 5: {
                yOff = 1.01;
                break;
            }
            case 6: {
                zOff = 1.01;
            }
        }
        if (CommonHelper.proxy.shouldAddParticles(r)) {
            ChargedOreFX fx = new ChargedOreFX(w, (double)x + xOff, (double)y + yOff, (double)z + zOff, 0.0f, 0.0f, 0.0f);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)fx);
        }
    }
}

