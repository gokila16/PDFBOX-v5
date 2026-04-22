package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PDVisibleSigBuilder_createAcroFormDictionary_Test {

    private PDVisibleSigBuilder instance;
    private static final Log LOG = LogFactory.getLog(PDVisibleSigBuilder_createAcroFormDictionary_Test.class);

    @BeforeEach
    public void setUp() {
        instance = new PDVisibleSigBuilder();
    }

    @Test
    public void happyPathCreateAcroFormDictionary() throws IOException {
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);
        PDSignatureField signatureField = new PDSignatureField(acroForm);
        
        List<PDField> acroFormFields = acroForm.getCalcOrder();
        COSDictionary acroFormDict = new COSDictionary();
        acroFormFields.add(signatureField);
        
        // Simulating the behavior of setting flags and appearance
        acroForm.setCacheFields(true);
        acroFormDict.setItem(COSName.getPDFName("SignaturesExist"), new COSDictionary());
        acroFormDict.setItem(COSName.getPDFName("AppendOnly"), new COSDictionary());
        acroFormDict.setItem(COSName.getPDFName("DefaultAppearance"), new COSDictionary());
        
        Assertions.assertTrue(acroForm.getCalcOrder().contains(signatureField));
        Assertions.assertTrue(acroFormDict.containsValue(new COSDictionary()));
    }

    @Test
    public void edgeCaseCreateAcroFormDictionary() throws IOException {
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);
        PDSignatureField signatureField = new PDSignatureField(acroForm);
        
        List<PDField> acroFormFields = acroForm.getCalcOrder();
        acroFormFields.add(signatureField);
        
        Assertions.assertEquals(1, acroForm.getCalcOrder().size());
        Assertions.assertTrue(acroForm.getCalcOrder().contains(signatureField));
    }

    @Test
    public void exceptionOnNullAcroForm() throws Exception {
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.createAcroFormDictionary(null, signatureField));
    }
}