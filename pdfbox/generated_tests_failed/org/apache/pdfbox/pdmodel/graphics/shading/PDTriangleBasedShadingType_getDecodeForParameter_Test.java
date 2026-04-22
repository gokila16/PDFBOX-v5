package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;
import java.util.List;
import java.util.Arrays; // Added import for Arrays

public class PDTriangleBasedShadingType_getDecodeForParameter_Test {

    @Test
    public void getDecodeForParameter_decodeValuesIsNull() throws Exception {
        // Setup:
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        instance.setDecodeValues(null); // Assumption 1: setDecodeValues is callable
        int paramNum = 0;

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDecodeForParameter_decodeValuesTooSmall() throws Exception {
        // Setup:
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        COSArray decodeValues = new COSArray();
        decodeValues.growToSize(2, null); // Set size to 2
        instance.setDecodeValues(decodeValues); // Assumption 1: setDecodeValues is callable
        int paramNum = 1; // Required size: paramNum * 2 + 1 = 1 * 2 + 1 = 3. Current size 2 < 3.

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDecodeForParameter_validDecodeValuesAndParamNum_firstParameter() throws Exception {
        // Setup:
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        List<Integer> values = Arrays.asList(10, 20, 30, 40); // Fixed: Changed List.of to Arrays.asList
        COSArray decodeValues = COSArray.ofCOSIntegers(values); // Assumption 3: COSArray.ofCOSIntegers is sufficient
        instance.setDecodeValues(decodeValues); // Assumption 1: setDecodeValues is callable
        int paramNum = 0; // Required size: paramNum * 2 + 1 = 0 * 2 + 1 = 1. Current size 4 >= 1.

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(10.0f, result.getMin(), 0.001f); // Assumption 2: PDRange.getMin is callable
        Assertions.assertEquals(20.0f, result.getMax(), 0.001f); // Assumption 2: PDRange.getMax is callable
    }

    @Test
    public void getDecodeForParameter_validDecodeValuesAndParamNum_secondParameter() throws Exception {
        // Setup:
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        List<Integer> values = Arrays.asList(10, 20, 100, 200); // Fixed: Changed List.of to Arrays.asList
        COSArray decodeValues = COSArray.ofCOSIntegers(values); // Assumption 3: COSArray.ofCOSIntegers is sufficient
        instance.setDecodeValues(decodeValues); // Assumption 1: setDecodeValues is callable
        int paramNum = 1; // Required size: paramNum * 2 + 1 = 1 * 2 + 1 = 3. Current size 4 >= 3.

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(100.0f, result.getMin(), 0.001f); // Assumption 2: PDRange.getMin is callable
        Assertions.assertEquals(200.0f, result.getMax(), 0.001f); // Assumption 2: PDRange.getMax is callable
    }

    @Test
    public void getDecodeForParameter_paramNumNegative() throws Exception {
        // Setup:
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        List<Integer> values = Arrays.asList(10, 20); // Fixed: Changed List.of to Arrays.asList
        COSArray decodeValues = COSArray.ofCOSIntegers(values); // Assumption 3: COSArray.ofCOSIntegers is sufficient
        instance.setDecodeValues(decodeValues); // Assumption 1: setDecodeValues is callable
        int paramNum = -1; // paramNum * 2 + 1 = -1. Current size 2 >= -1.

        // Method calls:
        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.getDecodeForParameter(paramNum));
    }
}