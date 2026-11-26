package dev.tr7zw.exordium.mixin;

//? if >= 26.3 {
/*
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.pipeline.RenderTarget;
*///? } else {
import java.util.List;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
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
public class GuiRendererMixin {

    //? if >= 26.3 {
    /*
    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;draw()V"))
    private void drawWrapper(GuiRenderer guiRenderer, Operation<Void> operation) {
        if (ExordiumModBase.instance == null) {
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
        RenderTarget target = mod == null ? null : mod.getTemporaryScreenOverwrite();
        return target == null ? original : target;
    }
    *///? } else {
    @Shadow
    private List<Draw> draws;

    @Inject(method = "prepare", at = @At("HEAD"), cancellable = true)
    private void prepare(CallbackInfo ci) {

    }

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
