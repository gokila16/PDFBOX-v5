package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDNameTreeNode_getLowerLimit_Test {

    private PDNameTreeNode nodeUnderTest;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        // Create a mock COSArray to simulate the behavior of the COSArray
        mockCOSArray = mock(COSArray.class);
        
        // Create a concrete implementation of PDNameTreeNode for testing
        nodeUnderTest = new PDNameTreeNode() {
            @Override
            public COSArray getCOSArray(COSName name) {
                return mockCOSArray;
            }

            @Override
            protected PDNameTreeNode createChildNode(COSDictionary dictionary) {
                return null; // Return null or a mock as needed for your tests
            }
        };
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayIsNotNull_ReturnsFirstValue() {
        // Arrange
        String expectedLowerLimit = "lowerLimitValue";
        when(mockCOSArray.getString(0)).thenReturn(expectedLowerLimit);
        when(nodeUnderTest.getCOSArray(COSName.LIMITS)).thenReturn(mockCOSArray);

        // Act
        String actualLowerLimit = nodeUnderTest.getLowerLimit();

        // Assert
        assertEquals(expectedLowerLimit, actualLowerLimit, "The lower limit should match the expected value.");
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayIsNull_ReturnsNull() {
        // Arrange
        when(mockCOSArray.getString(0)).thenReturn(null);
        when(nodeUnderTest.getCOSArray(COSName.LIMITS)).thenReturn(null);

        // Act
        String actualLowerLimit = nodeUnderTest.getLowerLimit();

        // Assert
        assertEquals(null, actualLowerLimit, "The lower limit should be null when the limits array is null.");
    }
}