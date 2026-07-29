package mekanism_large_gauge_dropper;

import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import mekanism.common.registries.MekanismCreativeTabs;
import mekanism_large_gauge_dropper.item.LargeGaugeDropperItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MekanismLargeGaugeDropper.MODID)
public class MekanismLargeGaugeDropper {
    public static final String MODID = "mekanism_large_gauge_dropper";

    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MODID);

    public static final ItemRegistryObject<LargeGaugeDropperItem> LARGE_GAUGE_DROPPER = ITEMS
            .register("large_gauge_dropper", LargeGaugeDropperItem::new);

    @SuppressWarnings("removal")
    public MekanismLargeGaugeDropper() {
        FMLJavaModLoadingContext context = FMLJavaModLoadingContext.get();
        IEventBus modEventBus = context.getModEventBus();
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addToCreativeTab);
    }

    private void addToCreativeTab(BuildCreativeModeTabContentsEvent event){
        if (event.getTab() == MekanismCreativeTabs.MEKANISM.get()) {
            event.accept(LARGE_GAUGE_DROPPER.get());
        }
    }
}
