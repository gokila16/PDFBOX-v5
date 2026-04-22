package org.apache.pdfbox.pdmodel.common.function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFunctionType3_getEncode_Test {

    private PDFunctionType3 pdfFunctionType3;
    private COSObjectable mockCOSObject;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        // Create a mock COSObjectable and COSArray
        mockCOSObject = mock(COSObjectable.class);
        mockCOSArray = new COSArray();
        mockCOSArray.add(COSName.getPDFName("value1"));
        mockCOSArray.add(COSName.getPDFName("value2"));

        // Create an instance of PDFunctionType3 with a mock COSBase
        pdfFunctionType3 = new PDFunctionType3(mock(COSBase.class)) {
            @Override
            public COSObjectable getCOSObject() {
                return mockCOSObject;
            }
        };
    }

    @Test
    void testGetEncode_WhenEncodeIsNull_ShouldReturnCOSArray() {
        // Arrange
        when(mockCOSObject.getCOSArray(COSName.ENCODE)).thenReturn(mockCOSArray);

        // Act
        COSArray result = pdfFunctionType3.getEncode();

        // Assert
        assertEquals(mockCOSArray, result, "The returned COSArray should match the expected mockCOSArray.");
    }

    @Test
    void testGetEncode_WhenEncodeIsAlreadySet_ShouldReturnCachedCOSArray() {
        // Arrange
        pdfFunctionType3.getEncode(); // This will initialize the encode
        COSArray cachedEncode = pdfFunctionType3.getEncode(); // Call again to get the cached value

        // Act
        COSArray result = pdfFunctionType3.getEncode();

        // Assert
        assertEquals(cachedEncode, result, "Subsequent calls should return the cached COSArray.");
        verify(mockCOSObject, times(1)).getCOSArray(COSName.ENCODE); // Ensure the method is called only once
    }
}