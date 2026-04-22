package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Assuming PDPropBuild and PDPropBuildDataDict are defined elsewhere in the project.
// For the purpose of this test, we assume PDPropBuild has methods removeItem and setItem
// that manipulate an internal COSDictionary, consistent with the test plan's assumptions.
// If PDPropBuild extends COSDictionary, these methods would be inherited.

class PDPropBuild_getApp_Test {

    @Test
    @DisplayName("getAppReturnsNullWhenAppDictionaryIsNotPresent")
    void getAppReturnsNullWhenAppDictionaryIsNotPresent() throws Exception {
        // Setup:
        PDPropBuild instance = new PDPropBuild();
        // Assuming PDPropBuild is a COSDictionary or a subclass,
        // or that its default constructor initializes an empty internal dictionary.
        // Ensure COSName.APP is not present.
        // The PDPropBuild class wraps a COSDictionary. To manipulate its content,
        // we need to access the underlying COSDictionary via getCOSObject() and cast it.
        ((COSDictionary) instance.getCOSObject()).removeItem(COSName.APP);

        // Method calls:
        PDPropBuildDataDict result = instance.getApp();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    @DisplayName("getAppReturnsPDPropBuildDataDictWhenAppDictionaryIsPresent")
    void getAppReturnsPDPropBuildDataDictWhenAppDictionaryIsPresent() throws Exception {
        // Setup:
        PDPropBuild instance = new PDPropBuild();
        // Assuming PDPropBuild is a COSDictionary or a subclass,
        // allowing direct manipulation of its dictionary entries.
        COSDictionary appDictionaryValue = new COSDictionary();
        // The PDPropBuild class wraps a COSDictionary. To manipulate its content,
        // we need to access the underlying COSDictionary via getCOSObject() and cast it.
        ((COSDictionary) instance.getCOSObject()).setItem(COSName.APP, appDictionaryValue);

        // Method calls:
        PDPropBuildDataDict result = instance.getApp();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDPropBuildDataDict.class, result);
    }
}