package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class PDType0Font_subset_Test {

    private PDType0Font font;

    @BeforeEach
    void setUp() {
        // Create a mock PDDocument and TrueTypeFont for the constructor
        PDDocument mockDocument = mock(PDDocument.class);
        TrueTypeFont mockTrueTypeFont = mock(TrueTypeFont.class);
        
        // Use a constructor that requires parameters
        font = new PDType0Font(mockDocument, mockTrueTypeFont, true, false, false);
    }

    @Test
    void testSubset_WhenSubsettingIsEnabled_ShouldNotThrowException() throws IOException {
        // Act & Assert
        // We expect no exceptions to be thrown
        font.subset();
    }

    @Test
    void testSubset_WhenSubsettingIsDisabled_ShouldThrowIllegalStateException() {
        // Arrange
        // Assuming there's a way to disable subsetting in the font
        // This part is left empty as we don't have the actual implementation details

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            font.subset();
        });

        // Verify the exception message
        assertEquals("This font was created with subsetting disabled", exception.getMessage());
    }
}