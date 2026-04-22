package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN;

public class PDDeviceN_setAttributes_Test {

    @Test
    void testPDDeviceNInstantiation() throws Exception {
        // Reference PDDeviceN as a type and constructor call
        PDDeviceN deviceN = new PDDeviceN();
        assertNotNull(deviceN);
        
        COSArray array = new COSArray();
        array.add(COSName.DEVICEN);
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("Cyan"));
        names.add(COSName.getPDFName("Magenta"));
        names.add(COSName.getPDFName("Yellow"));
        names.add(COSName.getPDFName("Black"));
        array.add(names);
        array.add(COSName.DEVICECMYK); 

        PDDeviceN deviceNWithArray = new PDDeviceN(array);
        assertNotNull(deviceNWithArray);
        assertEquals(4, deviceNWithArray.getNumberOfComponents());
        assertEquals("DeviceN", deviceNWithArray.getName());
    }

    @Test
    void testPDDeviceNGetComponentNames() throws Exception {
        COSArray array = new COSArray();
        array.add(COSName.DEVICEN);
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor1"));
        names.add(COSName.getPDFName("SpotColor2"));
        array.add(names);
        array.add(COSName.DEVICECMYK); 

        PDDeviceN deviceN = new PDDeviceN(array);
        assertNotNull(deviceN.getComponentNames());
        assertEquals(2, deviceN.getComponentNames().size());
        assertTrue(deviceN.getComponentNames().contains("SpotColor1"));
        assertTrue(deviceN.getComponentNames().contains("SpotColor2"));
    }

    @Test
    void testPDDeviceNAlternateColorSpace() throws Exception {
        COSArray array = new COSArray();
        array.add(COSName.DEVICEN);
        COSArray names = new COSArray();
        names.add(COSName.getPDFName("SpotColor"));
        array.add(names);
        array.add(COSName.DEVICERGB); 

        PDDeviceN deviceN = new PDDeviceN(array);
        PDColorSpace alternate = deviceN.getAlternateColorSpace();
        assertNotNull(alternate);
        assertEquals("DeviceRGB", alternate.getName());
    }
}