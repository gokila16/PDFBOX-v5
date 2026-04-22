package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.Matrix; // Assuming Matrix is the correct class to use
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDAbstractContentStream_drawImage_1_Test {

    private PDDocument document;
    private PDPage page;
    private PDPageContentStream contentStream;

    @BeforeEach
    public void setUp() throws IOException {
        document = new PDDocument();
        page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        contentStream = new PDPageContentStream(document, page);
    }

    @Test
    public void testDrawImageSuccessfully() throws IOException {
        // Arrange
        PDImageXObject image = PDImageXObject.createFromFile("path/to/image.jpg", document);
        Matrix transformationMatrix = new Matrix(1, 0, 0, 1, 100, 100); // Translate image to (100, 100)

        // Act
        contentStream.drawImage(image, transformationMatrix);

        // Assert
        // Since we cannot directly verify the internal state of the content stream,
        // we can check if no exceptions were thrown during the drawing process.
    }

    @Test
    public void testDrawImageThrowsExceptionInTextMode() {
        // Arrange
        PDImageXObject image = PDImageXObject.createFromFile("path/to/image.jpg", document);
        Matrix transformationMatrix = new Matrix(1, 0, 0, 1, 100, 100); // Translate image to (100, 100)

        // Act
        contentStream.beginText(); // Enter text mode
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.drawImage(image, transformationMatrix);
        });

        // Assert
        // Verify that the exception message is as expected
        assertEquals("Error: drawImage is not allowed within a text block.", exception.getMessage());
    }
}