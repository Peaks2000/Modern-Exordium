package dev.tr7zw.exordium.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.compat.CustomRenderHook;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
//? if >= 26.3 {
/*
import net.minecraft.client.gui.Hud;

@Mixin(value = Hud.class, priority = 1500)
*///? } else {
import dev.tr7zw.transition.mc.ComponentProvider;
import net.minecraft.client.gui.Gui;

@Mixin(value = Gui.class, priority = 1500)
//? }
public class GuiMixin {

    //? if >= 26.0 {

    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    //? } else {
    /*
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    *///? }
    public void render(net.minecraft.client.gui.GuiGraphicsExtractor guiGraphics,
            //? if < 26.4 {
            DeltaTracker deltaTracker,
            //? }
            CallbackInfo ci) {
        if (ExordiumModBase.instance != null && ExordiumModBase.instance.getMainBuffer().skipGuiRendering()) {
            //? if < 26.3 {
            // Keep the draw list nonempty so the renderer can replay the buffer.
            //? if >= 26.0 {
            guiGraphics.text(Minecraft.getInstance().font, ComponentProvider.literal("Missingno."), 10, 10, -1);
            //? } else {
            /*
            guiGraphics.drawString(Minecraft.getInstance().font, ComponentProvider.literal("Missingno."), 10, 10, -1);
            *///? }
            //? }
            //? if >= 26.4 {
            /*
            DeltaTracker deltaTracker = Minecraft.getInstance().getDeltaTracker();
            *///? }
            for (CustomRenderHook hook : ExordiumModBase.instance.getCustomRenderHooks()) {
                hook.render(guiGraphics, deltaTracker);
            }
            ci.cancel();
        }
    }

}
