package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_showTextWithPositioning_Test {

    @Test
    void testShowTextWithPositioningThrowsIllegalArgumentExceptionForInvalidType() throws IOException {
        // Receiver (declaring class instance):
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Parameter 1: Object[] textWithPositioningArray
        // Construct an array with an invalid type (e.g., Integer) to trigger IllegalArgumentException
        Object[] textWithPositioningArray = new Object[]{ "Hello", 10.0f, 123, "World" }; // 123 is an Integer, which is not allowed

        // Call beginText() to avoid IllegalStateException before calling showTextWithPositioning
        instance.beginText();

        // Assert that calling showTextWithPositioning with an invalid type throws IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            instance.showTextWithPositioning(textWithPositioningArray);
        });

        // End the text block
        instance.endText();
        
        // Close resources
        instance.close();
        _doc_instance.close();
    }
}