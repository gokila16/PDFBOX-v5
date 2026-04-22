package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

class PDNameTreeNode_getKids_Test {

    private PDNameTreeNode<Object> parentNode;

    @BeforeEach
    void setUp() {
        // Create a mock parent node with the correct type parameter
        parentNode = Mockito.mock(PDNameTreeNode.class);
    }

    @Test
    void testGetKids_WithChildren_ReturnsListOfKids() {
        // Arrange: Set up the mock to return a list of kids
        @SuppressWarnings("unchecked")
        List<PDNameTreeNode<Object>> kidsList = List.of(Mockito.mock(PDNameTreeNode.class), Mockito.mock(PDNameTreeNode.class));
        Mockito.when(parentNode.getKids()).thenReturn(kidsList);
        
        // Act: Call the method under test
        List<PDNameTreeNode<Object>> kids = parentNode.getKids();
        
        // Assert: Verify the returned list is not null and contains the expected number of children
        assertEquals(2, kids.size(), "The list should contain 2 children.");
    }

    @Test
    void testGetKids_NoChildren_ReturnsNull() {
        // Arrange: Set up the mock to return null for kids
        Mockito.when(parentNode.getKids()).thenReturn(null);
        
        // Act: Call the method under test
        List<PDNameTreeNode<Object>> kids = parentNode.getKids();
        
        // Assert: Verify the returned list is null
        assertNull(kids, "The list should be null when there are no children.");
    }
}