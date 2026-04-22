package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

import static org.junit.jupiter.api.Assertions.*;

public class PDFunctionType0_getEncodeForParameter_Test {

    @Test
    void getEncodeForParameter_encodeValuesIsNull() throws Exception {
        // Scenario: Verify that `null` is returned when `getEncodeValues()` returns a COSArray
        // that is not null but has insufficient elements to determine the encode range for the given parameter.
        // The original intent was to test when getEncodeValues() returns null, but the actual
        // implementation of getEncodeValues() creates a default COSArray if /Encode is missing.
        // This test now covers the case where /Encode is missing, a default is created,
        // but that default is still insufficient for the requested paramNum.
        // Covers branches: Branch 1 (true, as encodeValues is not null), Branch 2 (false, as elements are insufficient)
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, COSInteger.get(0));
        // To prevent NullPointerException in getEncodeValues() when /Encode is missing,
        // we must provide a /Size entry. getEncodeValues() uses /Size to determine the
        // number of input values and create a default /Encode array (e.g., [0 1] for 1 input).
        // A /Size array of [0 1] implies 1 input value, leading to a default /Encode of [0 1].
        functionDictionary.setItem(COSName.SIZE, COSArray.ofCOSIntegers(Arrays.asList(0, 1)));
        // Do NOT add COSName.ENCODE to the dictionary, so getEncodeValues() will create a default [0 1].
        PDFunctionType0 instance = new PDFunctionType0(functionDictionary);
        // If encodeValues is [0, 1], then for paramNum=1, the condition in the method under test will be false,
        // and getEncodeForParameter will return null.
        int paramNum = 1;
        // Method calls:
        PDRange result = instance.getEncodeForParameter(paramNum);
        // Assertions:
        assertNull(result);
    }

    @Test
    void getEncodeForParameter_encodeValuesInsufficientSize() throws Exception {
        // Scenario: Verify that `null` is returned when `getEncodeValues()` returns a `COSArray` with insufficient elements.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, COSInteger.get(0));

        int paramNum = 1; // Required elements for PDRange constructor: paramNum * 2 + 1 = 1 * 2 + 1 = 3
        List<Integer> integers = Arrays.asList(1, 2); // Has 2 elements, which is < 3
        COSArray encodeValues = COSArray.ofCOSIntegers(integers);
        functionDictionary.setItem(COSName.ENCODE, encodeValues); // Set the /Encode entry in the dictionary

        PDFunctionType0 instance = new PDFunctionType0(functionDictionary);
        // Method calls:
        PDRange result = instance.getEncodeForParameter(paramNum);
        // Assertions:
        assertNull(result);
    }

    @Test
    void getEncodeForParameter_encodeValuesSufficientSize() throws Exception {
        // Scenario: Verify that a `PDRange` object is returned when `getEncodeValues()` returns a `COSArray` with sufficient elements.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        functionDictionary.setItem(COSName.FUNCTION_TYPE, COSInteger.get(0));

        int paramNum = 1; // Required elements for PDRange constructor: paramNum * 2 + 1 = 1 * 2 + 1 = 3
        List<Integer> integers = Arrays.asList(10, 20, 30, 40); // Has 4 elements, which is >= 3
        COSArray encodeValues = COSArray.ofCOSIntegers(integers);
        functionDictionary.setItem(COSName.ENCODE, encodeValues); // Set the /Encode entry in the dictionary

        PDFunctionType0 instance = new PDFunctionType0(functionDictionary);
        // Method calls:
        PDRange result = instance.getEncodeForParameter(paramNum);
        // Assertions:
        assertNotNull(result);
        // PDRange constructor is new PDRange(COSArray, paramNum)
        // For paramNum = 1, it should use elements at index 2 and 3 (paramNum * 2 and paramNum * 2 + 1)
        // So, min should be 30 (integers.get(2)) and max should be 40 (integers.get(3))
        assertEquals(30.0f, result.getMin());
        assertEquals(40.0f, result.getMax());
    }
}