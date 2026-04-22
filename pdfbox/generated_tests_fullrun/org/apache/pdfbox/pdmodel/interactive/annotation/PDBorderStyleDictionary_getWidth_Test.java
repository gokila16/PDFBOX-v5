package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDBorderStyleDictionary_getWidth_Test {

    @Test
    public void getWidthReturnsZeroWhenWIsCOSName() throws Exception {
        // Scenario: Verifies that getWidth returns 0 when the 'W' entry in the underlying dictionary is a COSName object, replicating Adobe's behavior.
        // Covers branches: Branch 1 (taken)
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSDictionary dictionary = instance.getCOSObject(); // Assumed public method for setup
        dictionary.setItem(COSName.W, COSName.W); // Assumed public method for setup
        // Method calls:
        float result = instance.getWidth();
        // Assertions:
        Assertions.assertEquals(0f, result, 0.001f);
    }

    @Test
    public void getWidthReturnsDefaultWhenWIsNotPresent() throws Exception {
        // Scenario: Verifies that getWidth returns the default value (1) when the 'W' entry is not present in the underlying dictionary.
        // Covers branches: Branch 1 (not taken)
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        // The internal dictionary is assumed to be empty by default.
        // Method calls:
        float result = instance.getWidth();
        // Assertions:
        Assertions.assertEquals(1f, result, 0.001f);
    }

    @Test
    public void getWidthReturnsValueWhenWIsInteger() throws Exception {
        // Scenario: Verifies that getWidth returns the float value of the 'W' entry when it is a COSInteger object.
        // Covers branches: Branch 1 (not taken)
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSDictionary dictionary = instance.getCOSObject(); // Assumed public method for setup
        dictionary.setInt(COSName.W, 10); // Corrected: Use setInt to set an integer value, avoiding private COSInteger constructor
        // Method calls:
        float result = instance.getWidth();
        // Assertions:
        Assertions.assertEquals(10f, result, 0.001f);
    }

    @Test
    public void getWidthReturnsDefaultWhenWIsOtherCOSBaseType() throws Exception {
        // Scenario: Verifies that getWidth returns the default value (1) when the 'W' entry is present but is not a COSName, COSFloat, or COSInteger (e.g., COSArray).
        // Covers branches: Branch 1 (not taken)
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSDictionary dictionary = instance.getCOSObject(); // Assumed public method for setup
        COSArray cosArray = new COSArray(); // Assumed public constructor
        dictionary.setItem(COSName.W, cosArray); // Assumed public method for setup
        // Method calls:
        float result = instance.getWidth();
        // Assertions:
        Assertions.assertEquals(1f, result, 0.001f);
    }
}