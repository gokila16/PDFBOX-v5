package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSString;

public class COSArray_ofCOSStrings_Test {

    @Test
    public void ofCOSStringsWithNullList() throws Exception {
        // Setup:
        List<String> nullStrings = null;
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> COSArray.ofCOSStrings(nullStrings));
    }

    @Test
    public void ofCOSStringsWithEmptyList() throws Exception {
        // Setup:
        List<String> emptyStrings = new ArrayList<>();
        // Method calls:
        COSArray result = COSArray.ofCOSStrings(emptyStrings);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void ofCOSStringsWithSingleString() throws Exception {
        // Setup:
        String testString = "Hello";
        List<String> singleStringList = new ArrayList<>();
        singleStringList.add(testString);
        // Method calls:
        COSArray result = COSArray.ofCOSStrings(singleStringList);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        COSString cosString = (COSString) result.get(0);
        Assertions.assertEquals(testString, cosString.getString());
    }

    @Test
    public void ofCOSStringsWithMultipleStrings() throws Exception {
        // Setup:
        List<String> multipleStrings = new ArrayList<>();
        multipleStrings.add("Value1");
        multipleStrings.add("Value2");
        multipleStrings.add("Value3");
        // Method calls:
        COSArray result = COSArray.ofCOSStrings(multipleStrings);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        COSString cosString1 = (COSString) result.get(0);
        Assertions.assertEquals("Value1", cosString1.getString());
        COSString cosString2 = (COSString) result.get(1);
        Assertions.assertEquals("Value2", cosString2.getString());
        COSString cosString3 = (COSString) result.get(2);
        Assertions.assertEquals("Value3", cosString3.getString());
    }

    @Test
    public void ofCOSStringsWithStringsContainingSpecialCharacters() throws Exception {
        // Setup:
        List<String> specialStrings = new ArrayList<>();
        specialStrings.add("!@#$%^&*()");
        specialStrings.add("ümlauté");
        specialStrings.add("Line\nBreak");
        // Method calls:
        COSArray result = COSArray.ofCOSStrings(specialStrings);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        COSString cosString1 = (COSString) result.get(0);
        Assertions.assertEquals("!@#$%^&*()", cosString1.getString());
        COSString cosString2 = (COSString) result.get(1);
        Assertions.assertEquals("ümlauté", cosString2.getString());
        COSString cosString3 = (COSString) result.get(2);
        Assertions.assertEquals("Line\nBreak", cosString3.getString());
    }

    @Test
    public void ofCOSStringsWithStringsFromRealUsageExample() throws Exception {
        // Setup:
        List<String> keyUsageStrings = new ArrayList<>();
        keyUsageStrings.add("0");
        keyUsageStrings.add("1");
        keyUsageStrings.add("X");
        // Method calls:
        COSArray result = COSArray.ofCOSStrings(keyUsageStrings);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        COSString cosString0 = (COSString) result.get(0);
        Assertions.assertEquals("0", cosString0.getString());
        COSString cosString1 = (COSString) result.get(1);
        Assertions.assertEquals("1", cosString1.getString());
        COSString cosStringX = (COSString) result.get(2);
        Assertions.assertEquals("X", cosStringX.getString());
    }
}