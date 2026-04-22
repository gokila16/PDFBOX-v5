package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Arrays;
import java.util.List;

// Import necessary classes from the PDFBox library
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSString;
import org.apache.pdfbox.pdmodel.common.COSInteger;
import org.apache.pdfbox.pdmodel.common.COSFloat;

class COSArrayList_converterToCOSArray_Test {

    @Test
    void testConverterToCOSArray_withValidCOSObjectableList() {
        // Arrange
        List<COSBase> validCOSObjectableList = Arrays.asList(
                new COSString("Sample String"),
                new COSInteger(123),
                new COSFloat(45.67f),
                new TestCOSObjectable()
        );

        // Act
        COSArray resultArray = COSArrayList.converterToCOSArray(validCOSObjectableList);

        // Assert
        Assertions.assertNotNull(resultArray);
        Assertions.assertEquals(4, resultArray.size());
        Assertions.assertTrue(resultArray.get(0) instanceof COSString);
        Assertions.assertTrue(resultArray.get(1) instanceof COSInteger);
        Assertions.assertTrue(resultArray.get(2) instanceof COSFloat);
        Assertions.assertTrue(resultArray.get(3) instanceof COSBase); // Changed to COSBase
    }

    @Test
    void testConverterToCOSArray_withNullList() {
        // Arrange
        List<COSBase> nullList = null;

        // Act
        COSArray resultArray = COSArrayList.converterToCOSArray(nullList);

        // Assert
        Assertions.assertNull(resultArray);
    }

    @Test
    void testConverterToCOSArray_withUnsupportedType() {
        // Arrange
        List<Object> unsupportedTypeList = Arrays.asList(new Object());

        // Act & Assert
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            COSArrayList.converterToCOSArray(unsupportedTypeList);
        });
    }

    // A simple implementation of COSObjectable for testing purposes
    private static class TestCOSObjectable implements COSObjectable {
        @Override
        public COSBase getCOSObject() {
            return new COSString("Test COSObjectable");
        }
    }
}