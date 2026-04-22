package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDDocument_importPage_Test {

    private PDDocument testDocument;
    private PDPage sourcePage;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a new PDDocument and a source page for testing
        testDocument = new PDDocument();
        sourcePage = new PDPage();
        sourcePage.setMediaBox(new PDRectangle(0, 0, 100, 100));
        sourcePage.setCropBox(new PDRectangle(0, 0, 100, 100));
        sourcePage.setRotation(0);
    }

    @Test
    public void testImportPage() throws IOException {
        // Act: Import the source page into the test document
        PDPage importedPage = testDocument.importPage(sourcePage);

        // Assert: Verify that the imported page is not null
        assertNotNull(importedPage, "The imported page should not be null.");

        // Assert: Verify that the properties of the imported page match the source page
        PDRectangle sourceMediaBox = sourcePage.getMediaBox();
        PDRectangle importedMediaBox = importedPage.getMediaBox();
        assertEquals(sourceMediaBox.getLowerLeftX(), importedMediaBox.getLowerLeftX(), "The lower left X of the media box should match.");
        assertEquals(sourceMediaBox.getLowerLeftY(), importedMediaBox.getLowerLeftY(), "The lower left Y of the media box should match.");
        assertEquals(sourceMediaBox.getWidth(), importedMediaBox.getWidth(), "The width of the media box should match.");
        assertEquals(sourceMediaBox.getHeight(), importedMediaBox.getHeight(), "The height of the media box should match.");

        // Compare the properties of the crop box instead of the objects themselves
        PDRectangle sourceCropBox = sourcePage.getCropBox();
        PDRectangle importedCropBox = importedPage.getCropBox();
        assertEquals(sourceCropBox.getLowerLeftX(), importedCropBox.getLowerLeftX(), "The lower left X of the crop box should match.");
        assertEquals(sourceCropBox.getLowerLeftY(), importedCropBox.getLowerLeftY(), "The lower left Y of the crop box should match.");
        assertEquals(sourceCropBox.getWidth(), importedCropBox.getWidth(), "The width of the crop box should match.");
        assertEquals(sourceCropBox.getHeight(), importedCropBox.getHeight(), "The height of the crop box should match.");

        assertEquals(sourcePage.getRotation(), importedPage.getRotation(), "The rotation of the imported page should match the source page.");
    }
}