package dev.tr7zw.exordium.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import dev.tr7zw.exordium.versionless.config.Config;
import dev.tr7zw.exordium.versionless.config.ConfigUpgrader;

class ConfigUpgraderTest {

    @Test
    void restoreMissingHudSettingsOnlyOnce() {
        Config config = new Config();
        config.globalSettings = null;
        config.iKnowThisIsNotAnActivelyDevelopedMod = true;

        assertTrue(ConfigUpgrader.upgradeConfig(config));
        assertTrue(config.globalSettings.isEnabled());
        assertEquals(30, config.globalSettings.getMaxFps());
        assertTrue(config.iKnowThisIsNotAnActivelyDevelopedMod);

        config.globalSettings.setMaxFps(45);
        assertFalse(ConfigUpgrader.upgradeConfig(config));
        assertEquals(45, config.globalSettings.getMaxFps());
    }

}
