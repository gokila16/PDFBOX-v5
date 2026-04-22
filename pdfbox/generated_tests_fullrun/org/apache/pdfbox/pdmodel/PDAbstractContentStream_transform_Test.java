package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.util.Matrix;

public class PDAbstractContentStream_transform_Test {

    @Test
    void transformThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        instance.beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.transform(matrix));
        
        // Clean up resources
        _doc_instance.close();
    }

    @Test
    void transformSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        // inTextMode is false by default for a new PDPageContentStream instance

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.transform(matrix));

        // Clean up resources
        _doc_instance.close();
    }
}