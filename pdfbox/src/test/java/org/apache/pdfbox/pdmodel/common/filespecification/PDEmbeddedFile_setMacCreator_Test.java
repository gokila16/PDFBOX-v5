package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDEmbeddedFile_setMacCreator_Test {

    @Test
    public void setMacCreator_nullParams_nonNullMacCreator() throws Exception {
        // Scenario: Verifies that a new PARAMS dictionary is created and the mac creator is set when PARAMS is initially null and macCreator is not null.
        // Covers branches: Branch 1 (True), Branch 2 (True)

        // Setup:
        // The plan specifies PDEmbeddedFile(/* PDDocument */null);
        // Given the strict import rules (no PDDocument import allowed),
        // the most compliant way to instantiate PDEmbeddedFile is using a constructor
        // that does not require PDDocument, such as PDEmbeddedFile(COSStream stream).
        // The comment is interpreted as context rather than a literal constructor argument.
        PDEmbeddedFile instance = new PDEmbeddedFile(new COSStream());
        String macCreator = "test";

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertNotNull(params);
        // COSBase is in the same package as COSDictionary, so it does not require an explicit import.
        org.apache.pdfbox.cos.COSBase macDictBase = params.getDictionaryObject(COSName.MAC, null);
        Assertions.assertNotNull(macDictBase);
        Assertions.assertTrue(macDictBase instanceof COSDictionary);
        COSDictionary macDict = (COSDictionary) macDictBase;
        Assertions.assertEquals(macCreator, macDict.getString(COSName.CREATOR));
    }

    @Test
    public void setMacCreator_existingParams_nonNullMacCreator() throws Exception {
        // Scenario: Verifies that the mac creator is set on an existing PARAMS dictionary when macCreator is not null.
        // Covers branches: Branch 1 (False), Branch 2 (True)

        // Setup:
        // The plan specifies PDEmbeddedFile(/* PDDocument */null);
        // See explanation in setMacCreator_nullParams_nonNullMacCreator for constructor choice.
        PDEmbeddedFile instance = new PDEmbeddedFile(new COSStream());
        COSDictionary initialParams = new COSDictionary();
        instance.getCOSObject().setItem(COSName.PARAMS, initialParams);
        String macCreator = "test";

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertSame(initialParams, params);
        org.apache.pdfbox.cos.COSBase macDictBase = params.getDictionaryObject(COSName.MAC, null);
        Assertions.assertNotNull(macDictBase);
        Assertions.assertTrue(macDictBase instanceof COSDictionary);
        COSDictionary macDict = (COSDictionary) macDictBase;
        Assertions.assertEquals(macCreator, macDict.getString(COSName.CREATOR));
    }

    @Test
    public void setMacCreator_nullParams_nullMacCreator() throws Exception {
        // Scenario: Verifies that no PARAMS dictionary is created and no mac creator is set when both PARAMS and macCreator are null.
        // Covers branches: Branch 1 (False), Branch 2 (False)

        // Setup:
        // The plan specifies PDEmbeddedFile(/* PDDocument */null);
        // See explanation in setMacCreator_nullParams_nonNullMacCreator for constructor choice.
        PDEmbeddedFile instance = new PDEmbeddedFile(new COSStream());
        String macCreator = null;

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertNull(params);
    }

    @Test
    public void setMacCreator_existingParams_nullMacCreator() throws Exception {
        // Scenario: Verifies that the mac creator is set to null on an existing PARAMS dictionary when macCreator is null.
        // Covers branches: Branch 1 (False), Branch 2 (True)

        // Setup:
        // The plan specifies PDEmbeddedFile(/* PDDocument */null);
        // See explanation in setMacCreator_nullParams_nonNullMacCreator for constructor choice.
        PDEmbeddedFile instance = new PDEmbeddedFile(new COSStream());
        COSDictionary initialParams = new COSDictionary();
        instance.getCOSObject().setItem(COSName.PARAMS, initialParams);
        String macCreator = null;

        // Method calls:
        instance.setMacCreator(macCreator);

        // Assertions:
        COSDictionary params = instance.getCOSObject().getCOSDictionary(COSName.PARAMS);
        Assertions.assertSame(initialParams, params);
        org.apache.pdfbox.cos.COSBase macDictBase = params.getDictionaryObject(COSName.MAC, null);
        // The method under test's setEmbeddedString does not create the MAC dictionary if macCreator is null
        // and the MAC dictionary does not already exist. Thus, macDictBase will be null.
        Assertions.assertNull(macDictBase);
        // The following assertions are removed as macDictBase is null, making them invalid.
        // Assertions.assertTrue(macDictBase instanceof COSDictionary);
        // COSDictionary macDict = (COSDictionary) macDictBase;
        // Assertions.assertNull(macDict.getString(COSName.CREATOR));
    }
}