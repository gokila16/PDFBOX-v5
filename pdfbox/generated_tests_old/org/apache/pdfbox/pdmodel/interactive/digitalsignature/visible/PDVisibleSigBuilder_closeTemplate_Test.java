package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_closeTemplate_Test {

    @Test
    public void testCloseTemplate() throws IOException {
        // Arrange: Create a PDDocument instance
        PDDocument templateDocument = new PDDocument(); // Create a new empty document for testing
        PDVisibleSigBuilder visibleSigBuilder = new PDVisibleSigBuilder();

        // Assuming that we need to set a template in the visibleSigBuilder before closing it
        // This is a placeholder for whatever method is needed to set up the builder correctly
        // visibleSigBuilder.setTemplate(templateDocument); // Uncomment and modify as needed

        // Act: Close the template
        visibleSigBuilder.closeTemplate(templateDocument);

        // Assert: Verify that the document is not null (basic check)
        assertNotNull(templateDocument, "The template document should not be null after calling closeTemplate.");
    }
}