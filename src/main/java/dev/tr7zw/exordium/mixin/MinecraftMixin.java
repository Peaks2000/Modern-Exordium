package dev.tr7zw.exordium.mixin;

import dev.tr7zw.transition.mc.*;
import net.minecraft.client.gui.screens.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.*;

//? if >= 26.3 {
/*
import net.minecraft.client.gui.Gui;
*///? } else {
import com.mojang.blaze3d.pipeline.RenderTarget;
//? }

import dev.tr7zw.exordium.ExordiumModBase;
import net.minecraft.client.Minecraft;

/**
 * While rendering the hud/screen, other mods might also use custom render
 * targets. This Mixin ensures that they switch back to the buffer from this mod
 * instead of the vanilla screen.
 * 
 * @author tr7zw
 *
 */
//? if >= 26.3 {
/*
@Mixin(Gui.class)
*///? } else {
@Mixin(Minecraft.class)
//? }
public class MinecraftMixin {

    @Unique
    private boolean naggedThisSession = false;

    //? if < 26.3 {
    @Inject(method = "getMainRenderTarget", at = @At("HEAD"), cancellable = true)
    public void getMainRenderTarget(CallbackInfoReturnable<RenderTarget> ci) {
        if (ExordiumModBase.instance == null) {
            return; // Mod not initialized yet, so no temporary screen overwrite
        }
        RenderTarget target = ExordiumModBase.instance.getTemporaryScreenOverwrite();
        if (target != null) {
            ci.setReturnValue(target);
            ci.cancel();
        }
    }

    //? }

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    public void setScreen(Screen screen, CallbackInfo ci) {
        if (!naggedThisSession && ExordiumModBase.instance != null
                && !ExordiumModBase.instance.config.iKnowThisIsNotAnActivelyDevelopedMod && screen instanceof TitleScreen) {
            // Only nag once per session
            naggedThisSession = true;
            ConfirmScreen warning = new ConfirmScreen(b -> {
                if (b) {
                    ExordiumModBase.instance.config.iKnowThisIsNotAnActivelyDevelopedMod = true;
                    ExordiumModBase.instance.writeConfig();
                }
                //? if >= 26.3 {
                /*
                Minecraft.getInstance().gui.setScreen(screen);
                *///? } else {
                Minecraft.getInstance().setScreen(screen);
                //? }
            }, ComponentProvider.translatable("text.exordium.warning"),
                    ComponentProvider.translatable("text.exordium.warning_desc"));
            //? if >= 26.3 {
            /*
            Minecraft.getInstance().gui.setScreen(warning);
            *///? } else {
            Minecraft.getInstance().setScreen(warning);
            //? }
            ci.cancel();
        }
    }

}
