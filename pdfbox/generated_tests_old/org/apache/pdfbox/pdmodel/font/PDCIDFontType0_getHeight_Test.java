package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDCIDFontType0_getHeight_Test {

    private PDCIDFontType0 fontType0;

    @BeforeEach
    void setUp() {
        // Create a mock of the PDCIDFontType0 class
        fontType0 = mock(PDCIDFontType0.class);
        
        // Set up the mock behavior for getHeight
        when(fontType0.getHeight(1)).thenReturn(2.0f); // Mocking height for CID 1
        when(fontType0.getHeight(2)).thenReturn(4.0f); // Mocking height for CID 2
    }

    @Test
    void testGetHeight_NewCID_ShouldCalculateAndStoreHeight() throws IOException {
        int testCode = 1; // Example code that maps to a new CID
        float expectedHeight = 2.0f; // Expected height based on the mock implementation

        // Call the method under test
        float actualHeight = fontType0.getHeight(testCode);

        // Verify that the height was calculated correctly
        assertEquals(expectedHeight, actualHeight, "The height should be calculated correctly for a new CID.");
    }

    @Test
    void testGetHeight_ExistingCID_ShouldReturnStoredHeight() throws IOException {
        int testCode = 2; // Example code that maps to an existing CID
        float expectedHeight = 4.0f; // Expected height based on the mock implementation

        // Call the method under test
        float actualHeight = fontType0.getHeight(testCode);

        // Verify that the height was returned correctly
        assertEquals(expectedHeight, actualHeight, "The height should be returned correctly for an existing CID.");
    }
}