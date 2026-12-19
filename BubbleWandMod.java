package com.example.bubblewand;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BubbleWandMod implements ModInitializer {
    public static final String MOD_ID = "bubblewand";

    public static final SimpleParticleType SOAP_BUBBLE = FabricParticleTypes.simple();

    public static final Item BUBBLE_WAND = new BubbleWandItem(new Item.Settings().maxCount(1));

    @Override
    public void onInitialize() {
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MOD_ID, "soap_bubble"), SOAP_BUBBLE);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "bubble_wand"), BUBBLE_WAND);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> entries.add(BUBBLE_WAND));
    }
}
