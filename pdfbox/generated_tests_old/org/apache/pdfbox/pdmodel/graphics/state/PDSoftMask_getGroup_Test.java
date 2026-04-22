package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDSoftMask_getGroup_Test {

    private PDSoftMask pdSoftMask;
    private COSDictionary mockCOSDictionary;
    private COSDictionary mockCOSDictionaryForGroup; // Mock for the group dictionary

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary to pass to PDSoftMask
        mockCOSDictionary = mock(COSDictionary.class);
        pdSoftMask = new PDSoftMask(mockCOSDictionary); // Pass the mock dictionary to the constructor
        
        // Mocking the behavior of getCOSObject() to return a mock COSDictionary
        mockCOSDictionaryForGroup = mock(COSDictionary.class);
        when(pdSoftMask.getCOSObject()).thenReturn(mockCOSDictionaryForGroup);
    }

    @Test
    void testGetGroupReturnsNullWhenNoGroup() throws IOException {
        // Arrange
        when(mockCOSDictionaryForGroup.getDictionaryObject(any())).thenReturn(null);
        
        // Act
        PDTransparencyGroup resultGroup = pdSoftMask.getGroup();
        
        // Assert
        assertEquals(null, resultGroup, "The returned group should be null when no group is present.");
    }

    @Test
    void testGetGroupThrowsIOException() {
        // Arrange
        when(mockCOSDictionaryForGroup.getDictionaryObject(any())).thenThrow(new IOException("Failed to read group"));
        
        // Act & Assert
        assertThrows(IOException.class, () -> pdSoftMask.getGroup(), "IOException should be thrown when group cannot be read.");
    }
}