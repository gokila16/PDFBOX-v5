package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDType1Font_getBoundingBox_Test {

    private PDType1Font pdType1Font;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize the PDType1Font object before each test
        // Using a valid font name from Standard14Fonts
        pdType1Font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
    }

    @Test
    void testGetBoundingBox_WhenCalled_ReturnsValidBoundingBox() throws IOException {
        // Act
        BoundingBox boundingBox = pdType1Font.getBoundingBox();

        // Assert
        assertNotNull(boundingBox, "BoundingBox should not be null");
        // You can add more assertions here if you have expected values
    }
}