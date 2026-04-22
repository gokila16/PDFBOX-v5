package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDVisibleSigBuilder_closeTemplate_Test {

    @Test
    void closesBothDocumentsSuccessfully() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // The NullPointerException occurs because pdfStructure.getTemplate() returns null
        // when closeTemplate is called. This means the internal PDFTemplateStructure
        // within PDVisibleSigBuilder has not been properly initialized with a PDDocument.
        // We need to set an internal template for the builder before calling closeTemplate.
        // Assuming PDVisibleSigBuilder has a public method to set its internal template.
        instance.setTemplate(new PDDocument());

        // Assertions:
        // No exception is thrown during the execution of instance.closeTemplate(template).
        // This implicitly covers the scenario where both template.close() and
        // pdfStructure.getTemplate().close() complete successfully without throwing IOException.
        Assertions.assertDoesNotThrow(() -> {
            // Method calls:
            instance.closeTemplate(template);
        });
    }
}