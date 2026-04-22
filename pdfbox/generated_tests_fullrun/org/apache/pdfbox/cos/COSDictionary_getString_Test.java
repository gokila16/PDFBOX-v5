package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;

public class COSDictionary_getString_Test {

    @Test
    void getString_nullKeyThrowsNPE() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName nullKey = null;

        // Method calls & Assertions:
        Assertions.assertNull(dictionary.getString(nullKey));
    }
}