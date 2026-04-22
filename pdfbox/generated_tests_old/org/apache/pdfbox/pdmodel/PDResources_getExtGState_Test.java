package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDResources_getExtGState_Test {

    private PDResources pdResources;
    private COSName graphicsStateName;

    @BeforeEach
    void setUp() {
        pdResources = new PDResources();
        graphicsStateName = COSName.getPDFName("MyGraphicsState");
    }

    @Test
    void testGetExtGState_WhenGraphicsStateDoesNotExist_ShouldReturnNull() {
        // Act
        PDExtendedGraphicsState actualExtGState = pdResources.getExtGState(graphicsStateName);
        
        // Assert
        assertNull(actualExtGState, "Expected null when no extended graphics state exists.");
    }
}