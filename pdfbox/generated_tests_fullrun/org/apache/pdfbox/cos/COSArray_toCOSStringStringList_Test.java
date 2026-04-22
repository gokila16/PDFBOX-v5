package org.apache.pdfbox.cos;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;

public class COSArray_toCOSStringStringList_Test {

    @Test
    public void toCOSStringStringList_emptyArray_returnsEmptyList() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        // Method calls:
        List<String> result = cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void toCOSStringStringList_arrayWithMultipleCOSStrings_returnsCorrectList() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("Hello");
        COSString string2 = new COSString("World");
        cosArray.add(string1);
        cosArray.add(string2);
        // Method calls:
        List<String> result = cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("Hello", result.get(0));
        Assertions.assertEquals("World", result.get(1));
        Assertions.assertEquals(Arrays.asList("Hello", "World"), result);
    }

    @Test
    public void toCOSStringStringList_arrayWithSingleCOSString_returnsSingleElementList() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("Single");
        cosArray.add(string1);
        // Method calls:
        List<String> result = cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Single", result.get(0));
        Assertions.assertEquals(Arrays.asList("Single"), result);
    }

    @Test
    public void toCOSStringStringList_arrayWithNonCOSStringObject_throwsClassCastException() {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("Valid");
        COSName name = COSName.getPDFName("Invalid"); // Corrected line: Use the public static factory method
        cosArray.add(string1);
        cosArray.add(name);
        // Method calls:
        Executable executable = () -> cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertThrows(ClassCastException.class, executable);
    }

    @Test
    public void toCOSStringStringList_arrayWithNullElement_throwsNullPointerException() {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("Valid");
        cosArray.add(string1);
        cosArray.add((COSString) null);
        // Method calls:
        Executable executable = () -> cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}