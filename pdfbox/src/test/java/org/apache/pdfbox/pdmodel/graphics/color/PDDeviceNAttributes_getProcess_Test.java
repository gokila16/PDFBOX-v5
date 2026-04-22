package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNProcess;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNAttributes;

public class PDDeviceNAttributes_getProcess_Test {

    @Test
    public void getProcessReturnsNullWhenProcessEntryIsMissing() throws Exception {
        // Setup: PDDeviceNAttributes instance = new PDDeviceNAttributes();
        PDDeviceNAttributes instance = new PDDeviceNAttributes();

        // Method calls: PDDeviceNProcess result = instance.getProcess();
        PDDeviceNProcess result = instance.getProcess();

        // Assertions: assertNull(result);
        assertNull(result);
    }

    @Test
    public void getProcessReturnsPDDeviceNProcessWhenEntryExists() throws Exception {
        // Setup:
        // COSDictionary processDictionary = new COSDictionary();
        // PDDeviceNProcess expectedProcess = new PDDeviceNProcess(processDictionary);
        // PDDeviceNAttributes instance = new PDDeviceNAttributes();
        // instance.setProcess(expectedProcess);
        COSDictionary processDictionary = new COSDictionary();
        PDDeviceNProcess expectedProcess = new PDDeviceNProcess(processDictionary);
        PDDeviceNAttributes instance = new PDDeviceNAttributes();
        instance.setProcess(expectedProcess);

        // Method calls: PDDeviceNProcess result = instance.getProcess();
        PDDeviceNProcess result = instance.getProcess();

        // Assertions: assertNotNull(result);
        assertNotNull(result);
    }
}