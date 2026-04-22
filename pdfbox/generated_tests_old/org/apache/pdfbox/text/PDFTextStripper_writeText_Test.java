package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.junit.jupiter.api.Test;

import java.io.StringWriter;
import java.io.Writer;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDFTextStripper_writeText_Test {

    @Test
    public void testWriteText_ValidDocument_WritesExpectedText() throws IOException {
        // Arrange
        PDDocument testDocument = createTestDocumentWithText("Hello, PDFBox!");
        StringWriter outputWriter = new StringWriter();
        PDFTextStripper pdfTextStripper = new PDFTextStripper();

        // Act
        pdfTextStripper.writeText(testDocument, outputWriter);

        // Assert
        String writtenText = outputWriter.toString();
        assertEquals("Hello, PDFBox!", writtenText, "The written text should match the expected text.");
        
        // Clean up
        testDocument.close();
    }

    private PDDocument createTestDocumentWithText(String text) throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
            contentStream.beginText();
            // Use a different font that is available
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12); // Changed to HELVETICA_BOLD
            contentStream.newLineAtOffset(100, 700); // Position the text
            contentStream.showText(text);
            contentStream.endText();
        }

        return document;
    }
}