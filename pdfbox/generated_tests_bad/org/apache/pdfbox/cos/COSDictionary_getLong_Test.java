package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.io.IOException;

class COSDictionary_getLong_Test {

    @Test
    void getLong_keyExistsAndIsCOSNumber_returnsNumberValue() throws IOException {
        // Assumption: The class under test is COSDictionary.
        // Assumption: COSDictionary has a public default constructor.
        COSDictionary dict = new COSDictionary();
        COSName key = COSName.PREV;
        COSNumber numberValue = COSNumber.get("12345"); // Throws IOException
        // Assumption: COSDictionary has a public put(COSName key, COSBase value) method to set its internal state.
        dict.setItem(key, (COSBase) numberValue);
        long defaultValue = 999L;

        long result = dict.getLong(key, defaultValue);

        assertEquals(12345L, result);
    }

    @Test
    void getLong_keyDoesNotExist_returnsDefaultValue() throws Exception {
        // Assumption: The class under test is COSDictionary.
        // Assumption: COSDictionary has a public default constructor.
        COSDictionary dict = new COSDictionary();
        COSName key = COSName.PREV;
        long defaultValue = 999L;

        long result = dict.getLong(key, defaultValue);

        assertEquals(defaultValue, result);
    }

    @Test
    void getLong_keyExistsButValueIsNull_returnsDefaultValue() throws Exception {
        // Assumption: The class under test is COSDictionary.
        // Assumption: COSDictionary has a public default constructor.
        COSDictionary dict = new COSDictionary();
        COSName key = COSName.PREV;
        // Assumption: COSDictionary has a public put(COSName key, COSBase value) method to set its internal state.
        dict.setItem(key, (COSBase) null);
        long defaultValue = 999L;

        long result = dict.getLong(key, defaultValue);

        assertEquals(defaultValue, result);
    }
}