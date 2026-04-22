package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.common.COSNumber;
import org.apache.pdfbox.pdmodel.common.function.PDFunction; // Ensure this import is present
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType0; // Ensure this import is present
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType2; // Ensure this import is present
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType3; // Ensure this import is present
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType4; // Ensure this import is present
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDFunction_create_Test {

    @Test
    void testCreateFunctionType0() throws IOException {
        // Arrange
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, new COSNumber(0));

        // Act
        PDFunction pdfFunction = PDFunction.create(functionDictionary);

        // Assert
        assertNotNull(pdfFunction);
        assertTrue(pdfFunction instanceof PDFunctionType0, "Expected PDFunctionType0 instance");
    }

    @Test
    void testCreateFunctionType2() throws IOException {
        // Arrange
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, new COSNumber(2));

        // Act
        PDFunction pdfFunction = PDFunction.create(functionDictionary);

        // Assert
        assertNotNull(pdfFunction);
        assertTrue(pdfFunction instanceof PDFunctionType2, "Expected PDFunctionType2 instance");
    }

    @Test
    void testCreateFunctionType3() throws IOException {
        // Arrange
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, new COSNumber(3));

        // Act
        PDFunction pdfFunction = PDFunction.create(functionDictionary);

        // Assert
        assertNotNull(pdfFunction);
        assertTrue(pdfFunction instanceof PDFunctionType3, "Expected PDFunctionType3 instance");
    }

    @Test
    void testCreateFunctionType4() throws IOException {
        // Arrange
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, new COSNumber(4));

        // Act
        PDFunction pdfFunction = PDFunction.create(functionDictionary);

        // Assert
        assertNotNull(pdfFunction);
        assertTrue(pdfFunction instanceof PDFunctionType4, "Expected PDFunctionType4 instance");
    }

    @Test
    void testCreateWithInvalidType() {
        // Arrange
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, new COSNumber(99)); // Invalid type

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDFunction.create(functionDictionary);
        });
        assertEquals("Error: Unknown function type 99", exception.getMessage());
    }

    @Test
    void testCreateWithNonDictionary() {
        // Arrange
        COSBase nonDictionaryFunction = new COSBase() {
            // Implement necessary methods for COSBase if needed
        }; // Not a COSDictionary

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDFunction.create(nonDictionaryFunction);
        });
        assertEquals("Error: Function must be a Dictionary, but is COSBase", exception.getMessage());
    }
}