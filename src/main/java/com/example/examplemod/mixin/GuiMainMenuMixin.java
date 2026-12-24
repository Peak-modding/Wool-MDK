package com.example.examplemod.mixin;

import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.util.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiMainMenu.class)
public class GuiMainMenuMixin {

    @Inject(method = "initGui()V", at = @At("HEAD"))
    private void onInitGui(CallbackInfo ci) {
        GuiMainMenu self = (GuiMainMenu) (Object) this;
        if (self.mc != null && self.mc.session != null) {
            System.out.println("[ExampleMod] Before mutate: " + self.mc.session.getUsername());
            self.mc.session = new Session(
                    self.mc.session.getUsername(),
                    self.mc.session.getPlayerID(),
                    self.mc.session.getToken(),
                    "mojang"
            );
            System.out.println("[ExampleMod] After mutate: " + self.mc.session.getUsername());
        }
    }
}