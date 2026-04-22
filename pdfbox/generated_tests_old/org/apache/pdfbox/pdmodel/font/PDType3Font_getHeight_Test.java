package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Correct import for PDRectangle
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

class PDType3Font_getHeight_Test {

    @Mock
    private PDFontDescriptor mockFontDescriptor;

    @Mock
    private PDRectangle mockBoundingBox;

    private PDType3Font testFont;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Create a mock COSDictionary to pass to the PDType3Font constructor
        COSDictionary mockDictionary = mock(COSDictionary.class);
        testFont = new PDType3Font(mockDictionary);
        testFont.setFontDescriptor(mockFontDescriptor);
    }

    @Test
    void testGetHeightReturnsBoundingBoxHeightDividedByTwo() throws IOException {
        // Arrange
        when(mockFontDescriptor.getFontBoundingBox()).thenReturn(mockBoundingBox);
        when(mockBoundingBox.getHeight()).thenReturn(20f); // Example height

        // Act
        float height = testFont.getHeight(0);

        // Assert
        assertEquals(10f, height, "Height should be half of the bounding box height.");
    }

    @Test
    void testGetHeightReturnsCapHeightWhenBoundingBoxIsNull() throws IOException {
        // Arrange
        when(mockFontDescriptor.getFontBoundingBox()).thenReturn(null);
        when(mockFontDescriptor.getCapHeight()).thenReturn(15f); // Example cap height

        // Act
        float height = testFont.getHeight(0);

        // Assert
        assertEquals(15f, height, "Height should be equal to the cap height when bounding box is null.");
    }

    @Test
    void testGetHeightReturnsAscentWhenBoundingBoxAndCapHeightAreZero() throws IOException {
        // Arrange
        when(mockFontDescriptor.getFontBoundingBox()).thenReturn(null);
        when(mockFontDescriptor.getCapHeight()).thenReturn(0f);
        when(mockFontDescriptor.getAscent()).thenReturn(25f); // Example ascent

        // Act
        float height = testFont.getHeight(0);

        // Assert
        assertEquals(25f, height, "Height should be equal to the ascent when bounding box and cap height are zero.");
    }

    @Test
    void testGetHeightReturnsXHeightAdjustedByDescent() throws IOException {
        // Arrange
        when(mockFontDescriptor.getFontBoundingBox()).thenReturn(null);
        when(mockFontDescriptor.getCapHeight()).thenReturn(0f);
        when(mockFontDescriptor.getAscent()).thenReturn(0f);
        when(mockFontDescriptor.getXHeight()).thenReturn(30f); // Example x-height
        when(mockFontDescriptor.getDescent()).thenReturn(5f); // Example descent

        // Act
        float height = testFont.getHeight(0);

        // Assert
        assertEquals(25f, height, "Height should be equal to x-height minus descent.");
    }

    @Test
    void testGetHeightReturnsZeroWhenFontDescriptorIsNull() throws IOException {
        // Arrange
        testFont.setFontDescriptor(null);

        // Act
        float height = testFont.getHeight(0);

        // Assert
        assertEquals(0f, height, "Height should be zero when font descriptor is null.");
    }
}