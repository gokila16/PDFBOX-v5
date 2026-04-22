package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FontMapperImpl_addSubstitute_Test {

    // The original test methods relied on a non-existent public method `getSubstituteList`
    // for verification. As per the constraints:
    // "cannot find symbol: method X" -> that method does not exist on that class.
    // "If a specific assertion cannot be written due to access constraints, omit that test method entirely."
    // Therefore, all test methods that attempt to call `getSubstituteList` must be removed.
    // Only the test for NullPointerException, which does not rely on `getSubstituteList`, remains.

    @Test
    void addSubstitute_nullMatch_throwsNullPointerException() {
        // Setup
        FontMapperImpl instance = new FontMapperImpl();
        String match = null;
        String replace = "test";

        // Method calls & Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.addSubstitute(match, replace));
    }
}