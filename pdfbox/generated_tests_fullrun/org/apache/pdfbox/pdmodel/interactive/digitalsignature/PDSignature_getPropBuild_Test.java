package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDSignature_getPropBuild_Test {

    @Test
    public void getPropBuild_dictionaryPresent_returnsPDPropBuild() throws Exception {
        // Setup:
        COSDictionary innerDictionary = new COSDictionary();
        COSDictionary signatureDictionary = new COSDictionary();
        signatureDictionary.setItem(COSName.PROP_BUILD, innerDictionary);
        PDSignature signature = new PDSignature(signatureDictionary);

        // Method calls:
        PDPropBuild result = signature.getPropBuild();

        // Assertions:
        Assertions.assertNotNull(result);
    }

    @Test
    public void getPropBuild_dictionaryAbsent_returnsNull() throws Exception {
        // Setup:
        COSDictionary signatureDictionary = new COSDictionary();
        PDSignature signature = new PDSignature(signatureDictionary);

        // Method calls:
        PDPropBuild result = signature.getPropBuild();

        // Assertions:
        Assertions.assertNull(result);
    }
}