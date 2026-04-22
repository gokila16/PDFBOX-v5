package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PDVisibleSigBuilder_createSignatureField_Test {

    private PDVisibleSigBuilder instance;
    private static final Log LOG = LogFactory.getLog(PDVisibleSigBuilder_createSignatureField_Test.class);

    @BeforeEach
    public void setUp() {
        instance = new PDVisibleSigBuilder();
    }

    @Test
    public void createSignatureField_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        instance.createSignatureField(acroForm);
        Assertions.assertNotNull(acroForm.getCalcOrder());
        document.close();
    }

    @Test
    public void createSignatureField_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureField(null));
    }

    @Test
    public void createSignatureField_edgeCase() throws IOException {
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        instance.createSignatureField(acroForm);
        Assertions.assertNotNull(acroForm.getCalcOrder());
        document.close();
    }
}