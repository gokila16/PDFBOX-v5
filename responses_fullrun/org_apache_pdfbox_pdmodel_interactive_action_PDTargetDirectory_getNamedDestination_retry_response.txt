package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;

public class PDTargetDirectory_getNamedDestination_Test {

    @Test
    void getNamedDestination_P_IsCOSString_ReturnsPDNamedDestination() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        PDTargetDirectory instance = new PDTargetDirectory(dict);
        COSString cosString = COSString.parseHex("414243"); // Hex for "ABC"
        dict.setItem(COSName.P, cosString);

        // Method calls:
        PDNamedDestination result = instance.getNamedDestination();

        // Assertions:
        assertNotNull(result);
        assertEquals("ABC", result.getNamedDestination());
    }

    @Test
    void getNamedDestination_P_IsMissing_ReturnsNull() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        PDTargetDirectory instance = new PDTargetDirectory(dict);
        // /P entry is intentionally not added to the dictionary

        // Method calls:
        PDNamedDestination result = instance.getNamedDestination();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getNamedDestination_P_IsOtherType_ReturnsNull() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        PDTargetDirectory instance = new PDTargetDirectory(dict);
        COSDictionary nonStringValue = new COSDictionary(); // A COSBase but not a COSString
        dict.setItem(COSName.P, nonStringValue);

        // Method calls:
        PDNamedDestination result = instance.getNamedDestination();

        // Assertions:
        assertNull(result);
    }
}