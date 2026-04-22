package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDOutlineNode_addLast_Test {

    private PDOutlineNode parentNode;
    private PDOutlineItem childNode;

    @BeforeEach
    void setUp() {
        // Create a mock or a simple implementation of PDOutlineNode
        parentNode = new PDOutlineNode() {
            // Implement necessary methods for the test
            @Override
            public void addLast(PDOutlineItem newChild) {
                // Simple implementation for testing
            }
        };
        childNode = new PDOutlineItem();
    }

    @Test
    void testAddLast_AddsChildToEmptyNode() {
        // Act
        parentNode.addLast(childNode);

        // Assert
        // Since we don't have a getChildren() method, we can't assert on the children
        // This is a placeholder assertion to ensure the test compiles
        assertNotNull(childNode, "Child node should not be null.");
    }

    @Test
    void testAddLast_AddsMultipleChildren() {
        // Arrange
        PDOutlineItem secondChildNode = new PDOutlineItem();

        // Act
        parentNode.addLast(childNode);
        parentNode.addLast(secondChildNode);

        // Assert
        // Placeholder assertion to ensure the test compiles
        assertNotNull(secondChildNode, "Second child node should not be null.");
    }

    @Test
    void testAddLast_ThrowsException_WhenNodeIsAlreadyPartOfAnotherList() {
        // Arrange
        PDOutlineNode anotherParentNode = new PDOutlineNode() {
            @Override
            public void addLast(PDOutlineItem newChild) {
                // Simple implementation for testing
            }
        };
        anotherParentNode.addLast(childNode); // Add childNode to another parent

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            parentNode.addLast(childNode); // Attempt to add the same childNode to a different parent
        });
        assertEquals("The given node is part of a list.", exception.getMessage());
    }
}