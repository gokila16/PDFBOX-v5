package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class LegacyPDFStreamEngine_processPage_Test {

    private LegacyPDFStreamEngine legacyPDFStreamEngine;

    @BeforeEach
    public void setUp() {
        legacyPDFStreamEngine = new LegacyPDFStreamEngine();
    }

    @Test
    public void testProcessPage_WithZeroCropBox() throws IOException {
        // Arrange
        PDPage testPage = new PDPage();
        testPage.setCropBox(new PDRectangle(0, 0, 100, 100)); // CropBox with lower left corner at (0,0)

        // Act
        legacyPDFStreamEngine.processPage(testPage);

        // Assert
        // Since we cannot check the translate matrix, we will just ensure that no exceptions are thrown
    }

    @Test
    public void testProcessPage_WithNonZeroCropBox() throws IOException {
        // Arrange
        PDPage testPage = new PDPage();
        testPage.setCropBox(new PDRectangle(10, 20, 100, 100)); // CropBox with lower left corner at (10,20)

        // Act
        legacyPDFStreamEngine.processPage(testPage);

        // Assert
        // Again, we cannot check the translate matrix, so we will just ensure that no exceptions are thrown
    }
}