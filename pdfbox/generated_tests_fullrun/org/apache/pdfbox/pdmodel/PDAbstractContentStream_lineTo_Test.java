package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;

public class PDAbstractContentStream_lineTo_Test {

    @Test
    public void lineToThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            // Use try-with-resources to ensure 'instance' is effectively final and closed automatically
            try (PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance)) {
                float x = 0.0f;
                float y = 0.0f;
                instance.beginText();

                // Line 26: 'instance', 'x', and 'y' are now effectively final for the lambda
                Assertions.assertThrows(IllegalStateException.class, () -> instance.lineTo(x, y));
            } // 'instance' is automatically closed here
        } finally {
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }

    @Test
    public void lineToDoesNotThrowWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            // Use try-with-resources to ensure 'instance' is effectively final and closed automatically
            try (PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance)) {
                float x = 0.0f;
                float y = 0.0f;

                // Line 49: 'instance', 'x', and 'y' are now effectively final for the lambda
                Assertions.assertDoesNotThrow(() -> instance.lineTo(x, y));
            } // 'instance' is automatically closed here
        } finally {
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }
}