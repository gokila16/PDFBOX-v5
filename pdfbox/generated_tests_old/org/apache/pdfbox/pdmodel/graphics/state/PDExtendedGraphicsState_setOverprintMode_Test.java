package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDExtendedGraphicsState_setOverprintMode_Test {

    private PDExtendedGraphicsState extendedGraphicsState;

    @BeforeEach
    void setUp() {
        extendedGraphicsState = new PDExtendedGraphicsState();
    }

    @Test
    void testSetOverprintModeWithValidValue() {
        // Arrange
        Integer validOverprintMode = 1; // Example valid overprint mode

        // Act
        extendedGraphicsState.setOverprintMode(validOverprintMode);

        // Assert
        assertEquals(validOverprintMode, extendedGraphicsState.getCOSObject().getInt(COSName.OPM));
    }

    @Test
    void testSetOverprintModeWithNullValue() {
        // Arrange
        Integer nullOverprintMode = null;

        // Act
        extendedGraphicsState.setOverprintMode(nullOverprintMode);

        // Assert
        assertFalse(extendedGraphicsState.getCOSObject().containsKey(COSName.OPM));
    }
}