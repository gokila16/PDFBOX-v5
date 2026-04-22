package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDExtendedGraphicsState;

public class PDExtendedGraphicsState_setOverprintMode_Test {

    @Test
    public void setOverprintModeWithNull() throws Exception {
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = (COSDictionary) instance.getCOSObject();
        dict.setInt(COSName.OPM, 1); // Pre-populate to ensure removal
        Integer overprintMode = null;
        
        // Method calls:
        instance.setOverprintMode(overprintMode);
        
        // Assertions:
        Assertions.assertNull(dict.getItem(COSName.OPM));
    }

    @Test
    public void setOverprintModeWithNonNull() throws Exception {
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = (COSDictionary) instance.getCOSObject();
        Integer overprintMode = 5;
        
        // Method calls:
        instance.setOverprintMode(overprintMode);
        
        // Assertions:
        COSNumber cosNumber = (COSNumber) dict.getItem(COSName.OPM);
        Assertions.assertNotNull(cosNumber);
        Assertions.assertEquals(5, cosNumber.intValue());
    }
}