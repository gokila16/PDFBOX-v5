package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;

public class PDVisibleSigBuilder_createSignatureRectangle_Test {

    @Test
    void createSignatureRectangle_validInputs_noExceptionThrown() throws IOException {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        PDDocument document = null;
        try {
            // Create a PDDocument and PDAcroForm to properly initialize PDSignatureField
            document = new PDDocument();
            PDAcroForm acroForm = new PDAcroForm(document);
            PDSignatureField signatureField = new PDSignatureField(acroForm);
            
            PDVisibleSignDesigner properties = new PDVisibleSignDesigner((java.io.InputStream)null);
            properties.xAxis(10f);
            properties.yAxis(20f);
            properties.width(100f);
            properties.height(50f);

            // Assertions
            Assertions.assertDoesNotThrow(() -> instance.createSignatureRectangle(signatureField, properties));
        } finally {
            if (document != null) {
                document.close(); // Ensure the document is closed
            }
        }
    }
}