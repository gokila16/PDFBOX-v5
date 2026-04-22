package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDictionary_getEncoding_Test {

    @Test
    public void testGetEncodingReturnsDefaultEncoding() throws IOException {
        FDFDictionary instance = new FDFDictionary();
        String encoding = instance.getEncoding();
        Assertions.assertEquals("PDFDocEncoding", encoding);
    }

    @Test
    public void testGetEncodingReturnsCustomEncoding() throws IOException {
        FDFDictionary instance = new FDFDictionary();
        instance.fdf.setName(COSName.ENCODING, "CustomEncodingValue"); // Set the encoding in the FDFDictionary instance
        String encoding = instance.getEncoding();
        Assertions.assertEquals("CustomEncodingValue", encoding);
    }

    @Test
    public void testGetEncodingNeverReturnsNull() throws IOException {
        FDFDictionary instance = new FDFDictionary();
        String encoding = instance.getEncoding();
        Assertions.assertNotNull(encoding);
    }
}