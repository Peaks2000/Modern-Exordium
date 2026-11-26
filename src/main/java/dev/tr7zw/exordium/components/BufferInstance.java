package dev.tr7zw.exordium.components;

import java.util.function.Supplier;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.util.PacingTracker;
import dev.tr7zw.exordium.versionless.config.Config;
import net.minecraft.client.Minecraft;

public final class BufferInstance {

    private enum FrameMode {
        VANILLA, CAPTURE, REPLAY
    }

    private final BufferedComponent buffer;
    private final PacingTracker pacing = new PacingTracker();
    private final Supplier<Config.ComponentSettings> settings;

    private boolean isCapturing = false;
    private FrameMode frameMode = FrameMode.VANILLA;
    private boolean frameDecided;
    private long frameTime;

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

    /** Returns true if the cached HUD was drawn. */
    public boolean renderBuffer() {
        FrameMode mode = getFrameMode();
        frameDecided = false;
        return switch (mode) {
            case VANILLA -> {
                pacing.reset();
                yield false;
            }
            case CAPTURE -> {
                buffer.captureComponent();
                isCapturing = true;
                yield false;
            }
            case REPLAY -> {
                buffer.blitToMainTarget();
                yield true;
            }
        };
    }

    public boolean skipGuiRendering() {
        frameMode = selectFrameMode();
        frameDecided = true;
        return frameMode == FrameMode.REPLAY;
    }

    public boolean willReplay() {
        return getFrameMode() == FrameMode.REPLAY;
    }

    private FrameMode getFrameMode() {
        if (!frameDecided) {
            frameMode = selectFrameMode();
            frameDecided = true;
        }
        return frameMode;
    }

    private FrameMode selectFrameMode() {
        if (!enabled()) {
            return FrameMode.VANILLA;
        }
        frameTime = System.nanoTime();
        return pacing.isDue(frameTime) || buffer.needsRefresh() ? FrameMode.CAPTURE : FrameMode.REPLAY;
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
        buffer.finishCapture();
        buffer.blitToMainTarget();
        pacing.recordRefresh(frameTime, settings.get().getMaxFps());
    }

    //? if >= 26.3 {
    /*
    public void abortCapture() {
        if (isCapturing) {
            isCapturing = false;
            buffer.finishCapture();
            pacing.reset();
        }
    }
    *///? }

}
