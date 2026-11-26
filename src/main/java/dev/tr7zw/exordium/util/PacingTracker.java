package dev.tr7zw.exordium.util;

public final class PacingTracker {

    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    private long refreshInterval;
    private long nextRefresh;

    public boolean isDue(long now) {
        return refreshInterval == 0 || now - nextRefresh >= 0;
    }

    public void recordRefresh(long now, int maxFps) {
        long interval = Math.max(1L, NANOS_PER_SECOND / Math.max(1, maxFps));
        long overdue = now - nextRefresh;
        // Keep the original cadence when a refresh lands late or misses several intervals.
        long elapsed = refreshInterval == interval && overdue >= 0 ? overdue % interval : 0;
        nextRefresh = now + interval - elapsed;
        refreshInterval = interval;
    }

    public void reset() {
        refreshInterval = 0;
    }

}
