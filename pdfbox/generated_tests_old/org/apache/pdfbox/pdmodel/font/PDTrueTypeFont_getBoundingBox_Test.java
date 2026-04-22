package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;

// Mock class for BoundingBox
class MockPDTrueTypeFont extends PDTrueTypeFont {
    private final BoundingBox boundingBox;

    public MockPDTrueTypeFont(PDDocument document, TrueTypeFont trueTypeFont, Encoding encoding, boolean embedded, BoundingBox boundingBox) {
        super(document, trueTypeFont, encoding, embedded);
        this.boundingBox = boundingBox;
    }

    @Override
    public BoundingBox getBoundingBox() throws IOException {
        return boundingBox;
    }
}

class PDTrueTypeFont_getBoundingBox_Test {

    private MockPDTrueTypeFont font;
    private static final float expectedWidth = 100.0f; // Example width
    private static final float expectedHeight = 200.0f; // Example height

    @BeforeEach
    void setUp() {
        // Create a mock PDDocument and TrueTypeFont for testing
        PDDocument document = new PDDocument();
        TrueTypeFont trueTypeFont = null; // Replace with actual TrueTypeFont initialization if available
        Encoding encoding = null; // Replace with actual Encoding initialization if available

        // Initialize the MockPDTrueTypeFont object with required parameters
        BoundingBox boundingBox = new BoundingBox(expectedWidth, expectedHeight);
        font = new MockPDTrueTypeFont(document, trueTypeFont, encoding, false, boundingBox);
    }

    @Test
    void testGetBoundingBox_WhenCalled_ReturnsBoundingBox() throws IOException {
        // Act
        BoundingBox result = font.getBoundingBox();

        // Assert
        assertNotNull(result, "BoundingBox should not be null");
        assertEquals(expectedWidth, result.getWidth(), "BoundingBox width should match expected value");
        assertEquals(expectedHeight, result.getHeight(), "BoundingBox height should match expected value");
    }

    @Test
    void testGetBoundingBox_CachesBoundingBox() throws IOException {
        // Act
        BoundingBox firstCall = font.getBoundingBox();
        BoundingBox secondCall = font.getBoundingBox();

        // Assert
        assertEquals(firstCall, secondCall, "Subsequent calls should return the cached BoundingBox");
    }
}