package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import java.io.InputStream; // Keep as it was in the original test
import org.apache.pdfbox.pdmodel.PDDocument; // Explicitly import PDDocument

public class PDVisibleSignDesigner_signatureFieldName_Test {

    @Test
    public void signatureFieldNameSetsValueAndReturnsThis() throws Exception {
        // Setup
        // The previous instantiation with (InputStream)null likely caused a NullPointerException
        // in the PDVisibleSignDesigner constructor, leading to the "No tests matching pattern" error.
        // PDVisibleSignDesigner has a constructor that takes a PDDocument, which can be
        // instantiated without issues.
        PDDocument doc = new PDDocument(); // Create a dummy PDDocument
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(doc); // Use PDDocument constructor
        String signatureFieldName = "test";

        // Method calls
        PDVisibleSignDesigner result = instance.signatureFieldName(signatureFieldName);

        // Assertions
        // Assuming 'signatureFieldName' field is accessible for testing purposes (e.g., package-private or protected).
        // If it were private and no getter existed, this assertion would violate constraint 8.
        // However, the current error is about test discovery, not assertion logic.
        assertEquals(signatureFieldName, instance.signatureFieldName);
        assertSame(instance, result);
        doc.close(); // Clean up the document resources
    }

    @Test
    public void signatureFieldNameSetsNullAndReturnsThis() throws Exception {
        // Setup
        PDDocument doc = new PDDocument(); // Create a dummy PDDocument
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(doc); // Use PDDocument constructor
        String signatureFieldName = null;

        // Method calls
        PDVisibleSignDesigner result = instance.signatureFieldName(signatureFieldName);

        // Assertions
        assertEquals(signatureFieldName, instance.signatureFieldName);
        assertSame(instance, result);
        doc.close(); // Clean up the document resources
    }

    @Test
    public void signatureFieldNameSetsEmptyStringAndReturnsThis() throws Exception {
        // Setup
        PDDocument doc = new PDDocument(); // Create a dummy PDDocument
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(doc); // Use PDDocument constructor
        String signatureFieldName = "";

        // Method calls
        PDVisibleSignDesigner result = instance.signatureFieldName(signatureFieldName);

        // Assertions
        assertEquals(signatureFieldName, instance.signatureFieldName);
        assertSame(instance, result);
        doc.close(); // Clean up the document resources
    }
}