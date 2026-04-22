package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

// A concrete subclass of PDShading for testing purposes
class TestPDShading extends PDShading {
    private COSArray background;

    public TestPDShading(COSArray background) {
        this.background = background;
    }

    @Override
    public COSArray getBackground() {
        return background;
    }

    @Override
    public Paint toPaint(Matrix matrix) {
        // Provide a minimal implementation for the abstract method
        return null; // or return a dummy Paint object if needed
    }
}

class PDShading_getBackground_Test {

    private TestPDShading pdShading;

    @BeforeEach
    void setUp() {
        // Create a new TestPDShading instance with a mock background
        COSArray backgroundArray = new COSArray();
        backgroundArray.add(COSName.getPDFName("red"));
        backgroundArray.add(COSName.getPDFName("green"));
        backgroundArray.add(COSName.getPDFName("blue"));
        
        pdShading = new TestPDShading(backgroundArray);
    }

    @Test
    void testGetBackgroundReturnsCorrectBackground() {
        // Act
        COSArray resultBackground = pdShading.getBackground();

        // Assert
        assertNotNull(resultBackground, "The background should not be null");
        assertEquals(3, resultBackground.size(), "The background array should contain three color components");
        assertEquals(COSName.getPDFName("red"), resultBackground.get(0), "The first color component should be 'red'");
        assertEquals(COSName.getPDFName("green"), resultBackground.get(1), "The second color component should be 'green'");
        assertEquals(COSName.getPDFName("blue"), resultBackground.get(2), "The third color component should be 'blue'");
    }

    @Test
    void testGetBackgroundCachesValue() {
        // Act
        COSArray firstCallBackground = pdShading.getBackground();
        COSArray secondCallBackground = pdShading.getBackground();

        // Assert
        assertEquals(firstCallBackground, secondCallBackground, "Subsequent calls should return the cached background");
    }
}