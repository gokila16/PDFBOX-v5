package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.*;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;

import static org.junit.jupiter.api.Assertions.*;

public class PDStructureElement_appendKid_1_Test {

    @Test
    void appendKidWithNullMarkedContent() throws Exception {
        // Setup:
        // Assumption: PDStructureElement can be constructed with a COSDictionary.
        // If not, a specific constructor from AVAILABLE PROJECT CLASSES or RECEIVER CONSTRUCTION NOTE would be needed.
        COSDictionary structureDict = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(structureDict);
        // Method calls:
        structureElement.appendKid((PDMarkedContent) null);
        // Assertions:
        // No exception should be thrown. The method is void and returns early.
        // No direct state change is expected for the null case that can be observed externally.
        // The primary assertion is the absence of an exception.
        // If the internal state (e.g., kids array) were accessible and guaranteed to be empty, that could be asserted.
        // For now, we assume no exception implies correct behavior for this branch.
    }

    @Test
    void appendKidWithNegativeMCID() throws Exception {
        // Setup:
        // Assumption: COSDictionary has a public constructor.
        COSDictionary properties = new COSDictionary();
        // Assumption: COSName has a public constructor and COSDictionary.put(COSName, COSBase) is available.
        // Assumption: COSInteger.get(int) is available.
        properties.put(new COSName("MCID"), COSInteger.get(-1));
        // Assumption: PDMarkedContent.create(COSName, COSDictionary) is available as per DEPENDENCY SIGNATURES.
        PDMarkedContent markedContent = PDMarkedContent.create(new COSName("P"), properties);
        // Assumption: PDStructureElement can be constructed with a COSDictionary.
        COSDictionary structureDict = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(structureDict);
        // Method calls:
        // The call is wrapped in a lambda for assertThrows.
        // Assertions:
        assertThrows(IllegalArgumentException.class, () -> structureElement.appendKid(markedContent));
    }

    @Test
    void appendKidWithPositiveMCID() throws Exception {
        // Setup:
        // Assumption: COSDictionary has a public constructor.
        COSDictionary properties = new COSDictionary();
        // Assumption: COSName has a public constructor and COSDictionary.put(COSName, COSBase) is available.
        // Assumption: COSInteger.get(int) is available.
        properties.put(new COSName("MCID"), COSInteger.get(10));
        // Assumption: PDMarkedContent.create(COSName, COSDictionary) is available as per DEPENDENCY SIGNATURES.
        PDMarkedContent markedContent = PDMarkedContent.create(new COSName("P"), properties);
        // Assumption: PDStructureElement can be constructed with a COSDictionary.
        COSDictionary structureDict = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(structureDict);
        // Method calls:
        structureElement.appendKid(markedContent);
        // Assertions:
        // Assumption: PDStructureElement.getCOSObject() returns the underlying COSDictionary.
        // Assumption: COSDictionary.getDictionaryObject(COSName) is available.
        // Assumption: COSName.K is a static constant or can be represented by new COSName("K").
        // Assumption: The kid is added to the /K entry of the underlying dictionary as a COSArray.
        COSArray kidsArray = (COSArray) structureDict.getDictionaryObject(new COSName("K"));
        assertNotNull(kidsArray);
        // Assumption: COSArray.size() and COSArray.get(int) are available.
        assertEquals(1, kidsArray.size());
        assertEquals(COSInteger.get(10), kidsArray.get(0));
    }
}