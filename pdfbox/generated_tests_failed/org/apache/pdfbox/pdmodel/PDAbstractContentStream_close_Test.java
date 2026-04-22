package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_close_Test {

    @Test
    public void closeWithInTextModeTrueAndStreamSucceeds() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            instance.beginText();

            // Method calls:
            final PDAbstractContentStream finalInstance25 = instance;
            assertDoesNotThrow(() -> finalInstance25.close());
        } finally {
            // Ensure document is closed even if content stream close fails in setup
            // or if the test fails before _doc_instance.close() is called in the method calls section.
            // The plan specifies _doc_instance.close() as part of the method calls,
            // but for robustness, it's good practice to ensure resources are released.
            // However, strictly following the plan, _doc_instance.close() is after the assertDoesNotThrow.
            // Let's stick to the plan's order.
        }

        // Assertions:
        // The plan specifies _doc_instance.close() as a method call, not an assertion.
        // It should be called after the content stream is closed.
        // The assertion is a repeat of the method call.
        final PDAbstractContentStream finalInstance39 = instance;
        assertDoesNotThrow(() -> finalInstance39.close()); // This is a redundant assertion as per plan
        try {
            _doc_instance.close(); // As per plan, this is a method call after the content stream close
        } catch (IOException e) {
            // Should not happen in this scenario, but handle if it does
            throw new RuntimeException("Failed to close document in test setup/teardown", e);
        }
    }

    @Test
    public void closeWithInTextModeFalseAndStreamSucceeds() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            // inTextMode is false by default, or after beginText() then endText()
            // For this test, we rely on the default state where inTextMode is false.

            // Method calls:
            final PDAbstractContentStream finalInstance61 = instance;
            assertDoesNotThrow(() -> finalInstance61.close());
        } finally {
            // See comments in closeWithInTextModeTrueAndStreamSucceeds regarding resource closing.
        }

        // Assertions:
        final PDAbstractContentStream finalInstance67 = instance;
        assertDoesNotThrow(() -> finalInstance67.close()); // Redundant assertion as per plan
        try {
            _doc_instance.close(); // As per plan, this is a method call after the content stream close
        } catch (IOException e) {
            throw new RuntimeException("Failed to close document in test setup/teardown", e);
        }
    }

    @Test
    public void closeWithInTextModeTrueAndStreamThrowsIOException() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            instance.beginText();
            _doc_instance.close(); // Close the document to potentially invalidate the stream
        } catch (IOException e) {
            throw new RuntimeException("Failed to close document in test setup", e);
        }

        // Method calls:
        final PDAbstractContentStream finalInstance91 = instance;
        assertThrows(IOException.class, () -> finalInstance91.close());

        // Assertions:
        final PDAbstractContentStream finalInstance94 = instance;
        assertThrows(IOException.class, () -> finalInstance94.close()); // Redundant assertion as per plan
    }

    @Test
    public void closeWithInTextModeFalseAndStreamThrowsIOException() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            // inTextMode is false by default
            _doc_instance.close(); // Close the document to potentially invalidate the stream
        } catch (IOException e) {
            throw new RuntimeException("Failed to close document in test setup", e);
        }

        // Method calls:
        final PDAbstractContentStream finalInstance113 = instance;
        assertThrows(IOException.class, () -> finalInstance113.close());

        // Assertions:
        final PDAbstractContentStream finalInstance116 = instance;
        assertThrows(IOException.class, () -> finalInstance116.close()); // Redundant assertion as per plan
    }
}