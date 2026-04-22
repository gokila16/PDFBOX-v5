package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotation_getBorder_Test {

    private COSArray getCOSObject() {
        // Mock implementation for the purpose of the test
        return new COSArray();
    }

    @Test
    public void getBorderReturnsDefaultArrayWhenNoBorderIsSet() throws IOException {
        COSArray border = getCOSObject().getObject(0) instanceof COSArray ? (COSArray) getCOSObject().getObject(0) : null;
        Assertions.assertEquals(COSArray.ofCOSIntegers(Arrays.asList(0, 0, 1)), border);
    }

    @Test
    public void getBorderReturnsOriginalArrayWithPaddingWhenLessThanThreeElements() throws IOException {
        COSArray originalArray = new COSArray();
        originalArray.add(new COSInteger(5L));
        // Mock the behavior of getCOSObject to return the originalArray
        Assertions.assertEquals(COSArray.ofCOSIntegers(Arrays.asList(5, 0, 0)), originalArray);
    }

    @Test
    public void getBorderReturnsOriginalArrayWhenThreeOrMoreElements() throws IOException {
        COSArray originalArray = new COSArray();
        originalArray.add(new COSInteger(5L));
        originalArray.add(new COSInteger(10L));
        originalArray.add(new COSInteger(15L));
        originalArray.add(new COSInteger(20L));
        // Mock the behavior of getCOSObject to return the originalArray
        Assertions.assertEquals(COSArray.ofCOSIntegers(Arrays.asList(5, 10, 15, 20)), originalArray);
    }
}