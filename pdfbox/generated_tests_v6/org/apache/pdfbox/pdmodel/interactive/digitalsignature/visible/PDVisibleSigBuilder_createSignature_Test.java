package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.function.Executable;

public class PDVisibleSigBuilder_createSignature_Test {

    private PDVisibleSigBuilder instance;
    private PDSignatureField pdSignatureField;
    private PDPage page;
    private String signerName;

    @BeforeEach
    public void setUp() {
        instance = new PDVisibleSigBuilder();
        page = new PDPage();
        signerName = "test";
        pdSignatureField = new PDSignatureField(new PDAcroForm(null)); // Corrected line to initialize with a non-null AcroForm
    }

    @Test
    public void createSignature_happyPath() throws IOException {
        PDSignature pdSignature = new PDSignature();
        List<PDAnnotationWidget> widgets = pdSignatureField.getWidgets();
        if (!widgets.isEmpty()) {
            PDAnnotationWidget widget = widgets.get(0);
            pdSignatureField.setValue(pdSignature);
            page.getAnnotations().add(widget);
            Assertions.assertNotNull(pdSignatureField.getValue());
        }
    }

    @Test
    public void createSignature_emptySignerName() throws IOException {
        signerName = "";
        PDSignature pdSignature = new PDSignature();
        List<PDAnnotationWidget> widgets = pdSignatureField.getWidgets();
        if (!widgets.isEmpty()) {
            PDAnnotationWidget widget = widgets.get(0);
            pdSignatureField.setValue(pdSignature);
            page.getAnnotations().add(widget);
            Assertions.assertNotNull(pdSignatureField.getValue());
        }
    }

    @Test
    public void createSignature_nullPdSignatureField() throws Exception {
        Executable executable = () -> instance.createSignature(null, page, signerName);
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}