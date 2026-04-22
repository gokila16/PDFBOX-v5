package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDNameTreeNode_getUpperLimit_Test {

    private PDNameTreeNode nodeUnderTest;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        // Create a mock PDNameTreeNode to simulate the behavior of the class
        nodeUnderTest = mock(PDNameTreeNode.class);
        // Create a mock COSArray to simulate the behavior of the COSArray
        mockCOSArray = mock(COSArray.class);
    }

    @Test
    void testGetUpperLimit_WhenLimitsArrayIsNotNull_ReturnsUpperLimitValue() {
        // Arrange
        String expectedUpperLimit = "UpperLimitValue";
        when(mockCOSArray.getString(1)).thenReturn(expectedUpperLimit);
        when(nodeUnderTest.getCOSArray(COSName.LIMITS)).thenReturn(mockCOSArray);

        // Act
        String actualUpperLimit = nodeUnderTest.getUpperLimit();

        // Assert
        assertEquals(expectedUpperLimit, actualUpperLimit, "The upper limit value should match the expected value.");
    }

    @Test
    void testGetUpperLimit_WhenLimitsArrayIsNull_ReturnsNull() {
        // Arrange
        when(nodeUnderTest.getCOSArray(COSName.LIMITS)).thenReturn(null);

        // Act
        String actualUpperLimit = nodeUnderTest.getUpperLimit();

        // Assert
        assertEquals(null, actualUpperLimit, "The upper limit value should be null when the limits array is null.");
    }
}