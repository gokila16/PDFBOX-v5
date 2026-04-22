package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COSDocument_getObjectsByType_Test {

    private COSDocument cosDocument;
    private COSName type1;
    private COSName type2;

    @BeforeEach
    void setUp() {
        // Initialize the COSDocument and types for testing
        cosDocument = new COSDocument();
        type1 = COSName.getPDFName("Type1");
        type2 = COSName.getPDFName("Type2");

        // Add mock objects to the xrefTable for testing
        cosDocument.addObject(new COSObject(new COSObjectKey(1L, 0), new COSName("Type1"))); // Use COSName for the first argument
        cosDocument.addObject(new COSObject(new COSObjectKey(2L, 0), new COSName("Type2"))); // Use COSName for the first argument
        cosDocument.addObject(new COSObject(new COSObjectKey(3L, 0), new COSName("Type1"))); // Use COSName for the first argument
        cosDocument.addObject(new COSObject(new COSObjectKey(4L, 0), new COSName("Type3"))); // Different type
    }

    @Test
    void testGetObjectsByType_WithType1AndType2_ReturnsCorrectObjects() {
        // Act
        List<COSObject> result = cosDocument.getObjectsByType(type1, type2);

        // Assert
        assertEquals(3, result.size(), "Expected to find 3 objects of type1 or type2");
        assertTrue(result.stream().anyMatch(obj -> obj.getKey().getNumber() == 1), "Expected to find object with key 1");
        assertTrue(result.stream().anyMatch(obj -> obj.getKey().getNumber() == 2), "Expected to find object with key 2");
        assertTrue(result.stream().anyMatch(obj -> obj.getKey().getNumber() == 3), "Expected to find object with key 3");
    }

    @Test
    void testGetObjectsByType_WithOnlyType1_ReturnsOnlyType1Objects() {
        // Act
        List<COSObject> result = cosDocument.getObjectsByType(type1, null);

        // Assert
        assertEquals(2, result.size(), "Expected to find 2 objects of type1");
        assertTrue(result.stream().anyMatch(obj -> obj.getKey().getNumber() == 1), "Expected to find object with key 1");
        assertTrue(result.stream().anyMatch(obj -> obj.getKey().getNumber() == 3), "Expected to find object with key 3");
    }

    @Test
    void testGetObjectsByType_WithNoMatchingTypes_ReturnsEmptyList() {
        // Act
        List<COSObject> result = cosDocument.getObjectsByType(COSName.getPDFName("NonExistentType"), null);

        // Assert
        assertEquals(0, result.size(), "Expected to find no objects for non-existent type");
    }
}