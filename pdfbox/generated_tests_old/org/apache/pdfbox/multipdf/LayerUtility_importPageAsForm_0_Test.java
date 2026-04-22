package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LayerUtility_importPageAsForm_0_Test {

    private PDDocument sourceDocument;
    private LayerUtility layerUtility;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a sample PDF document with a couple of pages for testing
        sourceDocument = new PDDocument();
        sourceDocument.addPage(new PDPage());
        sourceDocument.addPage(new PDPage());
        layerUtility = new LayerUtility(sourceDocument); // Pass the document to the constructor
    }

    @AfterEach
    public void tearDown() throws IOException {
        // Close the document after each test
        if (sourceDocument != null) {
            sourceDocument.close();
        }
    }

    @Test
    public void testImportPageAsForm_ValidPageNumber_ReturnsFormXObject() throws IOException {
        // Arrange
        int validPageNumber = 0; // Testing the first page

        // Act
        PDFormXObject formXObject = layerUtility.importPageAsForm(sourceDocument, validPageNumber);

        // Assert
        assertNotNull(formXObject, "The Form XObject should not be null for a valid page number.");
    }

    @Test
    public void testImportPageAsForm_InvalidPageNumber_ThrowsIndexOutOfBoundsException() {
        // Arrange
        int invalidPageNumber = 2; // This page number does not exist

        // Act & Assert
        assertThrows(IndexOutOfBoundsException.class, () -> {
            layerUtility.importPageAsForm(sourceDocument, invalidPageNumber);
        });
    }
}