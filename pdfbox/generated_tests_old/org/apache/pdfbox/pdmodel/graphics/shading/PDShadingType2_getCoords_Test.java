package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDShadingType2_getCoords_Test {

    private PDShadingType2 shadingType2;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary for the PDShadingType2 constructor
        COSDictionary cosDictionary = new COSDictionary();
        
        // Create a mock PDShadingType2 object with a COSArray for testing
        shadingType2 = new PDShadingType2(cosDictionary);
        COSArray mockCoords = new COSArray();
        mockCoords.add(new COSFloat(0)); // Use COSFloat
        mockCoords.add(new COSFloat(1)); // Use COSFloat
        mockCoords.add(new COSFloat(2)); // Use COSFloat
        mockCoords.add(new COSFloat(3)); // Use COSFloat
        
        // Set the coordinates in the COSDictionary
        cosDictionary.setItem(COSName.COORDS, mockCoords);
    }

    @Test
    void testGetCoords_ReturnsCorrectCoordinates() {
        // Act
        COSArray resultCoords = shadingType2.getCoords();

        // Assert
        assertNotNull(resultCoords, "The returned coordinates should not be null.");
        assertEquals(4, resultCoords.size(), "The size of the coordinates array should be 4.");
        assertEquals(0.0f, ((COSFloat) resultCoords.get(0)).floatValue(), "The first coordinate should be 0.");
        assertEquals(1.0f, ((COSFloat) resultCoords.get(1)).floatValue(), "The second coordinate should be 1.");
        assertEquals(2.0f, ((COSFloat) resultCoords.get(2)).floatValue(), "The third coordinate should be 2.");
        assertEquals(3.0f, ((COSFloat) resultCoords.get(3)).floatValue(), "The fourth coordinate should be 3.");
    }
}