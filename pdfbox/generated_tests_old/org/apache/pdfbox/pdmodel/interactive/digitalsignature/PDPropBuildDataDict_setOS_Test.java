package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDPropBuildDataDict_setOS_Test {

    private PDPropBuildDataDict pdPropBuildDataDict;
    private COSDictionary cosDictionary;

    @BeforeEach
    public void setUp() {
        // Create a new COSDictionary to pass to the PDPropBuildDataDict constructor
        cosDictionary = new COSDictionary();
        pdPropBuildDataDict = new PDPropBuildDataDict(cosDictionary);
    }

    @Test
    public void testSetOS_WithValidOS_ShouldAddOSToDictionary() {
        // Arrange
        String operatingSystem = "Windows 10";

        // Act
        pdPropBuildDataDict.setOS(operatingSystem);

        // Assert
        COSArray osArray = cosDictionary.getCOSArray(COSName.OS);
        assertEquals(1, osArray.size(), "The OS array should contain one item.");
        assertEquals(COSName.getPDFName(operatingSystem), osArray.get(0), "The first item in the OS array should match the provided OS.");
    }

    @Test
    public void testSetOS_WithNullOS_ShouldRemoveOSFromDictionary() {
        // Arrange
        String operatingSystem = "Windows 10";
        pdPropBuildDataDict.setOS(operatingSystem); // Set it first

        // Act
        pdPropBuildDataDict.setOS(null);

        // Assert
        COSArray osArray = cosDictionary.getCOSArray(COSName.OS);
        assertNull(osArray, "The OS array should be null after setting OS to null.");
    }

    @Test
    public void testSetOS_WithMultipleCalls_ShouldUpdateOSArray() {
        // Arrange
        String firstOS = "Windows 10";
        String secondOS = "Linux";

        // Act
        pdPropBuildDataDict.setOS(firstOS);
        pdPropBuildDataDict.setOS(secondOS);

        // Assert
        COSArray osArray = cosDictionary.getCOSArray(COSName.OS);
        assertEquals(2, osArray.size(), "The OS array should contain two items.");
        assertEquals(COSName.getPDFName(secondOS), osArray.get(0), "The first item in the OS array should be the most recently set OS.");
        assertEquals(COSName.getPDFName(firstOS), osArray.get(1), "The second item in the OS array should be the first OS set.");
    }
}