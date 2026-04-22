package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDNumberTreeNode_getValue_Test {

    private PDNumberTreeNode numberTreeNode;

    @BeforeEach
    void setUp() {
        numberTreeNode = Mockito.mock(PDNumberTreeNode.class);
    }

    @Test
    void testGetValue_WithNumbersMap_ReturnsCorrectValue() throws IOException {
        // Arrange
        Integer index = 1;
        Map<Integer, COSObjectable> numbersMap = new HashMap<>();
        COSObjectable expectedValue = Mockito.mock(COSObjectable.class);
        numbersMap.put(index, expectedValue);

        when(numberTreeNode.getNumbers()).thenReturn(numbersMap);

        // Act
        Object actualValue = numberTreeNode.getValue(index);

        // Assert
        assertEquals(expectedValue, actualValue, "The value returned should match the expected value from the numbers map.");
    }

    @Test
    void testGetValue_WithKids_ReturnsCorrectValue() throws IOException {
        // Arrange
        Integer index = 5;
        PDNumberTreeNode childNode = Mockito.mock(PDNumberTreeNode.class);
        when(childNode.getLowerLimit()).thenReturn(3);
        when(childNode.getUpperLimit()).thenReturn(7);
        when(childNode.getValue(index)).thenReturn("Child Value");

        List<PDNumberTreeNode> kidsList = new ArrayList<>();
        kidsList.add(childNode);
        when(numberTreeNode.getKids()).thenReturn(kidsList);

        // Act
        Object actualValue = numberTreeNode.getValue(index);

        // Assert
        assertEquals("Child Value", actualValue, "The value returned should match the expected value from the child node.");
    }

    @Test
    void testGetValue_NoNumbersOrKids_ReturnsNull() throws IOException {
        // Arrange
        when(numberTreeNode.getNumbers()).thenReturn(null);
        when(numberTreeNode.getKids()).thenReturn(null);

        // Act
        Object actualValue = numberTreeNode.getValue(1);

        // Assert
        assertEquals(null, actualValue, "The value returned should be null when there are no numbers or kids.");
    }
}