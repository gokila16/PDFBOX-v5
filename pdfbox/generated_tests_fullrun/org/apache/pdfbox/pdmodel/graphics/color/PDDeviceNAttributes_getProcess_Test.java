package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNProcess;

public class PDDeviceNAttributes_getProcess_Test {

    @Test
    public void getProcessReturnsNullWhenProcessEntryIsMissing() throws Exception {
        // Scenario: The internal dictionary of PDDeviceNAttributes does not contain the COSName.PROCESS entry.
        // Covers branches: Branch 1 (true path: return null)
        // Setup:
        PDDeviceNAttributes instance = new PDDeviceNAttributes();
        // The no-arg constructor of PDDeviceNAttributes initializes an empty COSDictionary internally.
        // Therefore, dictionary.getCOSDictionary(COSName.PROCESS) will return null.
        // Method calls:
        PDDeviceNProcess result = instance.getProcess();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getProcessReturnsPDDeviceNProcessWhenProcessEntryExists() throws Exception {
        // Scenario: The internal dictionary of PDDeviceNAttributes contains a COSDictionary for COSName.PROCESS.
        // Covers branches: Branch 1 (false path: return new PDDeviceNProcess(process))
        // Setup:
        // Assumption: To achieve full branch coverage as required by Rule 11, it is assumed that PDDeviceNAttributes
        // has a public constructor `PDDeviceNAttributes(COSDictionary dictionary)` which allows initializing the
        // instance with a specific dictionary. This is a common pattern in PDFBox for PD-layer objects wrapping
        // COS-layer objects, and is necessary because the provided receiver construction
        // `PDDeviceNAttributes instance = new PDDeviceNAttributes();` only allows testing the `null` return path.
        COSDictionary processDict = new COSDictionary();
        COSDictionary attributesDict = new COSDictionary();
        attributesDict.setItem(COSName.PROCESS, processDict);
        PDDeviceNAttributes instance = new PDDeviceNAttributes(attributesDict); // Assumed constructor
        // Method calls:
        PDDeviceNProcess result = instance.getProcess();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDDeviceNProcess);
        // Cannot assert exact equality with an expected PDDeviceNProcess instance due to constructor restrictions
        // on PDDeviceNProcess in test code (Rule 1a).
    }
}