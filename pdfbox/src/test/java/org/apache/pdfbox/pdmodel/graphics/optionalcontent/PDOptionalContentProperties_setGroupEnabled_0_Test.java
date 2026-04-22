package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// PDOptionalContentProperties and PDOptionalContentGroup are in the same package,
// so they do not require explicit import statements here.
public class PDOptionalContentProperties_setGroupEnabled_0_Test {

    @Test
    void shouldReturnFalseWhenOCGsIsEmpty() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        COSArray ocgsArray = new COSArray();
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray); // Ensure getOCGs() returns an empty array
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = false;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenNoMatchingGroupNameAndInternalSetGroupEnabledReturnsFalse() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "nonMatchingGroup");
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor
        // No COSName.USAGE entry, so the internal setGroupEnabled would return false if called.
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = false;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenMatchingGroupNameButInternalSetGroupEnabledReturnsFalse() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor
        // No COSName.USAGE entry, so the internal setGroupEnabled(new PDOptionalContentGroup(ocg), enable) returns false.
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = false;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void shouldReturnTrueWhenMatchingGroupNameAndInternalSetGroupEnabledReturnsTrue() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor
        // To make the internal setGroupEnabled(new PDOptionalContentGroup(ocg), enable) return true,
        // the OCG dictionary must have a /Usage entry which is a dictionary,
        // and that /Usage dictionary must contain a /View or /Print dictionary,
        // which in turn must contain an /ON or /OFF array.
        COSDictionary usageDict = new COSDictionary();
        COSDictionary viewDict = new COSDictionary();
        COSArray onArray = new COSArray(); // Can be empty, just needs to exist
        viewDict.setItem(COSName.ON, onArray);
        usageDict.setItem(COSName.VIEW, viewDict);
        ocg1.setItem(COSName.USAGE, usageDict);
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = false;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void shouldReturnTrueWhenMultipleMatchingGroupNamesAndAtLeastOneInternalSetGroupEnabledReturnsTrue() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor
        // This OCG will make internal setGroupEnabled return true (has /Usage with /View and /ON)
        COSDictionary usageDict1 = new COSDictionary();
        COSDictionary viewDict1 = new COSDictionary();
        COSArray onArray1 = new COSArray();
        viewDict1.setItem(COSName.ON, onArray1);
        usageDict1.setItem(COSName.VIEW, viewDict1);
        ocg1.setItem(COSName.USAGE, usageDict1);

        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "test");
        ocg2.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor
        // This OCG will make internal setGroupEnabled return false (no /Usage)

        COSDictionary ocg3 = new COSDictionary();
        ocg3.setString(COSName.NAME, "otherGroup"); // Non-matching name
        ocg3.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor

        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        ocgsArray.add(ocg2);
        ocgsArray.add(ocg3);
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = true;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void shouldHandleNullCOSDictionaryFromToDictionary() throws Exception {
        // Setup:
        COSDictionary propertiesDictionary = new COSDictionary();
        // A COSArray object, which toDictionary() would convert to null.
        // COSName.getPDFName is not allowed. Using COSArray.ofCOSStrings(new ArrayList<>())
        // to create an empty COSArray as a non-dictionary COSBase.
        COSArray nonDictionaryBase = COSArray.ofCOSStrings(new ArrayList<>());
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "nonMatchingGroup");
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Added to prevent NPE in PDOptionalContentGroup constructor for ocg1
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(nonDictionaryBase);
        ocgsArray.add(ocg1);
        propertiesDictionary.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(propertiesDictionary);
        String groupName = "test";
        boolean enable = false;

        // Method calls:
        boolean result = instance.setGroupEnabled(groupName, enable);

        // Assertions:
        Assertions.assertFalse(result);
    }
}