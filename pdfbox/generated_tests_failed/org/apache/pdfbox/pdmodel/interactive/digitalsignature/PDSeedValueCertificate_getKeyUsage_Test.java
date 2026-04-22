package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.LinkedList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_getKeyUsage_Test {

    @Test
    void getKeyUsageReturnsNullWhenKeyUsageEntryIsMissing() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);

        // Method calls
        List<String> result = instance.getKeyUsage();

        // Assertions
        assertNull(result);
    }

    @Test
    void getKeyUsageReturnsEmptyListWhenKeyUsageArrayIsEmpty() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.KEY_USAGE, cosArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);

        // Method calls
        List<String> result = instance.getKeyUsage();

        // Assertions
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getKeyUsageReturnsListOfStringsWhenArrayContainsOnlyCOSStrings() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("100000000");
        COSString string2 = new COSString("010000000");
        cosArray.add(string1);
        cosArray.add(string2);
        dictionary.setItem(COSName.KEY_USAGE, cosArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        List<String> expected = new LinkedList<>();
        expected.add("100000000");
        expected.add("010000000");

        // Method calls
        List<String> result = instance.getKeyUsage();

        // Assertions
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(expected, result);
    }

    @Test
    void getKeyUsageFiltersOutNonCOSStringItems() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("100000000");
        COSName name = new COSName("SomeOtherCOSBase");
        COSString string2 = new COSString("010000000");
        cosArray.add(string1);
        cosArray.add(name);
        cosArray.add(string2);
        dictionary.setItem(COSName.KEY_USAGE, cosArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        List<String> expected = new LinkedList<>();
        expected.add("100000000");
        expected.add("010000000");

        // Method calls
        List<String> result = instance.getKeyUsage();

        // Assertions
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(expected, result);
    }

    @Test
    void getKeyUsageReturnsEmptyListWhenArrayContainsOnlyNonCOSStringItems() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSName name1 = new COSName("Name1");
        COSName name2 = new COSName("Name2");
        cosArray.add(name1);
        cosArray.add(name2);
        dictionary.setItem(COSName.KEY_USAGE, cosArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);

        // Method calls
        List<String> result = instance.getKeyUsage();

        // Assertions
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}