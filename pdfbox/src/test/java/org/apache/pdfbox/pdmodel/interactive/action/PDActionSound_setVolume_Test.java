package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import static org.junit.jupiter.api.Assertions.*;

public class PDActionSound_setVolume_Test {

    @Test
    void setVolumeValidZero() throws Exception {
        // Setup:
        PDActionSound instance = new PDActionSound();
        float volume = 0.0f;

        // Method calls:
        instance.setVolume(volume);
        COSDictionary cosObject = instance.getCOSObject();
        float retrievedVolume = cosObject.getFloat(COSName.VOLUME);

        // Assertions:
        assertEquals(volume, retrievedVolume, 0.001f);
    }

    @Test
    void setVolumeValidMinBoundary() throws Exception {
        // Setup:
        PDActionSound instance = new PDActionSound();
        float volume = -1.0f;

        // Method calls:
        instance.setVolume(volume);
        COSDictionary cosObject = instance.getCOSObject();
        float retrievedVolume = cosObject.getFloat(COSName.VOLUME);

        // Assertions:
        assertEquals(volume, retrievedVolume, 0.001f);
    }

    @Test
    void setVolumeValidMaxBoundary() throws Exception {
        // Setup:
        PDActionSound instance = new PDActionSound();
        float volume = 1.0f;

        // Method calls:
        instance.setVolume(volume);
        COSDictionary cosObject = instance.getCOSObject();
        float retrievedVolume = cosObject.getFloat(COSName.VOLUME);

        // Assertions:
        assertEquals(volume, retrievedVolume, 0.001f);
    }

    @Test
    void setVolumeInvalidBelowMin() throws Exception {
        // Setup:
        PDActionSound instance = new PDActionSound();
        float volume = -1.1f;

        // Method calls:
        assertThrows(IllegalArgumentException.class, () -> instance.setVolume(volume));
        // Assertions:
        // Exception is asserted by assertThrows
    }

    @Test
    void setVolumeInvalidAboveMax() throws Exception {
        // Setup:
        PDActionSound instance = new PDActionSound();
        float volume = 1.1f;

        // Method calls:
        assertThrows(IllegalArgumentException.class, () -> instance.setVolume(volume));
        // Assertions:
        // Exception is asserted by assertThrows
    }
}