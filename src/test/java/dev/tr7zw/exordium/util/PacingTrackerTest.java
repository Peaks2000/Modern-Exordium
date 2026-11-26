package dev.tr7zw.exordium.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PacingTrackerTest {

    @Test
    void lateFrameDoesNotShiftTheRefreshSchedule() {
        PacingTracker pacing = new PacingTracker();
        assertTrue(pacing.isDue(0));
        pacing.recordRefresh(0, 30);

        assertFalse(pacing.isDue(33_000_000));
        assertTrue(pacing.isDue(34_000_000));
        pacing.recordRefresh(34_000_000, 30);

        assertFalse(pacing.isDue(66_000_000));
        assertTrue(pacing.isDue(67_000_000));
    }

    @Test
    void missedRefreshesDoNotCauseBackToBackCaptures() {
        PacingTracker pacing = new PacingTracker();
        pacing.recordRefresh(0, 20);
        assertTrue(pacing.isDue(183_000_000));
        pacing.recordRefresh(183_000_000, 20);

        assertFalse(pacing.isDue(183_000_001));
        assertTrue(pacing.isDue(200_000_000));
    }

    @Test
    void resetMakesTheNextFrameImmediatelyEligible() {
        PacingTracker pacing = new PacingTracker();
        pacing.recordRefresh(-1_000, 30);
        assertFalse(pacing.isDue(-999));

        pacing.reset();
        assertTrue(pacing.isDue(-999));
    }
}
