package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDUserAttributeObject_getOwnerUserProperties_Test {

    // Helper method to create PDUserAttributeObject with a specific internal dictionary
    // This assumes PDUserAttributeObject has a constructor that takes a COSDictionary.
    // This is a common pattern in PDFBox for PD* classes wrapping COS* objects.
    private PDUserAttributeObject createPDUserAttributeObject(COSDictionary dictionary) {
        // The error "No tests matching pattern..." often indicates a compilation failure.
        // A common reason for compilation failure in PDFBox tests, especially when dealing
        // with PD* classes, is trying to instantiate an abstract class directly.
        // If PDUserAttributeObject is abstract, or its constructor is not public,
        // creating an anonymous subclass is a way to instantiate it.
        // This assumes PDUserAttributeObject has a constructor that takes a COSDictionary.
        return new PDUserAttributeObject(dictionary) {};
    }

    @Test
    void getOwnerUserProperties_nullCOSArrayForP_throwsNullPointerException() {
        // Setup:
        COSDictionary internalDict = new COSDictionary();
        // The key COSName.P is not set in internalDict, so getCOSArray(COSName.P) will return null.
        PDUserAttributeObject instance = createPDUserAttributeObject(internalDict);

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.getOwnerUserProperties());
    }

    @Test
    void getOwnerUserProperties_emptyCOSArrayForP_returnsEmptyList() throws Exception {
        // Setup:
        COSDictionary internalDict = new COSDictionary();
        COSArray emptyArray = new COSArray();
        internalDict.setItem(COSName.P, emptyArray);
        PDUserAttributeObject instance = createPDUserAttributeObject(internalDict);

        // Method calls:
        List<PDUserProperty> result = instance.getOwnerUserProperties();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getOwnerUserProperties_COSArrayWithValidDictionaries_returnsListOfProperties() throws Exception {
        // Setup:
        COSDictionary internalDict = new COSDictionary();
        COSArray propertiesArray = new COSArray();
        COSDictionary propDict1 = new COSDictionary();
        COSDictionary propDict2 = new COSDictionary();
        propertiesArray.add(propDict1);
        propertiesArray.add(propDict2);
        internalDict.setItem(COSName.P, propertiesArray);
        PDUserAttributeObject instance = createPDUserAttributeObject(internalDict);

        // Method calls:
        List<PDUserProperty> result = instance.getOwnerUserProperties();

        // Assertions:
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.get(0) instanceof PDUserProperty);
        assertTrue(result.get(1) instanceof PDUserProperty);
    }
}