package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDDocument;

class PDEmbeddedFile_setMacSubtype_Test {

    @Test
    void setMacSubtype_initialParamsNull_macSubtypeNotNull() throws Exception {
        // Scenario: Verifies that a new COSDictionary is created and populated when initial parameters are null and a non-null macSubtype is provided.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken)

        // Setup:
        // This constructor creates an internal COSDictionary. By default, this COSDictionary
        // will not have a COSName.PARAMS entry, so getDictionaryObject(COSName.PARAMS, null)
        // will return null, matching the scenario.
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        String macSubtype = "test";

        // Method calls:
        instance.setMacSubtype(macSubtype);

        // Assertions:
        // Verify that a new COSDictionary was created and set as PARAMS.
        COSBase paramsBase = instance.getCOSObject().getDictionaryObject(COSName.PARAMS, (COSName) null);
        assertNotNull(paramsBase, "PARAMS dictionary should have been created.");
        COSDictionary actualParams = (COSDictionary) paramsBase;

        // Verify that the newly set COSDictionary contains the embedded string.
        COSBase macBase = actualParams.getDictionaryObject(COSName.MAC, (COSName) null);
        assertNotNull(macBase, "MAC dictionary should have been created within PARAMS.");
        COSDictionary macDict = (COSDictionary) macBase;
        assertEquals("test", macDict.getString(COSName.SUBTYPE), "SUBTYPE should be 'test'.");
    }

    @Test
    void setMacSubtype_initialParamsNull_macSubtypeNull() throws Exception {
        // Scenario: Verifies that no new COSDictionary is created and no embedded string is set when initial parameters are null and a null macSubtype is provided.
        // Covers branches: Branch 1 (taken), Branch 2 (not-taken), Branch 3 (not-taken)

        // Setup:
        // This constructor creates an internal COSDictionary. By default, this COSDictionary
        // will not have a COSName.PARAMS entry, so getDictionaryObject(COSName.PARAMS, null)
        // will return null, matching the scenario.
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        String macSubtype = null;

        // Method calls:
        instance.setMacSubtype(macSubtype);

        // Assertions:
        // Verify that no new COSDictionary was created and set as PARAMS.
        assertNull(instance.getCOSObject().getDictionaryObject(COSName.PARAMS, (COSName) null), "PARAMS dictionary should remain null.");
        // Verify that setEmbeddedString was not called. (This is implicitly covered by the above assertion,
        // as no PARAMS dictionary means no setEmbeddedString operation could have occurred on it).
    }

    @Test
    void setMacSubtype_initialParamsNotNull_macSubtypeNotNull() throws Exception {
        // Scenario: Verifies that an existing COSDictionary is updated with a non-null macSubtype when initial parameters are not null.
        // Covers branches: Branch 1 (not-taken), Branch 3 (taken)

        // Setup:
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        COSDictionary existingParams = new COSDictionary();
        // Conceptual setup: Assume 'instance' is configured such that
        // instance.getCOSObject().getDictionaryObject(COSName.PARAMS, null) returns 'existingParams' initially.
        instance.getCOSObject().setItem(COSName.PARAMS, existingParams);
        String macSubtype = "test";

        // Method calls:
        instance.setMacSubtype(macSubtype);

        // Assertions:
        // Verify that no new COSDictionary was created or set.
        assertSame(existingParams, instance.getCOSObject().getDictionaryObject(COSName.PARAMS, (COSName) null), "Existing PARAMS dictionary should be the same instance.");

        // Verify that the existing COSDictionary contains the embedded string.
        COSBase macBase = existingParams.getDictionaryObject(COSName.MAC, (COSName) null);
        assertNotNull(macBase, "MAC dictionary should have been created within existing PARAMS.");
        COSDictionary macDict = (COSDictionary) macBase;
        assertEquals("test", macDict.getString(COSName.SUBTYPE), "SUBTYPE should be 'test'.");
    }

    @Test
    void setMacSubtype_initialParamsNotNull_macSubtypeNull() throws Exception {
        // Scenario: Verifies that an existing COSDictionary is updated with a null macSubtype when initial parameters are not null.
        // Covers branches: Branch 1 (not-taken), Branch 3 (taken)

        // Setup:
        PDEmbeddedFile instance = new PDEmbeddedFile(new PDDocument());
        COSDictionary existingParams = new COSDictionary();
        // Pre-populate with some dummy value to ensure it's removed/set to null by the method under test.
        existingParams.setEmbeddedString(COSName.MAC, COSName.SUBTYPE, "initial");
        // Conceptual setup: Assume 'instance' is configured such that
        // instance.getCOSObject().getDictionaryObject(COSName.PARAMS, null) returns 'existingParams' initially.
        instance.getCOSObject().setItem(COSName.PARAMS, existingParams);
        String macSubtype = null;

        // Method calls:
        instance.setMacSubtype(macSubtype);

        // Assertions:
        // Verify that no new COSDictionary was created or set.
        assertSame(existingParams, instance.getCOSObject().getDictionaryObject(COSName.PARAMS, (COSName) null), "Existing PARAMS dictionary should be the same instance.");

        // Verify that the existing COSDictionary contains the embedded string as null (i.e., removed).
        COSBase macBase = existingParams.getDictionaryObject(COSName.MAC, (COSName) null);
        assertNotNull(macBase, "MAC dictionary should still exist if it was created previously.");
        COSDictionary macDict = (COSDictionary) macBase;
        assertNull(macDict.getString(COSName.SUBTYPE), "SUBTYPE should be null (removed) when macSubtype is null.");
    }
}