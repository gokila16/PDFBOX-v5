package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDOptionalContentMembershipDictionary_getOCGs_Test {

    @Test
    public void ocgsReturnsSingletonListWhenBaseIsCOSDictionary() throws Exception {
        // Scenario: The COSName.OCGS entry in the dictionary is a single COSDictionary.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary ocgDictionary = new COSDictionary();
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        instanceDict.setItem(COSName.OCGS, ocgDictionary);
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertNotNull(result.get(0));
    }

    @Test
    public void ocgsReturnsEmptyListWhenBaseIsNull() throws Exception {
        // Scenario: The COSName.OCGS entry is not present in the dictionary, resulting in null.
        // Covers branches: Branch 1 (false path), Branch 2 (false path)
        // Setup:
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        // No COSName.OCGS item set, so getDictionaryObject will return null.
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void ocgsReturnsEmptyListWhenBaseIsOtherCOSBaseType() throws Exception {
        // Scenario: The COSName.OCGS entry is a COSBase type other than COSDictionary or COSArray.
        // Covers branches: Branch 1 (false path), Branch 2 (false path)
        // Setup:
        // Using COSName.OCGS itself as a non-dictionary/non-array COSBase type
        COSBase otherBase = COSName.OCGS; // COSName is a COSBase, not a COSDictionary or COSArray
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        instanceDict.setItem(COSName.OCGS, otherBase);
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void ocgsReturnsListOfPDPropertyListsWhenBaseIsCOSArrayWithDictionaries() throws Exception {
        // Scenario: The COSName.OCGS entry is a COSArray containing multiple COSDictionary objects.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (true path, multiple iterations), Branch 4 (true path)
        // Setup:
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        COSArray ocgArray = new COSArray();
        ocgArray.add(dict1);
        ocgArray.add(dict2);
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        instanceDict.setItem(COSName.OCGS, ocgArray);
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertNotNull(result.get(0));
        Assertions.assertNotNull(result.get(1));
    }

    @Test
    public void ocgsReturnsEmptyListWhenBaseIsCOSArrayWithNoDictionaries() throws Exception {
        // Scenario: The COSName.OCGS entry is a COSArray containing COSBase objects that are not COSDictionary.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (true path, multiple iterations), Branch 4 (false path)
        // Setup:
        COSArray ocgArray = new COSArray();
        // Using COSName.OCGS as a non-dictionary COSBase type within the array
        ocgArray.add(COSName.OCGS); // COSName is a COSBase, not a COSDictionary
        ocgArray.add(new COSArray()); // A COSArray inside, not a COSDictionary
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        instanceDict.setItem(COSName.OCGS, ocgArray);
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void ocgsReturnsEmptyListWhenBaseIsAnEmptyCOSArray() throws Exception {
        // Scenario: The COSName.OCGS entry is an empty COSArray.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (false path - loop body never executes)
        // Setup:
        COSArray ocgArray = new COSArray();
        COSDictionary instanceDict = new COSDictionary();
        instanceDict.setItem(COSName.TYPE, COSName.OCMD); // Fix: Initialize the dictionary with the required Type entry
        instanceDict.setItem(COSName.OCGS, ocgArray);
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary(instanceDict);

        // Method calls:
        List<PDPropertyList> result = instance.getOCGs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }
}