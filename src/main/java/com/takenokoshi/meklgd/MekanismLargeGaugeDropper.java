package com.takenokoshi.meklgd;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mekanism.api.chemical.attribute.ChemicalAttributeValidator;
import mekanism.api.functions.ConstantPredicates;
import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.attachments.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.attachments.containers.chemical.ComponentBackedChemicalTank;
import mekanism.common.attachments.containers.chemical.merged.MergedTankCreator;
import mekanism.common.attachments.containers.fluid.ComponentBackedFluidTank;
import mekanism.common.attachments.containers.fluid.FluidTanksBuilder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.item.ItemGaugeDropper;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import mekanism.common.registries.MekanismCreativeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MekanismLargeGaugeDropper.MODID)
public class MekanismLargeGaugeDropper {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "mekanism_large_gauge_dropper";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final MergedTankCreator MERGED_TANK_CREATOR = new MergedTankCreator(
            (type, attachedTo, containerIndex) -> new ComponentBackedChemicalTank(attachedTo, containerIndex,
                    ConstantPredicates.alwaysTrueBi(), ConstantPredicates.alwaysTrueBi(),
                    ConstantPredicates.alwaysTrue(),
                    () -> Long.MAX_VALUE, () -> Long.MAX_VALUE, ChemicalAttributeValidator.ALWAYS_ALLOW),
            (type, attachedTo, containerIndex) -> new ComponentBackedFluidTank(attachedTo, containerIndex,
                    ConstantPredicates.alwaysTrueBi(), ConstantPredicates.alwaysTrueBi(),
                    ConstantPredicates.alwaysTrue(),
                    () -> 0x7fffffff, () -> 0x7fffffff));

    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MODID);

    @SuppressWarnings("unchecked")
    public static final ItemRegistryObject<?> GAUGE_DROPPER = ITEMS
            .registerItem("large_gauge_dropper", p -> new ItemGaugeDropper(p) {
                @Override
                public boolean isFoil(ItemStack stack) {
                    return true;
                }
            })
            .addAttachedContainerCapabilities(ContainerType.CHEMICAL,
                    () -> ChemicalTanksBuilder.builder().addTank(MERGED_TANK_CREATOR).build(),
                    MekanismConfig.gear)
            .addAttachedContainerCapabilities(ContainerType.FLUID,
                    () -> FluidTanksBuilder.builder().addTank(MERGED_TANK_CREATOR).build(),
                    MekanismConfig.gear);

    // The constructor for the mod class is the first code that is run when your mod
    // is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and
    // pass them in automatically.
    public MekanismLargeGaugeDropper(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addToCreativeTab);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM MekLGD SETUP");
    }

    private void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == MekanismCreativeTabs.MEKANISM.get()) {
            event.accept(GAUGE_DROPPER);
        }
    }
}
