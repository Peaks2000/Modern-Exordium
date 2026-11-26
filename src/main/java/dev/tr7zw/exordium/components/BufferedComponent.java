package dev.tr7zw.exordium.components;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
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

    //? if >= 26.3 {
    /*
    private final RenderTarget guiTarget = new TextureTarget("BufferedComponent", 100, 100, GpuFormat.RGBA8_UNORM,
            GpuFormat.D32_FLOAT);
    *///? } else {
    private final RenderTarget guiTarget = new TextureTarget("BufferedComponent", 100, 100, true);
    //? }
    private final ScreenTracker screenTracker = new ScreenTracker(guiTarget);

    public void captureComponent() {
        if (needsResize()) {
            screenTracker.updateState();
        }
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

    public boolean needsResize() {
        return screenTracker.hasChanged();
    }

    public void blitToMainTarget() {
        //? if >= 26.3 {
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
