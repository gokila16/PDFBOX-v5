package org.apache.pdfbox.pdmodel.graphics.state;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDExtendedGraphicsState_getTransfer2_Test {

    private PDExtendedGraphicsState extendedGraphicsState;

    @BeforeEach
    void setUp() {
        extendedGraphicsState = new PDExtendedGraphicsState();
    }

    @Test
    void testGetTransfer2_ReturnsNull_ByDefault() {
        // Act
        COSBase result = extendedGraphicsState.getTransfer2();

        // Assert
        assertNull(result, "Expected getTransfer2 to return null by default.");
    }
}