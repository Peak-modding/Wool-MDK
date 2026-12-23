package com.example.examplemod;

import net.fabricmc.api.ModInitializer;

public class ExampleMod implements ModInitializer {

    public static final String MOD_ID = "examplemod";

    @Override
    public void onInitialize() {
        System.out.println("Initializing " + MOD_ID);
    }
}