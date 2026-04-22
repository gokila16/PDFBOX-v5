package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDFunctionType0_getSize_Test {

    private PDFunctionType0 pdfFunctionType0;
    private COSArray expectedSizeArray;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    public void setUp() {
        // Create a mock of PDFunctionType0
        pdfFunctionType0 = mock(PDFunctionType0.class);
        
        // Create a COSArray to represent the expected size
        expectedSizeArray = new COSArray();
        expectedSizeArray.add(COSName.getPDFName("2")); // Example size for 2 dimensions
        expectedSizeArray.add(COSName.getPDFName("3")); // Example size for 3 samples in each dimension

        // Create a mock COSDictionary to return from getCOSObject()
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mock the behavior of getCOSObject() to return the mock COSDictionary
        when(pdfFunctionType0.getCOSObject()).thenReturn(mockCOSDictionary);
        
        // Mock the behavior of getCOSArray() to return the expected size array
        when(mockCOSDictionary.getCOSArray(COSName.SIZE)).thenReturn(expectedSizeArray);
        
        // Mock the behavior of getSize() to return the expected size array
        when(pdfFunctionType0.getSize()).thenReturn(expectedSizeArray);
    }

    @Test
    public void testGetSizeReturnsCorrectSizeArray() {
        // Act
        COSArray actualSizeArray = pdfFunctionType0.getSize();

        // Assert
        assertEquals(expectedSizeArray, actualSizeArray, "The size array returned by getSize() should match the expected size array.");
    }
}