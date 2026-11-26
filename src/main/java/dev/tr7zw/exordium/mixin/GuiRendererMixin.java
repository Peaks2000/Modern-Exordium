package dev.tr7zw.exordium.mixin;

//? if >= 26.3 {
/*
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
*///? } else {
import java.util.List;
import org.spongepowered.asm.mixin.Shadow;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass.Draw;
//? }

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.components.BufferInstance;
import net.minecraft.client.gui.render.GuiRenderer;

@Mixin(GuiRenderer.class)
@SuppressWarnings("PMD.AvoidDuplicateLiterals")
public class GuiRendererMixin {

    //? if >= 26.3 {
    /*
    @Shadow
    @Final
    private GuiRenderState renderState;

    @Unique
    private boolean exordium$replayingHud;

    @Unique
    @SuppressWarnings("PMD.CompareObjectsWithEquals")
    private boolean exordium$ownsHudState() {
        GameRenderer gameRenderer = Minecraft.getInstance().gameRenderer;
        // Overlay renderers have their own state and must never capture or replay the main HUD.
        return gameRenderer != null && renderState == gameRenderer.gameRenderState().guiRenderState;
    }

    @WrapWithCondition(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;prepare()V"))
    private boolean exordium$prepareGui(GuiRenderer guiRenderer) {
        ExordiumModBase mod = ExordiumModBase.instance;
        exordium$replayingHud = mod != null && exordium$ownsHudState() && mod.getMainBuffer().willReplay();
        return !exordium$replayingHud;
    }

    @WrapWithCondition(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;clearUnusedOversizedItemRenderers()V"))
    private boolean exordium$evictUnusedItems(GuiRenderer guiRenderer) {
        // Cached frames do not mark items as used. Keep their renderers until the next capture.
        return !exordium$replayingHud;
    }

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;draw()V"))
    private void drawWrapper(GuiRenderer guiRenderer, Operation<Void> operation) {
        if (ExordiumModBase.instance == null || !exordium$ownsHudState()) {
            operation.call(guiRenderer);
            return;
        }

        BufferInstance buffer = ExordiumModBase.instance.getMainBuffer();
        if (buffer.renderBuffer()) {
            return;
        }
        try {
            operation.call(guiRenderer);
        } catch (RuntimeException | Error exception) {
            buffer.abortCapture();
            throw exception;
        }
        buffer.postRender();
    }

    @ModifyExpressionValue(method = "draw", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;"))
    private RenderTarget captureTarget(RenderTarget original) {
        ExordiumModBase mod = ExordiumModBase.instance;
        RenderTarget target = mod != null && exordium$ownsHudState() ? mod.getTemporaryScreenOverwrite() : null;
        return target == null ? original : target;
    }
    *///? } else {
    @Shadow
    private List<Draw> draws;

    @WrapOperation(method = "render", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;draw(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"), })
    private void drawWrapper(GuiRenderer guiRenderer, GpuBufferSlice gpuBufferSlice, final Operation<Void> operation) {
        if (!this.draws.isEmpty() && ExordiumModBase.instance != null) {
            BufferInstance buffer = ExordiumModBase.instance.getMainBuffer();
            if (!buffer.renderBuffer()) {
                operation.call(guiRenderer, gpuBufferSlice);
            }
            buffer.postRender();
        }
    }
    //? }

}
