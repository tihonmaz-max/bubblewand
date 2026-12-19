package com.example.bubblewand.client;

import com.example.bubblewand.BubbleWandMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;

public class BubbleWandClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance()
                .register(BubbleWandMod.SOAP_BUBBLE, SoapBubbleParticle.Factory::new);
    }
}
