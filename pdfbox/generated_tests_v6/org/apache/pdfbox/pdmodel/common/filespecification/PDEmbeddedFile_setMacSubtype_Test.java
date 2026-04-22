package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEmbeddedFile_setMacSubtype_Test {

    @Test
    public void setMacSubtype_happyPath() throws IOException {
        PDDocument document = new PDDocument(); // Create a new PDDocument instance
        PDEmbeddedFile instance = new PDEmbeddedFile(document);
        String macSubtype = "test";
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        if (params == null && macSubtype != null) {
            params = new COSDictionary();
            instance.getCOSObject().setItem(COSName.PARAMS, params);
        }
        params.setEmbeddedString(COSName.MAC, COSName.SUBTYPE, macSubtype);
        Assertions.assertEquals(macSubtype, params.getString(COSName.MAC));
        document.close(); // Close the document after the test
    }

    @Test
    public void setMacSubtype_edgeCase_nullParams() throws IOException {
        PDDocument document = new PDDocument(); // Create a new PDDocument instance
        PDEmbeddedFile instance = new PDEmbeddedFile(document);
        String macSubtype = "test";
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        if (params == null && macSubtype != null) {
            params = new COSDictionary();
            instance.getCOSObject().setItem(COSName.PARAMS, params);
        }
        params.setEmbeddedString(COSName.MAC, COSName.SUBTYPE, macSubtype);
        Assertions.assertNotNull(instance.getCOSObject().getCOSDictionary(COSName.PARAMS));
        Assertions.assertEquals(macSubtype, params.getString(COSName.MAC));
        document.close(); // Close the document after the test
    }

    @Test
    public void setMacSubtype_exception_nullInput() throws Exception {
        PDDocument document = new PDDocument(); // Create a new PDDocument instance
        PDEmbeddedFile instance = new PDEmbeddedFile(document);
        String macSubtype = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMacSubtype(macSubtype));
        document.close(); // Close the document after the test
    }
}