package com.bloxarsenal;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BloxArsenal implements ModInitializer {
    public static final String MOD_ID = "bloxarsenal";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item HOMEMADE_SIGHT = Registry.register(
        BuiltInRegistries.ITEM,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "homemade_sight"),
        new Item(new Item.Properties().stacksTo(16))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
            .register(entries -> entries.accept(HOMEMADE_SIGHT));
        LOGGER.info("Blox Arsenal loaded. Homemade sight registered.");
    }
}
