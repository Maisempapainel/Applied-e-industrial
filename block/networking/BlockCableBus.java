/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.client.particle.EffectRenderer
 *  net.minecraft.client.particle.EntityDiggingFX
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.ForgeDirection
 *  powercrystals.minefactoryreloaded.api.rednet.connectivity.IRedNetConnection
 *  powercrystals.minefactoryreloaded.api.rednet.connectivity.RedNetConnectionType
 */
package appeng.block.networking;

import appeng.api.parts.IPart;
import appeng.api.parts.IPartHost;
import appeng.api.parts.PartItemStack;
import appeng.api.parts.SelectedPart;
import appeng.api.util.AEColor;
import appeng.block.AEBaseTileBlock;
import appeng.client.render.BusRenderHelper;
import appeng.client.render.blocks.RendererCableBus;
import appeng.client.texture.ExtraBlockTextures;
import appeng.core.AEConfig;
import appeng.core.Api;
import appeng.core.CommonHelper;
import appeng.core.features.AECableBusFeatureHandler;
import appeng.core.features.AEFeature;
import appeng.helpers.AEGlassMaterial;
import appeng.integration.IntegrationRegistry;
import appeng.integration.IntegrationType;
import appeng.integration.abstraction.IFMP;
import appeng.parts.CableBusContainer;
import appeng.parts.ICableBusContainer;
import appeng.parts.NullCableBusContainer;
import appeng.tile.AEBaseTile;
import appeng.tile.networking.TileCableBus;
import appeng.tile.networking.TileCableBusTESR;
import appeng.transformer.annotations.Integration;
import appeng.util.Platform;
import com.google.common.base.Optional;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import powercrystals.minefactoryreloaded.api.rednet.connectivity.IRedNetConnection;
import powercrystals.minefactoryreloaded.api.rednet.connectivity.RedNetConnectionType;

