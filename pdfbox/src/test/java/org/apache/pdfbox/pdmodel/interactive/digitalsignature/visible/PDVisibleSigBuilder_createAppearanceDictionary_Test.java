package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;

public class PDVisibleSigBuilder_createAppearanceDictionary_Test {

    @Test
    public void throwsIOExceptionWhenAppearanceStreamCreationFails() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject holderForml = new PDFormXObject(/* PDStream */null);
        PDSignatureField signatureField = new PDSignatureField(/* PDAcroForm */null);
        Assertions.assertThrows(IOException.class, () -> instance.createAppearanceDictionary(holderForml, signatureField));
    }

    @Test
    public void throwsNullPointerExceptionWhenSignatureFieldIsNull() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject holderForml = new PDFormXObject(/* PDStream */null);
        PDSignatureField signatureField = (PDSignatureField) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.createAppearanceDictionary(holderForml, signatureField));
    }

    @Test
    public void throwsIndexOutOfBoundsExceptionWhenSignatureFieldWidgetsIsEmpty() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject holderForml = new PDFormXObject(/* PDStream */null);
        PDSignatureField signatureField = new PDSignatureField(/* PDAcroForm */null);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.createAppearanceDictionary(holderForml, signatureField));
    }
}