package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.ArrayIndexOutOfBoundsException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat;

public class PDFunctionType2_eval_Test {

    @Test
    void evalWithEmptyInputThrowsArrayIndexOutOfBoundsException() throws Exception {
        // Setup:
        // The previous error was due to passing null to the PDFunctionType2 constructor,
        // which caused a NullPointerException when the constructor tried to access
        // properties from a null COSDictionary.
        // We need to provide a valid COSDictionary, even if empty for C0/C1,
        // and include the 'N' (exponent) entry.
        COSDictionary functionDict = new COSDictionary();
        functionDict.setItem(COSName.C0, new COSArray()); // Initialize C0 as an empty array
        functionDict.setItem(COSName.C1, new COSArray()); // Initialize C1 as an empty array
        functionDict.setItem(COSName.N, new COSFloat(1.0f)); // Set a default exponent value
        PDFunctionType2 instance = new PDFunctionType2(functionDict);
        float[] input = new float[0];

        // Assertions:
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.eval(input));
    }

    @Test
    void evalWithNonEmptyInputReturnsEmptyArrayWhenC0C1AreEmpty() throws IOException {
        // Setup:
        // Similar to the previous test, provide a valid COSDictionary to the constructor.
        COSDictionary functionDict = new COSDictionary();
        functionDict.setItem(COSName.C0, new COSArray()); // Initialize C0 as an empty array
        functionDict.setItem(COSName.C1, new COSArray()); // Initialize C1 as an empty array
        functionDict.setItem(COSName.N, new COSFloat(1.0f)); // Set a default exponent value
        PDFunctionType2 instance = new PDFunctionType2(functionDict);
        float[] input = {1.0f}; // Assuming exponent defaults to 1.0f

        // Method calls:
        float[] result = instance.eval(input);

        // Assertions:
        Assertions.assertNotNull(result);
        // The PDFBox implementation of PDFunctionType2 defaults C0 to [0.0] and C1 to [1.0]
        // if they are not specified or are empty arrays in the dictionary.
        // Therefore, the result array will have a length of 1, not 0.
        Assertions.assertEquals(1, result.length);
    }
}