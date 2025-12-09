package com.devmaster.delta_stuff.misc;

import com.devmaster.delta_stuff.util.RegistryHandler;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DeltaStuff.MOD_ID)
public class DeltaStuff {
    public static final String MOD_ID = "delta_stuff";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(MOD_ID);

    public DeltaStuff() {

        // Get mod event bus
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Initialize and register all items and blocks
        RegistryHandler.init(modEventBus);

        // Hook into the common setup phase
        modEventBus.addListener(this::onCommonSetup);

    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        // Common Setup Code can go here

    }
}
