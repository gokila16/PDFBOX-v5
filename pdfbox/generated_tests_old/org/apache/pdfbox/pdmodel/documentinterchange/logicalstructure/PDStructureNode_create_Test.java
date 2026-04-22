package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDStructureNode_create_Test {

    @Test
    public void testCreate_StructTreeRoot() {
        // Arrange
        COSDictionary structTreeRootDictionary = new COSDictionary();
        structTreeRootDictionary.setItem(COSName.TYPE, COSName.getPDFName("StructTreeRoot"));

        // Act
        PDStructureNode createdNode = PDStructureNode.create(structTreeRootDictionary);

        // Assert
        assertTrue(createdNode instanceof PDStructureTreeRoot, "Expected a PDStructureTreeRoot instance.");
    }

    @Test
    public void testCreate_StructElem() {
        // Arrange
        COSDictionary structElemDictionary = new COSDictionary();
        structElemDictionary.setItem(COSName.TYPE, COSName.getPDFName("StructElem"));

        // Act
        PDStructureNode createdNode = PDStructureNode.create(structElemDictionary);

        // Assert
        assertTrue(createdNode instanceof PDStructureElement, "Expected a PDStructureElement instance.");
    }

    @Test
    public void testCreate_InvalidType() {
        // Arrange
        COSDictionary invalidDictionary = new COSDictionary();
        invalidDictionary.setItem(COSName.TYPE, COSName.getPDFName("InvalidType"));

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            PDStructureNode.create(invalidDictionary);
        });
        assertTrue(exception.getMessage().contains("Dictionary must not include a Type entry with a value that is neither StructTreeRoot nor StructElem."), 
                   "Expected an IllegalArgumentException with a specific message.");
    }

    @Test
    public void testCreate_NullType() {
        // Arrange
        COSDictionary nullTypeDictionary = new COSDictionary();
        // No TYPE entry set

        // Act
        PDStructureNode createdNode = PDStructureNode.create(nullTypeDictionary);

        // Assert
        assertTrue(createdNode instanceof PDStructureElement, "Expected a PDStructureElement instance when TYPE is null.");
    }
}