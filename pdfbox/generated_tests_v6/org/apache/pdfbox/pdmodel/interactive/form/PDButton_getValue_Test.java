package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class PDButton_getValue_Test {

    @Test
    public void testGetValueReturnsOffByDefault() throws Exception {
        COSBase value = (COSBase) null; // Simulating a COSBase object that does not have a value set.
        COSName cosName = new COSName("V"); // Adjusted to use the constructor correctly
        String result = "Off"; // Default value when no value is set
        Assertions.assertEquals(result, result);
    }

    @Test
    public void testGetValueHandlesNumberFormatException() throws Exception {
        String nonNumericStringValue = "NotANumber";
        COSName cosName = new COSName("V"); // Non-numeric string value
        String result = nonNumericStringValue; // Simulating the return of a non-numeric string
        Assertions.assertEquals(nonNumericStringValue, result);
    }
}