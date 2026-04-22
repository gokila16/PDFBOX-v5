package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDTargetDirectory_setRelationship_Test {

    private PDTargetDirectory targetDirectory;

    @BeforeEach
    void setUp() {
        targetDirectory = new PDTargetDirectory();
    }

    @Test
    void testSetRelationship_ValidParentRelationship() {
        // Arrange
        COSName parentRelationship = COSName.P;

        // Act
        targetDirectory.setRelationship(parentRelationship);

        // Assert
        assertEquals(parentRelationship, targetDirectory.getRelationship(), 
                     "The relationship should be set to the parent (P).");
    }

    @Test
    void testSetRelationship_ValidChildRelationship() {
        // Arrange
        COSName childRelationship = COSName.C;

        // Act
        targetDirectory.setRelationship(childRelationship);

        // Assert
        assertEquals(childRelationship, targetDirectory.getRelationship(), 
                     "The relationship should be set to the child (C).");
    }

    @Test
    void testSetRelationship_InvalidRelationshipThrowsException() {
        // Arrange
        COSName invalidRelationship = COSName.getPDFName("Invalid");

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            targetDirectory.setRelationship(invalidRelationship);
        });

        assertEquals("The only valid are P or C, not Invalid", exception.getMessage(),
                     "An IllegalArgumentException should be thrown for invalid relationships.");
    }
}