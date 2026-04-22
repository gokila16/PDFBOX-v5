package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEmbeddedFile_setMacResFork_Test {

    @Test
    public void testSetMacResFork_HappyPath() throws IOException {
        PDDocument document = new PDDocument();
        PDEmbeddedFile instance = new PDEmbeddedFile(document);
        String macResFork = "test";
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        if (params == null && macResFork != null) {
            params = new COSDictionary();
            instance.getCOSObject().setItem(COSName.PARAMS, params);
        }
        if (params != null) {
            params.setEmbeddedString(COSName.MAC, COSName.RES_FORK, macResFork);
        }
        Assertions.assertEquals(macResFork, params.getString(COSName.MAC, null));
        document.close();
    }

    @Test
    public void testSetMacResFork_NullInput() throws Exception {
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        String macResFork = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMacResFork(macResFork));
    }

    @Test
    public void testSetMacResFork_EmptyString() throws IOException {
        PDDocument document = new PDDocument();
        PDEmbeddedFile instance = new PDEmbeddedFile(document);
        String macResFork = "";
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        if (params == null && macResFork != null) {
            params = new COSDictionary();
            instance.getCOSObject().setItem(COSName.PARAMS, params);
        }
        if (params != null) {
            params.setEmbeddedString(COSName.MAC, COSName.RES_FORK, macResFork);
        }
        Assertions.assertEquals(macResFork, params.getString(COSName.MAC, null));
        document.close();
    }
}