@Integration.Interface(iface="powercrystals.minefactoryreloaded.api.rednet.connectivity.IRedNetConnection", iname=IntegrationType.MFR)
public class BlockCableBus
extends AEBaseTileBlock
implements IRedNetConnection {
    private static final ForgeDirection[] FORGE_DIRECTIONS = ForgeDirection.values();
    private static final ICableBusContainer NULL_CABLE_BUS = new NullCableBusContainer();
    private static Class<? extends TileEntity> noTesrTile;
    private static Class<? extends TileEntity> tesrTile;
    private static final boolean ImmibisMicroblocks_TransformableBlockMarker = true;
    private int myColorMultiplier = 0xFFFFFF;

    public BlockCableBus() {
        super(AEGlassMaterial.INSTANCE);
        this.func_149713_g(0);
        this.isOpaque = false;
        this.isFullSize = false;
        this.setTileEntity(TileCableBus.class);
        this.setFeature(EnumSet.of(AEFeature.Core));
    }

    public void func_149734_b(World world, int x, int y, int z, Random r) {
        this.cb((IBlockAccess)world, x, y, z).randomDisplayTick(world, x, y, z, r);
    }

    public void func_149695_a(World w, int x, int y, int z, Block meh) {
        this.cb((IBlockAccess)w, x, y, z).onNeighborChanged();
    }

    public Item func_149650_a(int i, Random r, int k) {
        return null;
    }

    public int func_149701_w() {
        if (AEConfig.instance.isFeatureEnabled(AEFeature.AlphaPass)) {
            return 1;
        }
        return 0;
    }

    public int func_149720_d(IBlockAccess world, int x, int y, int z) {
        return this.myColorMultiplier;
    }

    public int func_149709_b(IBlockAccess w, int x, int y, int z, int side) {
        return this.cb(w, x, y, z).isProvidingWeakPower(ForgeDirection.getOrientation((int)side).getOpposite());
    }

    public boolean func_149744_f() {
        return true;
    }

    public void func_149670_a(World w, int x, int y, int z, Entity e) {
        this.cb((IBlockAccess)w, x, y, z).onEntityCollision(e);
    }

    public int func_149748_c(IBlockAccess w, int x, int y, int z, int side) {
        return this.cb(w, x, y, z).isProvidingStrongPower(ForgeDirection.getOrientation((int)side).getOpposite());
    }

    public int getLightValue(IBlockAccess world, int x, int y, int z) {
        Block block = world.func_147439_a(x, y, z);
        if (block != null && block != this) {
            return block.getLightValue(world, x, y, z);
        }
        if (block == null) {
            return 0;
        }
        return this.cb(world, x, y, z).getLightValue();
    }

    public boolean isLadder(IBlockAccess world, int x, int y, int z, EntityLivingBase entity) {
        return this.cb(world, x, y, z).isLadder(entity);
    }

    public boolean isSideSolid(IBlockAccess w, int x, int y, int z, ForgeDirection side) {
        return this.cb(w, x, y, z).isSolidOnSide(side);
    }

    public boolean isReplaceable(IBlockAccess world, int x, int y, int z) {
        return this.cb(world, x, y, z).isEmpty();
    }

    public boolean removedByPlayer(World world, EntityPlayer player, int x, int y, int z) {
        Object tile;
        if (player.field_71075_bZ.field_75098_d && (tile = this.getTileEntity((IBlockAccess)world, x, y, z)) != null) {
            ((AEBaseTile)tile).disableDrops();
        }
        return super.removedByPlayer(world, player, x, y, z);
    }

    public boolean canConnectRedstone(IBlockAccess w, int x, int y, int z, int side) {
        boolean bl;
        switch (side) {
            case -1: 
            case 4: {
                bl = this.cb(w, x, y, z).canConnectRedstone(EnumSet.of(ForgeDirection.UP, ForgeDirection.DOWN));
                break;
            }
            case 0: {
                bl = this.cb(w, x, y, z).canConnectRedstone(EnumSet.of(ForgeDirection.NORTH));
                break;
            }
            case 1: {
                bl = this.cb(w, x, y, z).canConnectRedstone(EnumSet.of(ForgeDirection.EAST));
                break;
            }
            case 2: {
                bl = this.cb(w, x, y, z).canConnectRedstone(EnumSet.of(ForgeDirection.SOUTH));
                break;
            }
            case 3: {
                bl = this.cb(w, x, y, z).canConnectRedstone(EnumSet.of(ForgeDirection.WEST));
                break;
            }
            default: {
                bl = false;
            }
        }
        return bl;
    }

    public boolean canRenderInPass(int pass) {
        BusRenderHelper.instances.get().setPass(pass);
        if (AEConfig.instance.isFeatureEnabled(AEFeature.AlphaPass)) {
            return true;
        }
        return pass == 0;
    }

    public ItemStack getPickBlock(MovingObjectPosition target, World world, int x, int y, int z, EntityPlayer player) {
        Vec3 v3 = target.field_72307_f.func_72441_c((double)(-x), (double)(-y), (double)(-z));
        SelectedPart sp = this.cb((IBlockAccess)world, x, y, z).selectPart(v3);
        if (sp.part != null) {
            return sp.part.getItemStack(PartItemStack.Pick);
        }
        if (sp.facade != null) {
            return sp.facade.getItemStack();
        }
        return null;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean addHitEffects(World world, MovingObjectPosition target, EffectRenderer effectRenderer) {
        ICableBusContainer object = this.cb((IBlockAccess)world, target.field_72311_b, target.field_72312_c, target.field_72309_d);
        if (object instanceof IPartHost) {
            IPartHost host = (IPartHost)((Object)object);
            for (ForgeDirection side : FORGE_DIRECTIONS) {
                IPart p = host.getPart(side);
                IIcon ico = this.getIcon(p);
                if (ico == null) continue;
                int b0 = Platform.getRandomInt() % 2 == 0 ? 1 : 0;
                for (int i1 = 0; i1 < b0; ++i1) {
                    for (int j1 = 0; j1 < b0; ++j1) {
                        for (int k1 = 0; k1 < b0; ++k1) {
                            double d0 = (double)target.field_72311_b + ((double)i1 + 0.5) / (double)b0;
                            double d1 = (double)target.field_72312_c + ((double)j1 + 0.5) / (double)b0;
                            double d2 = (double)target.field_72309_d + ((double)k1 + 0.5) / (double)b0;
                            double dd0 = target.field_72307_f.field_72450_a;
                            double dd1 = target.field_72307_f.field_72448_b;
                            double dd2 = target.field_72307_f.field_72449_c;
                            EntityDiggingFX fx = new EntityDiggingFX(world, dd0, dd1, dd2, d0 - (double)target.field_72311_b - 0.5, d1 - (double)target.field_72312_c - 0.5, d2 - (double)target.field_72309_d - 0.5, (Block)this, 0).func_70596_a(target.field_72311_b, target.field_72312_c, target.field_72309_d);
                            fx.func_110125_a(ico);
                            effectRenderer.func_78873_a((EntityFX)fx);
                        }
                    }
                }
            }
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean addDestroyEffects(World world, int x, int y, int z, int meta, EffectRenderer effectRenderer) {
        ICableBusContainer object = this.cb((IBlockAccess)world, x, y, z);
        if (object instanceof IPartHost) {
            IPartHost host = (IPartHost)((Object)object);
            for (ForgeDirection side : FORGE_DIRECTIONS) {
                IPart p = host.getPart(side);
                IIcon ico = this.getIcon(p);
                if (ico == null) continue;
                int b0 = 3;
                for (int i1 = 0; i1 < 3; ++i1) {
                    for (int j1 = 0; j1 < 3; ++j1) {
                        for (int k1 = 0; k1 < 3; ++k1) {
                            double d0 = (double)x + ((double)i1 + 0.5) / 3.0;
                            double d1 = (double)y + ((double)j1 + 0.5) / 3.0;
                            double d2 = (double)z + ((double)k1 + 0.5) / 3.0;
                            EntityDiggingFX fx = new EntityDiggingFX(world, d0, d1, d2, d0 - (double)x - 0.5, d1 - (double)y - 0.5, d2 - (double)z - 0.5, (Block)this, meta).func_70596_a(x, y, z);
                            fx.func_110125_a(ico);
                            effectRenderer.func_78873_a((EntityFX)fx);
                        }
                    }
                }
            }
        }
        return true;
    }

    public void onNeighborChange(IBlockAccess w, int x, int y, int z, int tileX, int tileY, int tileZ) {
        if (Platform.isServer()) {
            this.cb(w, x, y, z).onNeighborChanged();
        }
    }

    private IIcon getIcon(IPart p) {
        if (p == null) {
            return null;
        }
        try {
            IIcon ico = p.getBreakingTexture();
            if (ico != null) {
                return ico;
            }
        }
        catch (Throwable ico) {
            // empty catch block
        }
        ItemStack is = p.getItemStack(PartItemStack.Network);
        if (is == null || is.func_77973_b() == null) {
            return null;
        }
        return is.func_77973_b().getIcon(is, 0);
    }

    private ICableBusContainer cb(IBlockAccess w, int x, int y, int z) {
        TileEntity te = w.func_147438_o(x, y, z);
        CableBusContainer out = null;
        if (te instanceof TileCableBus) {
            out = ((TileCableBus)te).getCableBus();
        } else if (IntegrationRegistry.INSTANCE.isEnabled(IntegrationType.FMP)) {
            out = ((IFMP)IntegrationRegistry.INSTANCE.getInstance(IntegrationType.FMP)).getCableContainer(te);
        }
        return out == null ? NULL_CABLE_BUS : out;
    }

    @SideOnly(value=Side.CLIENT)
    protected RendererCableBus getRenderer() {
        return new RendererCableBus();
    }

    @Override
    public IIcon func_149673_e(IBlockAccess w, int x, int y, int z, int s) {
        return this.func_149691_a(s, 0);
    }

    @Override
    public IIcon func_149691_a(int direction, int metadata) {
        IIcon i = super.func_149691_a(direction, metadata);
        if (i != null) {
            return i;
        }
        return ExtraBlockTextures.BlockQuartzGlassB.getIcon();
    }

    @Override
    public boolean onActivated(World w, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        return this.cb((IBlockAccess)w, x, y, z).activate(player, Vec3.func_72443_a((double)hitX, (double)hitY, (double)hitZ));
    }

    @Override
    public void func_149651_a(IIconRegister iconRegistry) {
    }

    @Override
    public boolean recolourBlock(World world, int x, int y, int z, ForgeDirection side, int colour) {
        return this.recolourBlock(world, x, y, z, side, colour, null);
    }

    public boolean recolourBlock(World world, int x, int y, int z, ForgeDirection side, int colour, EntityPlayer who) {
        try {
            return this.cb((IBlockAccess)world, x, y, z).recolourBlock(side, AEColor.fromOrdinal(colour), who);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void getCheckedSubBlocks(Item item, CreativeTabs tabs, List<ItemStack> itemStacks) {
    }

    @Override
    public <T extends AEBaseTile> T getTileEntity(IBlockAccess w, int x, int y, int z) {
        TileEntity te = w.func_147438_o(x, y, z);
        if (noTesrTile.isInstance(te)) {
            return (T)((AEBaseTile)te);
        }
        if (tesrTile != null && tesrTile.isInstance(te)) {
            return (T)((AEBaseTile)te);
        }
        return null;
    }

    @Override
    protected void setFeature(EnumSet<AEFeature> f) {
        AECableBusFeatureHandler featureHandler = new AECableBusFeatureHandler(f, this, (Optional<String>)this.featureSubName);
        this.setHandler(featureHandler);
    }

    public void setupTile() {
        noTesrTile = Api.INSTANCE.partHelper().getCombinedInstance(TileCableBus.class.getName());
        this.setTileEntity(noTesrTile);
        GameRegistry.registerTileEntity(noTesrTile, (String)"BlockCableBus");
        if (Platform.isClient()) {
            tesrTile = Api.INSTANCE.partHelper().getCombinedInstance(TileCableBusTESR.class.getName());
            GameRegistry.registerTileEntity(tesrTile, (String)"ClientOnly_TESR_CableBus");
            CommonHelper.proxy.bindTileEntitySpecialRenderer(tesrTile, this);
        }
    }

    @Integration.Method(iname=IntegrationType.MFR)
    public RedNetConnectionType getConnectionType(World world, int x, int y, int z, ForgeDirection side) {
        return this.cb((IBlockAccess)world, x, y, z).canConnectRedstone(EnumSet.allOf(ForgeDirection.class)) ? RedNetConnectionType.CableSingle : RedNetConnectionType.None;
    }

    public void setRenderColor(int color) {
        this.myColorMultiplier = color;
    }

    public static Class<? extends TileEntity> getTesrTile() {
        return tesrTile;
    }

    public static Class<? extends TileEntity> getNoTesrTile() {
        return noTesrTile;
    }
}

