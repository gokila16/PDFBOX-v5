package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getBoolean_Test {

    @Test
    void getBooleanReturnsTrueWhenCOSBooleanTRUE() throws Exception {
        // Setup
        // COSName.getPDFName is a hallucinated method.
        // As the overridden getDictionaryObject does not use the keys,
        // passing null (properly cast) is a valid way to satisfy the signature
        // without calling disallowed methods or inventing constructors.
        COSName firstKey = (COSName) null;
        COSName secondKey = (COSName) null;
        boolean defaultValue = false;

        COSDictionary testableDict = new COSDictionary() {
            @Override
            public COSBase getDictionaryObject(COSName fk, COSName sk) {
                // COSBoolean.TRUE is a static field, not a method call, and is allowed.
                return COSBoolean.TRUE;
            }
        };

        // Exercise
        boolean result = testableDict.getBoolean(firstKey, secondKey, defaultValue);

        // Assert
        Assertions.assertTrue(result);
    }
}