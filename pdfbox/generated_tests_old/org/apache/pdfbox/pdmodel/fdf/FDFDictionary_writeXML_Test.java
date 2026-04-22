package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;

import java.io.StringWriter;
import java.io.Writer;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFDictionary_writeXML_Test {

    @Test
    void testWriteXML_withNoFileSpecification() throws IOException {
        // Arrange
        FDFDictionary fdfDictionary = new FDFDictionary();
        StringWriter stringWriter = new StringWriter();

        // Act
        fdfDictionary.writeXML(stringWriter);

        // Assert
        assertEquals("", stringWriter.toString());
    }

    @Test
    void testWriteXML_withFileSpecification() throws IOException {
        // Arrange
        FDFDictionary fdfDictionary = new FDFDictionary();
        StringWriter stringWriter = new StringWriter();

        // Create a PDFileSpecification instance (assuming a constructor or factory method exists)
        PDFileSpecification fileSpec = PDFileSpecification.createFS("example.pdf"); // Replace with actual method to create a PDFileSpecification

        // Set the file specification
        fdfDictionary.setFileSpecification(fileSpec); // Assuming setFileSpecification method exists

        // Act
        fdfDictionary.writeXML(stringWriter);

        // Assert
        String expectedOutput = "<f href=\"example.pdf\" />\n";
        assertEquals(expectedOutput, stringWriter.toString());
    }
}