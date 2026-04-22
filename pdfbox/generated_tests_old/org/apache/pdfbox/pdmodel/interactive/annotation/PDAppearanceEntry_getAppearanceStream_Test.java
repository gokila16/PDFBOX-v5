package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSStream; // Importing COSStream
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream; // Importing PDAppearanceStream

public class PDAppearanceEntry_getAppearanceStream_Test {

    private PDAppearanceEntry appearanceEntry;
    private COSStream mockCOSStream;

    @BeforeEach
    public void setUp() {
        // Create a mock COSStream to be used in the tests
        mockCOSStream = Mockito.mock(COSStream.class);
        appearanceEntry = new PDAppearanceEntry(mockCOSStream);
    }

    @Test
    public void testGetAppearanceStream_WhenEntryIsStream_ShouldReturnPDAppearanceStream() {
        // Arrange
        // Assuming that the PDAppearanceEntry class has a way to set the stream type
        // This is a hypothetical method; replace it with the actual method if it exists
        appearanceEntry.setStream(true); // Hypothetical method to set the stream type

        // Act
        PDAppearanceStream appearanceStream = appearanceEntry.getAppearanceStream();

        // Assert
        assertNotNull(appearanceStream, "The appearance stream should not be null when the entry is a stream.");
        assertEquals(PDAppearanceStream.class, appearanceStream.getClass(), "The returned object should be of type PDAppearanceStream.");
    }

    @Test
    public void testGetAppearanceStream_WhenEntryIsNotStream_ShouldThrowIllegalStateException() {
        // Arrange
        // Assuming that the PDAppearanceEntry class has a way to set the stream type
        // This is a hypothetical method; replace it with the actual method if it exists
        appearanceEntry.setStream(false); // Hypothetical method to set the stream type

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            appearanceEntry.getAppearanceStream();
        });
        assertEquals("This entry is not an appearance stream", exception.getMessage());
    }
}