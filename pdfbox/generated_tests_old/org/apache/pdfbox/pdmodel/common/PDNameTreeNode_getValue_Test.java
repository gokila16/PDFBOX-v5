package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDNameTreeNode_getValue_Test {

    private PDNameTreeNode<String> nameTreeNode;

    @BeforeEach
    void setUp() {
        nameTreeNode = Mockito.mock(PDNameTreeNode.class);
    }

    @Test
    void testGetValue_WithNamesMap_ReturnsCorrectValue() throws IOException {
        // Arrange
        String expectedValue = "ExpectedValue";
        String nameToRetrieve = "TestName";
        Map<String, String> namesMap = new HashMap<>();
        namesMap.put(nameToRetrieve, expectedValue);

        Mockito.when(nameTreeNode.getNames()).thenReturn(namesMap);
        
        // Act
        String actualValue = nameTreeNode.getValue(nameToRetrieve);

        // Assert
        assertEquals(expectedValue, actualValue, "The value retrieved from the names map should match the expected value.");
    }

    @Test
    void testGetValue_WithKids_ReturnsCorrectValue() throws IOException {
        // Arrange
        String nameToRetrieve = "ChildName";
        String expectedValue = "ChildValue";
        
        PDNameTreeNode<String> childNode = Mockito.mock(PDNameTreeNode.class);
        Mockito.when(childNode.getUpperLimit()).thenReturn("Z");
        Mockito.when(childNode.getLowerLimit()).thenReturn("A");
        Mockito.when(childNode.getValue(nameToRetrieve)).thenReturn(expectedValue);
        
        Mockito.when(nameTreeNode.getNames()).thenReturn(null);
        Mockito.when(nameTreeNode.getKids()).thenReturn(List.of(childNode));

        // Act
        String actualValue = nameTreeNode.getValue(nameToRetrieve);

        // Assert
        assertEquals(expectedValue, actualValue, "The value retrieved from the child node should match the expected value.");
    }

    @Test
    void testGetValue_WithNoNamesOrKids_ReturnsNull() throws IOException {
        // Arrange
        Mockito.when(nameTreeNode.getNames()).thenReturn(null);
        Mockito.when(nameTreeNode.getKids()).thenReturn(null);

        // Act
        String actualValue = nameTreeNode.getValue("NonExistentName");

        // Assert
        assertNull(actualValue, "The value should be null when there are no names or kids.");
    }
}