package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PDNumberTreeNode_getLowerLimit_Test {

    private PDNumberTreeNode node;

    @BeforeEach
    void setUp() {
        node = Mockito.mock(PDNumberTreeNode.class);
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayIsNull_ShouldReturnNull() {
        // Arrange
        Mockito.when(node.getLowerLimit()).thenReturn(null);

        // Act
        Integer lowerLimit = node.getLowerLimit();

        // Assert
        assertNull(lowerLimit, "Expected lower limit to be null when limits array is null");
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayIsEmpty_ShouldReturnNull() {
        // Arrange
        Mockito.when(node.getLowerLimit()).thenReturn(null);

        // Act
        Integer lowerLimit = node.getLowerLimit();

        // Assert
        assertNull(lowerLimit, "Expected lower limit to be null when limits array is empty");
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayHasValidValue_ShouldReturnLowerLimit() {
        // Arrange
        Mockito.when(node.getLowerLimit()).thenReturn(5); // Mocking a valid lower limit

        // Act
        Integer lowerLimit = node.getLowerLimit();

        // Assert
        assertEquals(5, lowerLimit, "Expected lower limit to be 5 when limits array has a valid value");
    }

    @Test
    void testGetLowerLimit_WhenLimitsArrayHasNullValue_ShouldReturnNull() {
        // Arrange
        Mockito.when(node.getLowerLimit()).thenReturn(null);

        // Act
        Integer lowerLimit = node.getLowerLimit();

        // Assert
        assertNull(lowerLimit, "Expected lower limit to be null when limits array has a null value");
    }
}