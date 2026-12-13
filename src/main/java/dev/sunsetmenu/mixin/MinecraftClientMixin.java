package dev.sunsetmenu.mixin;

import dev.sunsetmenu.HomeScreen;
import dev.sunsetmenu.Ui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
abstract class MinecraftClientMixin {
    @Shadow public ClientWorld world;

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen sunsetmenu$replaceTitle(Screen screen) {
        if (screen == null && world != null) Ui.classic = false;
        boolean title = screen instanceof TitleScreen || (screen == null && world == null);
        return title && !Ui.classic ? new HomeScreen() : screen;
    }
}
