package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEmbeddedFile_setMacCreator_Test {

    @Test
    public void setMacCreator_happyPath() throws IOException {
        PDEmbeddedFile instance = new PDEmbeddedFile((PDDocument) null);
        String macCreator = "test";
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        instance.setMacCreator(macCreator);
        params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertEquals("test", params.getString(COSName.MAC));
    }

    @Test
    public void setMacCreator_nullInput() throws Exception {
        PDEmbeddedFile instance = new PDEmbeddedFile((PDDocument) null);
        String macCreator = null;
        instance.setMacCreator(macCreator);
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertNull(params.getString(COSName.MAC));
    }

    @Test
    public void setMacCreator_emptyString() throws IOException {
        PDEmbeddedFile instance = new PDEmbeddedFile((PDDocument) null);
        String macCreator = "";
        instance.setMacCreator(macCreator);
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertEquals("", params.getString(COSName.MAC));
    }
}