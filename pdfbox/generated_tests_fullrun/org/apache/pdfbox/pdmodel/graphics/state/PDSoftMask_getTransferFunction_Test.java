package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary
import java.io.IOException;

public class PDSoftMask_getTransferFunction_Test {

    @Test
    void getTransferFunction_returnsNullWhenNoTransferFunctionInDictionary() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary(); // Create an empty dictionary
        PDSoftMask instance = new PDSoftMask(dictionary); // Pass the empty dictionary

        // Method calls
        PDFunction result = instance.getTransferFunction();

        // Assertions
        assertNull(result);
    }
}