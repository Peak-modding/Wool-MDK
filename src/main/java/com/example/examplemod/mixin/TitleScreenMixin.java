package com.example.examplemod.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.util.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {

    @Inject(method = "init()V", at = @At("HEAD"))
    private void onInit(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.session != null) {
            System.out.println("[ExampleMod] Before mutate: " + client.session.getUsername());
            client.session = new Session(
                    client.session.getUsername(),
                    client.session.getUuid(),
                    client.session.getAccessToken(),
                    "mojang"
            );
            System.out.println("[ExampleMod] After mutate: " + client.session.getUsername());
        }
    }
}