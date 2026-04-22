package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList; // Added import for ArrayList
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;

public class PDVisibleSigBuilder_createSignature_Test {

    @Test
    void createSignatureWithSignerName() throws IOException {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        // Fix for NullPointerException: PDSignatureField requires a non-null PDAcroForm
        // and the method under test expects the PDSignatureField to have at least one widget.
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        PDSignatureField pdSignatureField = new PDSignatureField(acroForm);
        
        PDAnnotationWidget widget = new PDAnnotationWidget(new COSDictionary());
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        pdSignatureField.setWidgets(widgets);
        
        PDPage page = new PDPage();
        String signerName = "Test Signer";
        
        // The expectedWidget can now be directly the widget we created
        PDAnnotationWidget expectedWidget = widget;

        // Method calls:
        instance.createSignature(pdSignatureField, page, signerName);

        // Assertions:
        PDSignature actualSignature = pdSignatureField.getValue();
        Assertions.assertNotNull(actualSignature);
        
        // Clean up the document to prevent resource leaks
        document.close();
    }

    @Test
    void createSignatureWithoutSignerName() throws IOException {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        
        // Fix for NullPointerException: PDSignatureField requires a non-null PDAcroForm
        // and the method under test expects the PDSignatureField to have at least one widget.
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        PDSignatureField pdSignatureField = new PDSignatureField(acroForm);
        
        PDAnnotationWidget widget = new PDAnnotationWidget(new COSDictionary());
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        pdSignatureField.setWidgets(widgets);
        
        PDPage page = new PDPage();
        String signerName = "";
        
        // The expectedWidget can now be directly the widget we created
        PDAnnotationWidget expectedWidget = widget;

        // Method calls:
        instance.createSignature(pdSignatureField, page, signerName);

        // Assertions:
        PDSignature actualSignature = pdSignatureField.getValue();
        Assertions.assertNotNull(actualSignature);
        
        // Clean up the document to prevent resource leaks
        document.close();
    }
}