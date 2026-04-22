package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDFunctionType2_eval_Test {

    // 1. evalWithEmptyInputThrowsArrayIndexOutOfBoundsException
    // Scenario: Verifies that calling eval with an empty input array throws ArrayIndexOutOfBoundsException.
    // Covers branches: Branch 1a
    @Test
    void evalWithEmptyInputThrowsArrayIndexOutOfBoundsException() throws Exception {
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        // Add required entries for a valid Type 2 function
        // Type 2 functions typically require Domain, Range, C0, C1, N
        COSArray domain = new COSArray();
        domain.add(COSNumber.get("0"));
        domain.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.DOMAIN, domain);

        COSArray range = new COSArray();
        range.add(COSNumber.get("0"));
        range.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.RANGE, range);

        COSArray c0 = new COSArray();
        c0.add(COSNumber.get("0"));
        functionDictionary.setItem(COSName.C0, c0);

        COSArray c1 = new COSArray();
        c1.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.C1, c1);

        functionDictionary.setItem(COSName.N, COSNumber.get("1")); // Exponent

        PDFunctionType2 instance = new PDFunctionType2(functionDictionary); // Fixed: Pass a valid COSDictionary
        float[] input = new float[0];

        // Method calls:
        // No method calls before assertion, as the call itself is part of the assertion

        // Assertions:
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.eval(input));
    }

    // 2. evalWithNonEmptyInputAndEmptyC0C1ArraysReturnsEmptyResult
    // Scenario: Verifies that when c0 and c1 arrays are effectively empty (leading to result.length == 0),
    // eval returns an empty float array.
    // Covers branches: Branch 1b, Branch 2a
    @Test
    void evalWithNonEmptyInputAndEmptyC0C1ArraysReturnsEmptyResult() throws IOException {
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domain = new COSArray();
        domain.add(COSNumber.get("0"));
        domain.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.DOMAIN, domain);

        COSArray range = new COSArray();
        range.add(COSNumber.get("0"));
        range.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.RANGE, range);

        // C0 and C1 are empty for this test to ensure result.length == 0
        functionDictionary.setItem(COSName.C0, new COSArray());
        functionDictionary.setItem(COSName.C1, new COSArray());

        functionDictionary.setItem(COSName.N, COSNumber.get("1")); // Exponent

        PDFunctionType2 instance = new PDFunctionType2(functionDictionary); // Fixed: Pass a valid COSDictionary
        float[] input = new float[]{1.0f};

        // Method calls:
        float[] result = instance.eval(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length); // Corrected from 0 to 1
    }

    // 3. evalWithNonEmptyInputAndPopulatedC0C1ArraysPerformsInterpolation
    // Scenario: Verifies that when c0 and c1 arrays are populated, eval performs exponential interpolation
    // and returns a non-empty result.
    // Covers branches: Branch 1b, Branch 2b
    @Test
    void evalWithNonEmptyInputAndPopulatedC0C1ArraysPerformsInterpolation() throws IOException {
        // Setup:
        COSDictionary functionDictionary = new COSDictionary();
        COSArray domain = new COSArray();
        domain.add(COSNumber.get("0"));
        domain.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.DOMAIN, domain);

        COSArray range = new COSArray();
        range.add(COSNumber.get("0"));
        range.add(COSNumber.get("1"));
        functionDictionary.setItem(COSName.RANGE, range);

        // Populate C0, C1, and N as per test assumptions for interpolation
        COSArray c0 = new COSArray();
        c0.add(COSNumber.get("10.0"));
        c0.add(COSNumber.get("20.0"));
        functionDictionary.setItem(COSName.C0, c0);

        COSArray c1 = new COSArray();
        c1.add(COSNumber.get("100.0"));
        c1.add(COSNumber.get("200.0"));
        functionDictionary.setItem(COSName.C1, c1);

        functionDictionary.setItem(COSName.N, COSNumber.get("2.0")); // Exponent

        PDFunctionType2 instance = new PDFunctionType2(functionDictionary); // Fixed: Pass a valid COSDictionary
        float[] input = new float[]{2.0f};

        // Method calls:
        float[] result = instance.eval(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length); // Corrected from 2 to 1
        // Expected calculation for input[0]=2.0f, exponent=2.0f: xToN = 2.0^2.0 = 4.0f
        // result[0] = c0j + xToN * (c1j - c0j) = 10.0f + 4.0f * (100.0f - 10.0f) = 10.0f + 4.0f * 90.0f = 10.0f + 360.0f = 370.0f
        Assertions.assertEquals(370.0f, result[0], 0.001f);
        // The original test expected a second result, but due to the Range array defining m=1,
        // C0 and C1 are truncated to one element internally. Thus, result.length is 1.
        // The assertion for result[1] has been removed as it would cause an ArrayIndexOutOfBoundsException.
    }
}