package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class LayerUtility_importPageAsForm_1_Test {

    private PDDocument sourceDocument;
    private PDPage sourcePage;
    private LayerUtility layerUtility;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize the LayerUtility and create a sample source document and page
        sourceDocument = new PDDocument();
        sourcePage = new PDPage(PDRectangle.A4);
        sourceDocument.addPage(sourcePage);
        layerUtility = new LayerUtility(sourceDocument); // Pass the sourceDocument to the constructor
    }

    @Test
    void testImportPageAsForm_createsFormXObjectWithCorrectProperties() throws IOException {
        // Act: Import the page as a Form XObject
        PDFormXObject formXObject = layerUtility.importPageAsForm(sourceDocument, sourcePage);

        // Assert: Verify that the Form XObject is not null
        assertNotNull(formXObject, "The Form XObject should not be null.");

        // Assert: Verify that the bounding box of the Form XObject matches the source page's media box
        PDRectangle expectedBBox = sourcePage.getMediaBox();
        PDRectangle actualBBox = formXObject.getBBox();
        assertEquals(expectedBBox.getLowerLeftX(), actualBBox.getLowerLeftX(), "The lower left X of the BBox should match.");
        assertEquals(expectedBBox.getLowerLeftY(), actualBBox.getLowerLeftY(), "The lower left Y of the BBox should match.");
        assertEquals(expectedBBox.getUpperRightX(), actualBBox.getUpperRightX(), "The upper right X of the BBox should match.");
        assertEquals(expectedBBox.getUpperRightY(), actualBBox.getUpperRightY(), "The upper right Y of the BBox should match.");
    }

    // Clean up resources after tests
    @AfterEach
    void tearDown() throws IOException {
        if (sourceDocument != null) {
            sourceDocument.close();
        }
    }
}