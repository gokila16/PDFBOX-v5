package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEmbeddedFile_setMacSubtype_Test {

    @Test
    void setMacSubtype_paramsInitiallyNull_macSubtypeNotNull() throws Exception {
        // Setup
        PDEmbeddedFile instance = new PDEmbeddedFile(/* PDDocument */null);

        // Method calls
        instance.setMacSubtype("test");

        // Assertions
        COSDictionary receiverCOSObject = (COSDictionary) instance.getCOSObject();
        // The method under test creates PARAMS and MAC, then sets SUBTYPE.
        // We retrieve the MAC dictionary using getDictionaryObject(COSName.PARAMS, COSName.MAC).
        // This method returns a COSBase, which we expect to be a COSDictionary.
        COSBase macDictBase = receiverCOSObject.getDictionaryObject(COSName.PARAMS, COSName.MAC);
        Assertions.assertNotNull(macDictBase);
        Assertions.assertTrue(macDictBase instanceof COSDictionary);
        COSDictionary macDict = (COSDictionary) macDictBase;
        // Now that we have the MAC dictionary, we can get the SUBTYPE string from it.
        String subtype = macDict.getString(COSName.SUBTYPE);
        Assertions.assertNotNull(subtype);
        Assertions.assertEquals("test", subtype);
    }

    @Test
    void setMacSubtype_paramsInitiallyNotNull_macSubtypeNotNull() throws Exception {
        // Setup
        PDEmbeddedFile instance = new PDEmbeddedFile(/* PDDocument */null);
        COSDictionary receiverCOSObject = (COSDictionary) instance.getCOSObject();
        COSDictionary existingParams = new COSDictionary();
        receiverCOSObject.setItem(COSName.PARAMS, existingParams);

        // Method calls
        instance.setMacSubtype("test");

        // Assertions
        // The method under test modifies the existing 'params' dictionary.
        // We retrieve the MAC dictionary from the main COSObject (which should contain the modified existingParams).
        COSBase macDictBase = receiverCOSObject.getDictionaryObject(COSName.PARAMS, COSName.MAC);
        Assertions.assertNotNull(macDictBase);
        Assertions.assertTrue(macDictBase instanceof COSDictionary);
        COSDictionary macDict = (COSDictionary) macDictBase;
        String subtype = macDict.getString(COSName.SUBTYPE);
        Assertions.assertNotNull(subtype);
        Assertions.assertEquals("test", subtype);
        //
        Assertions.assertEquals("test", subtype);
    }

    @Test
    void setMacSubtype_paramsInitiallyNull_macSubtypeNull() throws Exception {
        // Setup
        PDEmbeddedFile instance = new PDEmbeddedFile(/* PDDocument */null);
        // Initially, getCOSObject().getDictionaryObject(COSName.PARAMS, null) is expected to return null.

        // Method calls
        instance.setMacSubtype(null);

        // Assertions
        COSDictionary receiverCOSObject = (COSDictionary) instance.getCOSObject();
        // If macSubtype is null and params is initially null, params should not be created.
        COSBase paramsBase = receiverCOSObject.getDictionaryObject(COSName.PARAMS, (COSName) null);
        Assertions.assertNull(paramsBase);
    }

    @Test
    void setMacSubtype_paramsInitiallyNotNull_macSubtypeNull() throws Exception {
        // Setup
        PDEmbeddedFile instance = new PDEmbeddedFile(/* PDDocument */null);
        COSDictionary receiverCOSObject = (COSDictionary) instance.getCOSObject();
        COSDictionary existingParams = new COSDictionary();
        // Pre-populate existingParams with some MAC/SUBTYPE to ensure it's removed/nullified
        existingParams.setEmbeddedString(COSName.MAC, COSName.SUBTYPE, "initialValue");
        receiverCOSObject.setItem(COSName.PARAMS, existingParams);

        // Method calls
        instance.setMacSubtype(null);

        // Assertions
        // Verify that the 'params' dictionary is still the same object
        COSBase paramsBase = receiverCOSObject.getDictionaryObject(COSName.PARAMS, (COSName) null);
        Assertions.assertNotNull(paramsBase);
        Assertions.assertTrue(paramsBase instanceof COSDictionary);
        COSDictionary params = (COSDictionary) paramsBase;
        Assertions.assertSame(existingParams, params);

        // Verify that the 'SUBTYPE' within 'MAC' is now null.
        // setEmbeddedString with a null value for 'value' should effectively remove the entry.
        COSBase macDictBase = params.getDictionaryObject(COSName.MAC, (COSName) null);
        // The MAC dictionary itself should still exist if it was created or existed,
        // as setEmbeddedString(COSName.MAC, COSName.SUBTYPE, null) only targets SUBTYPE.
        Assertions.assertNotNull(macDictBase);
        Assertions.assertTrue(macDictBase instanceof COSDictionary);
        COSDictionary macDict = (COSDictionary) macDictBase;
        String subtype = macDict.getString(COSName.SUBTYPE); // getString(COSName key) returns null if not found
        Assertions.assertNull(subtype);
    }
}