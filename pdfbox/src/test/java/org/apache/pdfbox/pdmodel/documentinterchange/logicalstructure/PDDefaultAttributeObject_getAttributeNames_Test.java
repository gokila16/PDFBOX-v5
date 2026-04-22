package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDDefaultAttributeObject_getAttributeNames_Test {

    // Assuming PDDefaultAttributeObject is a class from the PDFBox library
    // that internally manages a COSDictionary and provides methods like
    // setAttribute and getCOSObject().
    // For the purpose of this test, we rely on the actual PDFBox implementation
    // being available on the classpath and behaving as described by the test plan.

    @Test
    void getAttributeNames_emptyDictionary() throws Exception {
        // Scenario: Verifies that an empty list is returned when no attributes are set in the underlying dictionary.
        // Covers branches: Branch 1, Branch 2 (Stream is empty), Branch 5 (No element added), Branch 6
        // Setup:
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        // Method calls:
        List<String> result = instance.getAttributeNames();
        // Assertions:
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getAttributeNames_withNonOAttributes() throws Exception {
        // Scenario: Verifies that attribute names are returned correctly when the dictionary contains attributes whose keys are not COSName.O.
        // Covers branches: Branch 1, Branch 2 (Stream is non-empty), Branch 3 (key is not COSName.O), Branch 4, Branch 5 (Element added to list), Branch 6
        // Setup:
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        instance.setAttribute("Attr1", COSName.O);
        instance.setAttribute("Attr2", COSName.O);
        List<String> expected = new ArrayList<>();
        expected.add("Attr1");
        expected.add("Attr2");
        // Method calls:
        List<String> result = instance.getAttributeNames();
        // Assertions:
        Assertions.assertEquals(expected, result);
    }

    @Test
    void getAttributeNames_withOAndOtherAttributes() throws Exception {
        // Scenario: Verifies that COSName.O is filtered out, and other attribute names are returned correctly when the dictionary contains both COSName.O and other attributes.
        // Covers branches: Branch 1, Branch 2 (Stream is non-empty), Branch 3 (key is not COSName.O | key is COSName.O), Branch 4, Branch 5 (Element added to list), Branch 6
        // Setup:
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        instance.setAttribute("Attr1", COSName.O);
        instance.setAttribute("O", COSName.O);
        instance.setAttribute("Attr2", COSName.O);
        List<String> expected = new ArrayList<>();
        expected.add("Attr1");
        expected.add("Attr2");
        // Method calls:
        List<String> result = instance.getAttributeNames();
        // Assertions:
        Assertions.assertEquals(expected, result);
    }

    @Test
    void getAttributeNames_withOnlyOAttribute() throws Exception {
        // Scenario: Verifies that an empty list is returned when only COSName.O is present as an attribute key in the dictionary.
        // Covers branches: Branch 1, Branch 2 (Stream is non-empty), Branch 3 (key is COSName.O), Branch 4 (not called if filtered out or stream empty), Branch 5 (No element added), Branch 6
        // Setup:
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        instance.setAttribute("O", COSName.O);
        // Method calls:
        List<String> result = instance.getAttributeNames();
        // Assertions:
        Assertions.assertTrue(result.isEmpty());
    }
}