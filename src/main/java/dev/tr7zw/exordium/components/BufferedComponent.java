package dev.tr7zw.exordium.components;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;

//? if >= 26.3 {
/*
import com.mojang.renderpearl.api.GpuFormat;
import net.minecraft.client.gui.render.GuiRenderer;
*///? }

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.util.ScreenTracker;
import net.minecraft.client.Minecraft;

public class BufferedComponent {

    private RenderTarget guiTarget;
    private ScreenTracker screenTracker;

    @SuppressWarnings("PMD.CloseResource")
    public void captureComponent() {
        Window window = Minecraft.getInstance().getWindow();
        if (guiTarget == null) {
            //? if >= 26.3 {
            /*
            guiTarget = new TextureTarget("BufferedComponent", window.getWidth(), window.getHeight(),
                    GpuFormat.RGBA8_UNORM, GpuFormat.D32_FLOAT);
            *///? } else {
            guiTarget = new TextureTarget("BufferedComponent", window.getWidth(), window.getHeight(), true);
            //? }
            screenTracker = new ScreenTracker(guiTarget);
        }
        screenTracker.updateState(window);
        //? if >= 26.3 {
        /*
        RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(guiTarget.getColorTexture(),
                GuiRenderer.CLEAR_COLOR, guiTarget.getDepthTexture(), 0.0);
        *///? } else {
        RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(guiTarget.getColorTexture(), 0,
                guiTarget.getDepthTexture(), 1.0);
        //? }
        ExordiumModBase.instance.setTemporaryScreenOverwrite(guiTarget);
    }

    public boolean needsRefresh() {
        return screenTracker == null || screenTracker.hasChanged(Minecraft.getInstance().getWindow());
    }

    public void blitToMainTarget() {
        //? if >= 26.4 {
        /*
        RenderTarget mainTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        guiTarget.blitAndBlendToTexture(mainTarget.getColorTextureView());
        *///? } else if >= 26.3 {
        /*
        RenderTarget mainTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        guiTarget.blitAndBlendToTexture(mainTarget.getColorTextureView(), null);
        *///? } else {
        guiTarget.blitAndBlendToTexture(Minecraft.getInstance().getMainRenderTarget().getColorTextureView());
        //? }
    }

    public void finishCapture() {
        ExordiumModBase.instance.setTemporaryScreenOverwrite(null);
    }

}
