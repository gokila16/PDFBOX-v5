package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RenderingIntent_fromString_Test {

    @Test
    public void testFromString_ValidRenderingIntent() {
        // Arrange
        String validIntentValue = "AbsoluteColorimetric"; // Example of a valid rendering intent value

        // Act
        RenderingIntent result = RenderingIntent.fromString(validIntentValue);

        // Assert
        assertEquals(RenderingIntent.ABSOLUTE_COLORIMETRIC, result, 
                     "The fromString method should return the correct RenderingIntent for a valid input.");
    }

    @Test
    public void testFromString_UnknownRenderingIntent() {
        // Arrange
        String unknownIntentValue = "UnknownIntent"; // Example of an unknown rendering intent value

        // Act
        RenderingIntent result = RenderingIntent.fromString(unknownIntentValue);

        // Assert
        assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, result, 
                     "The fromString method should return RELATIVE_COLORIMETRIC for an unknown input.");
    }

    @Test
    public void testFromString_NullInput() {
        // Arrange
        String nullIntentValue = null; // Testing with null input

        // Act
        RenderingIntent result = RenderingIntent.fromString(nullIntentValue);

        // Assert
        assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, result, 
                     "The fromString method should return RELATIVE_COLORIMETRIC for null input.");
    }
}