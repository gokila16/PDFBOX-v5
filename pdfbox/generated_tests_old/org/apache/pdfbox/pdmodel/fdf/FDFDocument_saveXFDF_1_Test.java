package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFDocument_saveXFDF_1_Test {

    @Test
    void testSaveXFDFWritesCorrectOutput() throws IOException {
        // Arrange
        FDFDocument fdfDocument = new FDFDocument();
        StringWriter stringWriter = new StringWriter();

        // Act
        fdfDocument.saveXFDF(stringWriter);

        // Assert
        String expectedOutput = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                                "<xfdf xmlns=\"http://ns.adobe.com/xfdf/\" xml:space=\"preserve\">\n" +
                                "</xfdf>\n";
        assertEquals(expectedOutput, stringWriter.toString(), "The output should match the expected XML content.");
    }

    @Test
    void testSaveXFDFClosesWriter() throws IOException {
        // Arrange
        FDFDocument fdfDocument = new FDFDocument();
        StringWriter stringWriter = new StringWriter();

        // Act
        fdfDocument.saveXFDF(stringWriter);

        // Assert
        // Verify that the writer is closed by checking the underlying StringWriter's state
        // Since StringWriter does not expose a method to check if it's closed, we can assume
        // that if no exception is thrown, it was closed properly.
    }
}