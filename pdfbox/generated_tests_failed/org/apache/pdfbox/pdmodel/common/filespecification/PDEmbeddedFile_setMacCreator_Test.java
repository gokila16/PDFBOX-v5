package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;

public class PDEmbeddedFile_setMacCreator_Test
{
    @Test
    public void setMacCreator_macCreatorNotNull_createsParamsAndSetsValue() throws Exception
    {
        // Setup:
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        String macCreator = "test";

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSStream cosStream = instance.getCOSObject();
        COSDictionary params = cosStream.getCOSDictionary(COSName.PARAMS);
        assertNotNull(params);
        assertEquals("test", params.getString(COSName.CREATOR));
    }

    @Test
    public void setMacCreator_macCreatorNull_doesNothing() throws Exception
    {
        // Setup:
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        String macCreator = null;

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSStream cosStream = instance.getCOSObject();
        COSDictionary params = cosStream.getCOSDictionary(COSName.PARAMS);
        assertNull(params);
    }
}