package org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.COSName;

public class RenderState_valueOf_Test {

    @Test
    public void testValueOf_WithValidCOSName_ReturnsCorrectRenderState() {
        // Arrange
        COSName validState = COSName.getPDFName("ON");

        // Act
        RenderState result = RenderState.valueOf(validState);

        // Assert
        assertEquals(RenderState.ON, result, "Expected RenderState to be ON for COSName 'ON'");
    }

    @Test
    public void testValueOf_WithNullCOSName_ReturnsNull() {
        // Arrange
        COSName nullState = null;

        // Act
        RenderState result = RenderState.valueOf(nullState);

        // Assert
        assertNull(result, "Expected result to be null when COSName is null");
    }

    @Test
    public void testValueOf_WithInvalidCOSName_ReturnsNull() {
        // Arrange
        COSName invalidState = COSName.getPDFName("INVALID_STATE");

        // Act
        RenderState result = RenderState.valueOf(invalidState);

        // Assert
        assertNull(result, "Expected result to be null for an invalid COSName");
    }

    @Test
    public void testValueOf_WithLowerCaseCOSName_ReturnsCorrectRenderState() {
        // Arrange
        COSName lowerCaseState = COSName.getPDFName("off");

        // Act
        RenderState result = RenderState.valueOf(lowerCaseState);

        // Assert
        assertEquals(RenderState.OFF, result, "Expected RenderState to be OFF for COSName 'off'");
    }
}