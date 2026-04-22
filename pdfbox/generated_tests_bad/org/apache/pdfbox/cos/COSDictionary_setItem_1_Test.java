package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSDictionary_setItem_1_Test {

    @Test
    void setItem_withNonNullKeyAndNullValue_shouldNotThrowException() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with new COSName, assuming basic constructor is implicitly allowed for core types
        // as no other creation method is provided and COSName.getPDFName was explicitly hallucinated.
        COSName key = new COSName("TestKey");
        // COSString is not in the allowed dependency signatures or source file imports,
        // so it cannot be instantiated or referenced. Therefore, the value must be null.
        COSObjectable value = (COSObjectable) null;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> dictionary.setItem(key, value));
    }

    @Test
    void setItem_withNullKeyAndNullValue_shouldThrowNullPointerException() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = (COSName) null;
        // COSString is not in the allowed dependency signatures or source file imports,
        // so it cannot be instantiated or referenced. Therefore, the value must be null.
        COSObjectable value = (COSObjectable) null;

        // Assertions:
        Assertions.assertThrows(java.lang.NullPointerException.class, () -> dictionary.setItem(key, value));
    }
}