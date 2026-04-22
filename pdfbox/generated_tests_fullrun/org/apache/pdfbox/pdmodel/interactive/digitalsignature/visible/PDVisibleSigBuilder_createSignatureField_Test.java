package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;

public class PDVisibleSigBuilder_createSignatureField_Test {

    // Assuming PDVisibleSigBuilder is available in the classpath.
    // Its definition is not part of this test file as per hard rule 5.

    @Test
    void createSignatureFieldSuccessfully() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDAcroForm acroForm = new PDAcroForm(/* PDDocument */null);

        // Method calls and Assertions
        Assertions.assertDoesNotThrow(() -> instance.createSignatureField(acroForm));
    }
}