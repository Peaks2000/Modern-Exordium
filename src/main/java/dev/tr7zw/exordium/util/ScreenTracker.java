package dev.tr7zw.exordium.util;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Window;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ScreenTracker {

    @NonNull
    private final RenderTarget target;
    private double guiScale;

    public boolean hasChanged(Window window) {
        return guiScale != window.getGuiScale() || target.width != window.getWidth()
                || target.height != window.getHeight();
    }

    public void updateState(Window window) {
        int width = window.getWidth();
        int height = window.getHeight();
        if (target.width != width || target.height != height) {
            //? if >= 1.21.2 {
            target.resize(width, height);
            //? } else {
            /*
            target.resize(width, height, true);
            *///? }
        }
        guiScale = window.getGuiScale();
    }

}
