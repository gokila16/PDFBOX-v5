package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import java.util.ArrayList;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDOptionalContentProperties_isGroupEnabled_0_Test
{
    @Test
    void isGroupEnabled_emptyOCGs() throws Exception
    {
        // Scenario: Verifies that if there are no optional content groups, the method returns false.
        // Covers branches: Branch 1 (loop body does not execute)
        // Setup:
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, new COSArray()); // Explicitly set empty OCGs
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void isGroupEnabled_noMatchingGroupName() throws Exception
    {
        // Scenario: Verifies that if optional content groups exist but none match the given group name, the method returns false.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue skipped), Branch 3 (groupName.equals(name) is false)
        // Setup:
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "otherGroup");
        ocg1.setItem(COSName.STATE, COSName.ON); // State doesn't matter as name won't match
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void isGroupEnabled_matchingGroupNameButDisabled() throws Exception
    {
        // Scenario: Verifies that if an optional content group matches the name but is disabled, the method returns false.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue skipped), Branch 3 (groupName.equals(name) is true), Branch 4 (isGroupEnabled(...) is false)
        // Setup:
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.STATE, COSName.OFF); // Assume this makes PDOptionalContentGroup disabled
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void isGroupEnabled_matchingGroupNameAndEnabled() throws Exception
    {
        // Scenario: Verifies that if at least one optional content group matches the name and is enabled, the method returns true.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue skipped), Branch 3 (groupName.equals(name) is true), Branch 4 (isGroupEnabled(...) is true)
        // Setup:
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.STATE, COSName.ON); // Assume this makes PDOptionalContentGroup enabled
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertTrue(result);
    }

    @Test
    void isGroupEnabled_multipleOCGsWithOneEnabledMatch() throws Exception
    {
        // Scenario: Verifies that the method returns true if multiple OCGs exist, and at least one matching group is enabled, even if others are disabled or non-matching.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue skipped), Branch 3 (groupName.equals(name) true and false), Branch 4 (isGroupEnabled(...) true and false)
        // Setup:
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "otherGroup");
        ocg1.setItem(COSName.STATE, COSName.ON);
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "test");
        ocg2.setItem(COSName.STATE, COSName.OFF);
        ocg2.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSDictionary ocg3 = new COSDictionary();
        ocg3.setString(COSName.NAME, "test");
        ocg3.setItem(COSName.STATE, COSName.ON);
        ocg3.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(ocg1);
        ocgsArray.add(ocg2);
        ocgsArray.add(ocg3);
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertTrue(result);
    }

    @Test
    void isGroupEnabled_ocgIsNull() throws Exception
    {
        // Scenario: Verifies that the method correctly handles `null` COSDictionary objects returned by `toDictionary(o)` by continuing the loop.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue executed)
        // Setup:
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "test");
        ocg1.setItem(COSName.STATE, COSName.ON);
        ocg1.setItem(COSName.TYPE, COSName.OCG); // Fix: PDOptionalContentGroup constructor expects COSName.TYPE
        // Replaced COSName.getPDFName with new COSArray() as COSName.getPDFName is not an allowed method.
        // A COSArray is a COSBase but not a COSDictionary, so toDictionary(o) will return null.
        COSBase nonDictionaryBase = new COSArray(); 
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(nonDictionaryBase);
        ocgsArray.add(ocg1); // Add an enabled one to ensure the loop continues and finds it
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertTrue(result); // Should still be true because ocg1 is enabled
    }

    @Test
    void isGroupEnabled_ocgIsNullAndNoOtherMatches() throws Exception
    {
        // Scenario: Verifies that if `toDictionary(o)` returns null for all OCGs, or for all matching OCGs, the method returns false.
        // Covers branches: Branch 1 (loop body executes), Branch 2 (continue executed)
        // Setup:
        // Replaced COSName.getPDFName with new COSArray() as COSName.getPDFName is not an allowed method.
        // A COSArray is a COSBase but not a COSDictionary, so toDictionary(o) will return null.
        COSBase nonDictionaryBase1 = new COSArray();
        COSBase nonDictionaryBase2 = new COSArray();
        COSArray ocgsArray = new COSArray();
        ocgsArray.add(nonDictionaryBase1);
        ocgsArray.add(nonDictionaryBase2);
        COSDictionary ocProperties = new COSDictionary();
        ocProperties.setItem(COSName.OCGS, ocgsArray);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(ocProperties);
        String groupName = "test";
        // Method calls:
        boolean result = instance.isGroupEnabled(groupName);
        // Assertions:
        assertFalse(result);
    }
}