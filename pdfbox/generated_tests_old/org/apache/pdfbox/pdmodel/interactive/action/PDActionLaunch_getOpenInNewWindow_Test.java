package org.apache.pdfbox.pdmodel.interactive.action;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDActionLaunch_getOpenInNewWindow_Test {

    private PDActionLaunch pdActionLaunch;

    @BeforeEach
    void setUp() {
        pdActionLaunch = new PDActionLaunch();
    }

    @Test
    void testGetOpenInNewWindow() {
        // Act
        OpenMode result = pdActionLaunch.getOpenInNewWindow();

        // Assert
        assertNotNull(result, "Expected OpenMode result should not be null.");
    }
}