package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_getKeyUsage_Test {

    @Test
    void testGetKeyUsage_returnsNullWhenKeyUsageNotPresent() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate.getCOSObject() exists and returns the internal COSDictionary.
        // Assuming COSDictionary can be constructed and its setItem method can be called for setup.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        // Do not set COSName.KEY_USAGE in the dictionary.

        // Method calls:
        List<String> result = instance.getKeyUsage();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void testGetKeyUsage_returnsEmptyListWhenArrayIsEmpty() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate.getCOSObject() exists and returns the internal COSDictionary.
        // Assuming COSDictionary can be constructed and its setItem method can be called for setup.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray emptyArray = COSArray.ofCOSStrings(new LinkedList<>());
        dictionary.setItem(COSName.KEY_USAGE, emptyArray);

        // Method calls:
        List<String> result = instance.getKeyUsage();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void testGetKeyUsage_returnsListOfStringsWhenAllAreCOSStrings() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate.getCOSObject() exists and returns the internal COSDictionary.
        // Assuming COSDictionary can be constructed and its setItem method can be called for setup.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        List<String> expectedStrings = Arrays.asList("100000000", "010000000", "XXXXXXXXX");
        COSArray cosArray = COSArray.ofCOSStrings(expectedStrings);
        dictionary.setItem(COSName.KEY_USAGE, cosArray);

        // Method calls:
        List<String> result = instance.getKeyUsage();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedStrings.size(), result.size());
        Assertions.assertEquals(expectedStrings, result);
    }

    @Test
    void testGetKeyUsage_returnsFilteredListOfStringsWhenMixedTypes() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate.getCOSObject() exists and returns the internal COSDictionary.
        // Assuming COSDictionary can be constructed and its setItem method can be called for setup.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray mixedArray = new COSArray(); // Assuming COSArray constructor is callable
        mixedArray.add(new COSString("100000000"));
        mixedArray.add(COSName.A); // Replaced COSName.getPDFName with an existing COSName constant
        mixedArray.add(new COSString("XXXXXXXXX"));
        mixedArray.add(new COSDictionary()); // COSDictionary is not a COSString
        dictionary.setItem(COSName.KEY_USAGE, mixedArray);
        List<String> expectedStrings = Arrays.asList("100000000", "XXXXXXXXX");

        // Method calls:
        List<String> result = instance.getKeyUsage();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedStrings.size(), result.size());
        Assertions.assertEquals(expectedStrings, result);
    }

    @Test
    void testGetKeyUsage_returnsEmptyListWhenNoCOSStrings() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate.getCOSObject() exists and returns the internal COSDictionary.
        // Assuming COSDictionary can be constructed and its setItem method can be called for setup.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray nonStringArray = new COSArray(); // Assuming COSArray constructor is callable
        nonStringArray.add(COSName.A); // Replaced COSName.getPDFName with an existing COSName constant
        nonStringArray.add(COSName.B); // Replaced COSName.getPDFName with an existing COSName constant
        nonStringArray.add(new COSDictionary()); // COSDictionary is not a COSString
        dictionary.setItem(COSName.KEY_USAGE, nonStringArray);

        // Method calls:
        List<String> result = instance.getKeyUsage();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }
}