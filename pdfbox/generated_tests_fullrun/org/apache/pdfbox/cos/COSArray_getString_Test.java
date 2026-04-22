package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows; // Added for assertThrows
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSArray_getString_Test {

    @Test
    void getString_indexOutOfBounds_returnsDefaultValue() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("element0"));
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls:
        String result1 = cosArray.getString(1, defaultValue1);
        String result2 = cosArray.getString(5, defaultValue1);
        String result3 = cosArray.getString(1, defaultValue2);

        // Assertions:
        assertEquals("defaultString", result1);
        assertEquals("defaultString", result2);
        assertNull(result3);
    }

    @Test
    void getString_negativeIndex_throwsIndexOutOfBoundsException() { // Changed method name to reflect actual behavior
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("element0"));
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls and Assertions:
        // The original COSArray.getString method throws IndexOutOfBoundsException for negative indices.
        // The test is corrected to expect this behavior.
        assertThrows(IndexOutOfBoundsException.class, () -> {
            cosArray.getString(-1, defaultValue1);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            cosArray.getString(-5, defaultValue2);
        });
    }

    @Test
    void getString_emptyArray_returnsDefaultValue() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls:
        String result1 = cosArray.getString(0, defaultValue1);
        String result2 = cosArray.getString(0, defaultValue2);

        // Assertions:
        assertEquals("defaultString", result1);
        assertNull(result2);
    }

    @Test
    void getString_validIndex_objectIsCOSString_returnsCOSStringValue() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString cosString1 = new COSString("hello");
        COSString cosString2 = new COSString("world");
        cosArray.add(cosString1);
        cosArray.add(cosString2);
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls:
        String result1 = cosArray.getString(0, defaultValue1);
        String result2 = cosArray.getString(1, defaultValue2);

        // Assertions:
        assertEquals("hello", result1);
        assertEquals("world", result2);
    }

    @Test
    void getString_validIndex_objectIsNotCOSString_returnsDefaultValue() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        // The original code used `new Object()`, which is not a COSBase or COSObjectable,
        // causing a compilation error with COSArray.add().
        // We need to add an object that is a COSBase (or COSObjectable) but not a COSString.
        // COSInteger is a suitable choice.
        COSBase nonCOSStringObject = COSInteger.get(123); 
        cosArray.add(nonCOSStringObject);
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls:
        String result1 = cosArray.getString(0, defaultValue1);
        String result2 = cosArray.getString(0, defaultValue2);

        // Assertions:
        assertEquals("defaultString", result1);
        assertNull(result2);
    }

    @Test
    void getString_validIndex_objectIsNull_returnsDefaultValue() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(null);
        String defaultValue1 = "defaultString";
        String defaultValue2 = null;

        // Method calls:
        String result1 = cosArray.getString(0, defaultValue1);
        String result2 = cosArray.getString(0, defaultValue2);

        // Assertions:
        assertEquals("defaultString", result1);
        assertNull(result2);
    }
}