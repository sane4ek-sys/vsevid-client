package com.example;

import com.example.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;

public class ExampleMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModuleManager.init();
    }
}
