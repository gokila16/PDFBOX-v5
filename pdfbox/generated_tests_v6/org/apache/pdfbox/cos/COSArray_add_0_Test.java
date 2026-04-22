package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class COSArray_add_0_Test {

    @Test
    void addSimpleCOSBaseObject() throws Exception {
        // Setup:
        COSArray testArray = new COSArray();
        COSBase simpleObject = new COSString("test");
        int initialSize = testArray.size();

        // Method calls:
        testArray.add(simpleObject);

        // Assertions:
        Assertions.assertEquals(initialSize + 1, testArray.size());
    }
}