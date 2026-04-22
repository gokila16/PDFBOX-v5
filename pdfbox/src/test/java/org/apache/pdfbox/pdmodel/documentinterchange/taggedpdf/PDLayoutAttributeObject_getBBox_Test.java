package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDLayoutAttributeObject_getBBox_Test {

    @Test
    public void getBBoxReturnsNullWhenBBoxEntryIsNotPresent() throws Exception {
        // Setup:
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        // Method calls:
        PDRectangle result = instance.getBBox();
        // Assertions:
        Assertions.assertNull(result);
    }
}