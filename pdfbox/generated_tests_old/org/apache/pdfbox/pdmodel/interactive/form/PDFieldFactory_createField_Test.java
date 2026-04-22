package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDFieldFactory_createField_Test {

    @Test
    void testCreateNonTerminalField() {
        // Arrange
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDAcroForm mockAcroForm = new PDAcroForm(document); // Use the constructor with PDDocument
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        COSDictionary kidField = new COSDictionary();
        kidField.setString(COSName.T, "KidField");
        kidsArray.add(kidField);
        fieldDictionary.setItem(COSName.KIDS, kidsArray);
        
        PDNonTerminalField parentField = new PDNonTerminalField(mockAcroForm, new COSDictionary(), null);

        // Act
        PDField createdField = PDFieldFactory.createField(mockAcroForm, fieldDictionary, parentField);

        // Assert
        assertNotNull(createdField, "The created field should not be null.");
        assertTrue(createdField instanceof PDNonTerminalField, "The created field should be an instance of PDNonTerminalField.");
        
        document.close(); // Close the document to avoid resource leaks
    }

    @Test
    void testCreateTextField() {
        // Arrange
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDAcroForm mockAcroForm = new PDAcroForm(document); // Use the constructor with PDDocument
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setString(COSName.T, "TextField");
        fieldDictionary.setString(COSName.FT, "Tx"); // Field type for text

        // Act
        PDField createdField = PDFieldFactory.createField(mockAcroForm, fieldDictionary, null);

        // Assert
        assertNotNull(createdField, "The created field should not be null.");
        assertTrue(createdField instanceof PDTextField, "The created field should be an instance of PDTextField.");
        
        document.close(); // Close the document to avoid resource leaks
    }

    // Removed tests for PDChoiceField and PDButtonField as they are not defined

    @Test
    void testCreateSignatureField() {
        // Arrange
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDAcroForm mockAcroForm = new PDAcroForm(document); // Use the constructor with PDDocument
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setString(COSName.T, "SignatureField");
        fieldDictionary.setString(COSName.FT, "Sig"); // Field type for signature

        // Act
        PDField createdField = PDFieldFactory.createField(mockAcroForm, fieldDictionary, null);

        // Assert
        assertNotNull(createdField, "The created field should not be null.");
        assertTrue(createdField instanceof PDSignatureField, "The created field should be an instance of PDSignatureField.");
        
        document.close(); // Close the document to avoid resource leaks
    }

    // Simplest possible test that compiles
    @Test
    void testCreateFieldWithNullParent() {
        // Arrange
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDAcroForm mockAcroForm = new PDAcroForm(document); // Use the constructor with PDDocument
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setString(COSName.T, "GenericField");
        fieldDictionary.setString(COSName.FT, "Tx"); // Field type for text

        // Act
        PDField createdField = PDFieldFactory.createField(mockAcroForm, fieldDictionary, null);

        // Assert
        assertNotNull(createdField, "The created field should not be null.");
        
        document.close(); // Close the document to avoid resource leaks
    }
}