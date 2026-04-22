package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;

public class FDFDictionary_getEncoding_Test
{
    @Test
    void getEncoding_encodingNotPresent() throws Exception
    {
        // Scenario: Verifies that if the ENCODING entry is not present in the FDF dictionary, the default "PDFDocEncoding" is returned.
        // Covers branches: Branch 1 (true path)
        // Setup: FDFDictionary instance = new FDFDictionary();
        FDFDictionary instance = new FDFDictionary();

        // Method calls:
        String result = instance.getEncoding();

        // Assertions:
        Assertions.assertEquals("PDFDocEncoding", result);
    }

    @Test
    void getEncoding_encodingPresent() throws Exception
    {
        // Scenario: Verifies that if the ENCODING entry is present in the FDF dictionary, its value is returned.
        // Covers branches: Branch 1 (false path)
        // Setup:
        //   FDFDictionary instance = new FDFDictionary();
        //   instance.setName(COSName.ENCODING, "UTF-8");
        FDFDictionary instance = new FDFDictionary();
        instance.setName(COSName.ENCODING, "UTF-8");

        // Method calls:
        String result = instance.getEncoding();

        // Assertions:
        Assertions.assertEquals("UTF-8", result);
    }
}