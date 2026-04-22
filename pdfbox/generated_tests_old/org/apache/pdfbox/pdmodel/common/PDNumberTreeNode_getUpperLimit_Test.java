package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger; // Import COSInteger to use for adding integers
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDNumberTreeNode_getUpperLimit_Test {

    private PDNumberTreeNode node;

    @BeforeEach
    void setUp() {
        node = mock(PDNumberTreeNode.class);
    }

    @Test
    void testGetUpperLimit_ReturnsCorrectValue_WhenLimitsArrayIsPresent() {
        // Arrange
        COSArray limitsArray = new COSArray();
        limitsArray.add(COSName.getPDFName("lowerLimit")); // Placeholder for the first element
        limitsArray.add(new COSInteger(10L)); // Use long value for COSInteger

        // Assuming getCOSArray is a method that returns a COSArray
        when(node.getCOSArray(COSName.LIMITS)).thenReturn(limitsArray);

        // Act
        Integer upperLimit = node.getUpperLimit();

        // Assert
        assertEquals(10, upperLimit, "The upper limit should be 10.");
    }

    @Test
    void testGetUpperLimit_ReturnsNull_WhenLimitsArrayIsNull() {
        // Arrange
        when(node.getCOSArray(COSName.LIMITS)).thenReturn(null);

        // Act
        Integer upperLimit = node.getUpperLimit();

        // Assert
        assertEquals(null, upperLimit, "The upper limit should be null when the limits array is null.");
    }

    @Test
    void testGetUpperLimit_ReturnsNull_WhenSecondElementIsNull() {
        // Arrange
        COSArray limitsArray = new COSArray();
        limitsArray.add(COSName.getPDFName("lowerLimit")); // Placeholder for the first element
        limitsArray.add(null); // The second element is null

        when(node.getCOSArray(COSName.LIMITS)).thenReturn(limitsArray);

        // Act
        Integer upperLimit = node.getUpperLimit();

        // Assert
        assertEquals(null, upperLimit, "The upper limit should be null when the second element is null.");
    }
}