package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.PDDocument; // Required for PDAcroForm constructor, implicitly needed by the plan's setup

public class PDVisibleSigBuilder_createAcroFormDictionary_Test {

    @Test
    void createAcroFormDictionary_happyPath_noException() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // PDAcroForm constructor requires a PDDocument. The plan specifies /* PDDocument */null.
        // As per Rule 9, if not overloaded, bare null is fine.
        // However, to be absolutely safe and explicit about the type intended by the comment,
        // and given that PDDocument is a class, casting null to PDDocument is the most robust interpretation.
        // Adding PDDocument import as it's implicitly required for the cast.
        PDAcroForm acroForm = new PDAcroForm((PDDocument) null);
        // PDSignatureField constructor requires a PDAcroForm. The plan specifies /* PDAcroForm */null.
        // The previous error indicated that PDSignatureField.getAcroForm() returned null,
        // which happened because it was constructed with a null PDAcroForm.
        // We should pass the 'acroForm' object we just created, which is a non-null PDAcroForm instance.
        PDSignatureField signatureField = new PDSignatureField(acroForm);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createAcroFormDictionary(acroForm, signatureField),
                "Method should not throw an IOException under normal circumstances.");
    }
}