package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class PDTransition_getDirection_Test {

    @Test
    void getDirection_noDIEntry_returnsCOSIntegerZero() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        PDTransition transition = new PDTransition(dictionary);

        // Method calls
        COSBase result = transition.getDirection();

        // Assertions
        assertEquals(COSInteger.ZERO, result);
    }

    @Test
    void getDirection_DIEntryIsCOSInteger_returnsCOSInteger() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSInteger expectedInteger = COSInteger.ONE;
        dictionary.setItem(COSName.DI, expectedInteger);
        PDTransition transition = new PDTransition(dictionary);

        // Method calls
        COSBase result = transition.getDirection();

        // Assertions
        assertNotNull(result);
        assertSame(expectedInteger, result);
        assertEquals(COSInteger.ONE, result);
    }

    @Test
    void getDirection_DIEntryIsCOSNameNone_returnsCOSNameNone() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSName expectedName = COSName.NONE;
        dictionary.setItem(COSName.DI, expectedName);
        PDTransition transition = new PDTransition(dictionary);

        // Method calls
        COSBase result = transition.getDirection();

        // Assertions
        assertNotNull(result);
        assertSame(expectedName, result);
        assertEquals(COSName.NONE, result);
    }

    @Test
    void getDirection_DIEntryIsOtherCOSBase_returnsOtherCOSBase() throws Exception {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        COSFloat expectedFloat = new COSFloat(1.23f);
        dictionary.setItem(COSName.DI, expectedFloat);
        PDTransition transition = new PDTransition(dictionary);

        // Method calls
        COSBase result = transition.getDirection();

        // Assertions
        assertNotNull(result);
        assertSame(expectedFloat, result);
        assertEquals(new COSFloat(1.23f), result);
    }
}