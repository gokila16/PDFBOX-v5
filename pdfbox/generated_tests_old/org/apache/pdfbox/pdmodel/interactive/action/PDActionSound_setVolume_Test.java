package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDActionSound_setVolume_Test {

    private PDActionSound actionSound;

    @BeforeEach
    void setUp() {
        actionSound = new PDActionSound();
    }

    @Test
    void testSetVolume_ValidVolume() {
        // Arrange
        float validVolume = 0.5f;

        // Act
        actionSound.setVolume(validVolume);

        // Assert
        assertEquals(validVolume, actionSound.getVolume(), "The volume should be set to the valid value.");
    }

    @Test
    void testSetVolume_VolumeAtLowerBound() {
        // Arrange
        float lowerBoundVolume = -1.0f;

        // Act
        actionSound.setVolume(lowerBoundVolume);

        // Assert
        assertEquals(lowerBoundVolume, actionSound.getVolume(), "The volume should be set to the lower bound value.");
    }

    @Test
    void testSetVolume_VolumeAtUpperBound() {
        // Arrange
        float upperBoundVolume = 1.0f;

        // Act
        actionSound.setVolume(upperBoundVolume);

        // Assert
        assertEquals(upperBoundVolume, actionSound.getVolume(), "The volume should be set to the upper bound value.");
    }

    @Test
    void testSetVolume_VolumeBelowLowerBound() {
        // Arrange
        float invalidVolume = -1.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            actionSound.setVolume(invalidVolume);
        });
        assertEquals("volume outside of the range −1.0 to 1.0", exception.getMessage());
    }

    @Test
    void testSetVolume_VolumeAboveUpperBound() {
        // Arrange
        float invalidVolume = 1.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            actionSound.setVolume(invalidVolume);
        });
        assertEquals("volume outside of the range −1.0 to 1.0", exception.getMessage());
    }
}