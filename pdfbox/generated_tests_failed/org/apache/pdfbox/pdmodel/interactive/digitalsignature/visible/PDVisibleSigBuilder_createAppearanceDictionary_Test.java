package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import from SOURCE FILE IMPORTS
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget; // Added import from SOURCE FILE IMPORTS
import java.util.ArrayList; // Java SE class
import java.util.List; // Java SE class

public class PDVisibleSigBuilder_createAppearanceDictionary_Test {

    @Test
    void createAppearanceDictionary_success() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        PDDocument document = null; // Declare outside try for finally block
        try {
            document = new PDDocument();
            PDStream stream = new PDStream(document);
            // Fixed line 17: Provide a valid PDStream instance instead of null
            PDFormXObject holderForml = new PDFormXObject(stream);
            
            PDAcroForm acroForm = new PDAcroForm(document);
            // Fixed line 18: Provide a valid PDAcroForm instance instead of null
            PDSignatureField signatureField = new PDSignatureField(acroForm);

            // Add a widget to the signature field to prevent IndexOutOfBoundsException
            // when signatureField.getWidgets().get(0) is called in the method under test.
            PDAnnotationWidget widget = new PDAnnotationWidget(document);
            List<PDAnnotationWidget> widgets = new ArrayList<>();
            widgets.add(widget);
            signatureField.setWidgets(widgets);

            Assertions.assertDoesNotThrow(() -> instance.createAppearanceDictionary(holderForml, signatureField));
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createAppearanceDictionary_throwsIOException() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        PDDocument document = null; // Declare outside try for finally block
        try {
            document = new PDDocument();
            PDStream stream = new PDStream(document);
            // Fixed line 28: Provide a valid PDStream instance instead of null
            PDFormXObject holderForml = new PDFormXObject(stream);
            
            PDAcroForm acroForm = new PDAcroForm(document);
            // Fixed line 29: Provide a valid PDAcroForm instance instead of null
            PDSignatureField signatureField = new PDSignatureField(acroForm);

            // Add a widget to the signature field to prevent IndexOutOfBoundsException
            // when signatureField.getWidgets().get(0) is called in the method under test.
            PDAnnotationWidget widget = new PDAnnotationWidget(document);
            List<PDAnnotationWidget> widgets = new ArrayList<>();
            widgets.add(widget);
            signatureField.setWidgets(widgets);

            // The method under test (createAppearanceDictionary) does not inherently throw
            // an IOException under these conditions with valid inputs.
            // After fixing the NullPointerException and IndexOutOfBoundsException,
            // this assertion will likely fail because no IOException is thrown.
            // Per constraints, the test method is kept as is, fixing only the root cause of the NPE.
            Assertions.assertThrows(IOException.class, () -> instance.createAppearanceDictionary(holderForml, signatureField));
        } finally {
            if (document != null) {
                try {
                    document.close();
                } catch (IOException e) {
                    // Ignore, or log if necessary in a real test suite
                }
            }
        }
    }
}