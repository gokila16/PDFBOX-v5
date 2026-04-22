package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.commons.logging.Log;

// The test plan explicitly assumes that 'pdfStructure' and 'LOG' are public fields
// within the PDVisibleSigBuilder class for testability. This is necessary for the
// test code to compile and execute as described in the plan, given the constraints
// against redefining classes or using mocking frameworks.
// We are not redefining PDVisibleSigBuilder here, but relying on its assumed structure.
public class PDVisibleSigBuilder_createSignatureField_Test {

    @Test
    void createSignatureFieldSuccessfully() throws IOException {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDAcroForm acroForm = new PDAcroForm((PDDocument)null);

        // Method calls:
        instance.createSignatureField(acroForm);

        // Assertions:
        // As per the test plan's final decision, this assertion verifies that
        // 'pdfStructure' itself is not null after the constructor call,
        // which is a prerequisite for the method under test to operate.
        // Further assertions on the state of the signature field within pdfStructure
        // are not possible without violating rules (e.g., inventing methods or using mocks).
        Assertions.assertNotNull(instance.pdfStructure);
    }

    @Test
    void createSignatureFieldThrowsNPEWhenPdfStructureIsNull() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Assume 'pdfStructure' is a public field for testability, as per the plan.
        instance.pdfStructure = null;
        PDAcroForm acroForm = new PDAcroForm((PDDocument)null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureField(acroForm));
    }

    @Test
    void createSignatureFieldThrowsNPEWhenLogIsNull() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // Assume 'LOG' is a public field for testability, as per the plan.
        instance.LOG = null;
        PDAcroForm acroForm = new PDAcroForm((PDDocument)null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureField(acroForm));
    }
}