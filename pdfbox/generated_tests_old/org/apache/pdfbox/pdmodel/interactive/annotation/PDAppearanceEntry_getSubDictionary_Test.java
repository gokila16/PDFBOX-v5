package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections; // Import Collections
import java.util.Map;
import java.util.Set; // Import Set
import org.apache.pdfbox.cos.COSDictionary; // Import COSDictionary
import org.apache.pdfbox.cos.COSName; // Import COSName
import org.apache.pdfbox.cos.COSStream; // Import COSStream

public class PDAppearanceEntry_getSubDictionary_Test {

    private PDAppearanceEntry appearanceEntry;
    private COSDictionary mockDictionary;

    @BeforeEach
    public void setUp() {
        // Create a mock COSDictionary to simulate the behavior of the actual dictionary
        mockDictionary = Mockito.mock(COSDictionary.class);
        appearanceEntry = new PDAppearanceEntry(mockDictionary);
    }

    @Test
    public void testGetSubDictionary_ValidSubDictionary_ReturnsCorrectMap() {
        // Arrange
        COSName streamName = COSName.getPDFName("streamName");
        COSStream mockStream = Mockito.mock(COSStream.class);
        
        // Simulate the behavior of the dictionary
        Mockito.when(mockDictionary.keySet()).thenReturn(Collections.singleton(streamName)); // Use Collections.singleton
        Mockito.when(mockDictionary.getCOSStream(streamName)).thenReturn(mockStream);
        Mockito.when(appearanceEntry.isSubDictionary()).thenReturn(true);

        // Act
        Map<COSName, PDAppearanceStream> result = appearanceEntry.getSubDictionary();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.containsKey(streamName));
        assertNotNull(result.get(streamName));
        assertTrue(result.get(streamName) instanceof PDAppearanceStream);
    }

    @Test
    public void testGetSubDictionary_NotSubDictionary_ThrowsIllegalStateException() {
        // Arrange
        Mockito.when(appearanceEntry.isSubDictionary()).thenReturn(false);

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            appearanceEntry.getSubDictionary();
        });
        assertEquals("This entry is not an appearance subdictionary", exception.getMessage());
    }
}