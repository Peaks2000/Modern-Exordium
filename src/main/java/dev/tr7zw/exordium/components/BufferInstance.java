package dev.tr7zw.exordium.components;

import java.util.function.Supplier;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.util.PacingTracker;
import dev.tr7zw.exordium.versionless.config.Config;
import net.minecraft.client.Minecraft;

public final class BufferInstance {

    private final BufferedComponent buffer;
    private final PacingTracker pacing = new PacingTracker();
    private final Supplier<Config.ComponentSettings> settings;

    private boolean isCapturing = false;

    public BufferInstance(Supplier<Config.ComponentSettings> settings) {
        this.buffer = new BufferedComponent();
        this.settings = settings;
    }

    public boolean enabled() {
        //? if >= 26.3 {
        /*
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.level != null && minecraft.gui.screen() == null && minecraft.gui.overlay() == null
                && !minecraft.gui.hud.isHidden() && settings.get().isEnabled() && ExordiumModBase.instance.isInitialized();
        *///? } else {
        return Minecraft.getInstance().screen == null && settings.get().isEnabled()
                && ExordiumModBase.instance.isInitialized();
        //? }
    }

    /**
     * Tries to render the buffer. Returns false if the buffer was not rendered and
     * the normal render logic should be used.
     * 
     * @return
     */
    public boolean renderBuffer() {
        if (!enabled()) {
            //? if >= 26.3 {
            /*
            pacing.setCooldown(0);
            pacing.clearFlag();
            *///? }
            return false;
        }
        //? if >= 26.3 {
        /*
        boolean updateFrame = buffer.needsResize() || pacing.isCooldownOver();
        *///? } else {
        boolean updateFrame = pacing.isCooldownOver();
        //? }

        pacing.clearFlag();
        if (updateFrame) {
            // start capturing
            isCapturing = true;
            buffer.captureComponent();
            return false;
        }
        // we just render this buffered component
        buffer.blitToMainTarget();
        return true;
    }

    public boolean skipGuiRendering() {
        //? if >= 26.3 {
        /*
        return enabled() && !buffer.needsResize() && !pacing.isCooldownOver();
        *///? } else {
        return enabled() && !pacing.isCooldownOver();
        //? }
    }

    /**
     * This method should be called after the render logic, no matter if the buffer
     * or normal render logic was used.
     * 
     */
    public void postRender() {
        if (!isCapturing) {
            // we were not capturing, so nothing to do
            return;
        }
        isCapturing = false;
        pacing.setCooldown(System.currentTimeMillis() + (1000 / settings.get().getMaxFps()));
        buffer.finishCapture();
        buffer.blitToMainTarget();
    }

    //? if >= 26.3 {
    /*
    public void abortCapture() {
        if (isCapturing) {
            isCapturing = false;
            buffer.finishCapture();
            pacing.setCooldown(0);
        }
    }
    *///? }

}
