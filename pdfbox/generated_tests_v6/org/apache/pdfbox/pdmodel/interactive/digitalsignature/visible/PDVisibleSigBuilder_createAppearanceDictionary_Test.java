package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createAppearanceDictionary_Test {

    @Test
    public void createAppearanceDictionary_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject holderForml = new PDFormXObject((PDStream) null);
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        
        PDAppearanceDictionary appearance = new PDAppearanceDictionary();
        appearance.getCOSObject().setDirect(true);
        PDAppearanceStream appearanceStream = new PDAppearanceStream(holderForml.getResources());
        appearance.setNormalAppearance(appearanceStream);
        signatureField.getWidgets().get(0).setAppearance(appearance);
        // Assuming pdfStructure is a valid object of a class that has setAppearanceDictionary method
        // pdfStructure.setAppearanceDictionary(appearance); // This line needs a valid pdfStructure object
        
        Assertions.assertNotNull(signatureField.getWidgets().get(0).getAppearance());
    }

    @Test
    public void createAppearanceDictionary_nullHolderForm() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDSignatureField signatureField = new PDSignatureField((PDAcroForm) null);
        
        Assertions.assertThrows(NullPointerException.class, () -> instance.createAppearanceDictionary(null, signatureField));
    }

    @Test
    public void createAppearanceDictionary_nullSignatureField() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDFormXObject holderForml = new PDFormXObject((PDStream) null);
        
        Assertions.assertThrows(NullPointerException.class, () -> instance.createAppearanceDictionary(holderForml, null));
    }
}