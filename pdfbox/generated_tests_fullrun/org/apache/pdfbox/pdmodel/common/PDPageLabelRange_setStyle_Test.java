package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
// The class PDPageLabelRange is expected to be in the same package (org.apache.pdfbox.pdmodel.common)
// as the test class, or its import path was incorrect. Removing the explicit import
// allows it to be resolved from the current package.

public class PDPageLabelRange_setStyle_Test {

    @Test
    public void setStyleWithNonNullValue() throws Exception {
        // Setup: PDPageLabelRange instance = new PDPageLabelRange();
        PDPageLabelRange instance = new PDPageLabelRange();
        // Method calls:
        instance.setStyle("test");
        // Assertions:
        assertEquals("test", instance.getStyle());
    }

    @Test
    public void setStyleWithNullValue() throws Exception {
        // Setup:
        PDPageLabelRange instance = new PDPageLabelRange();
        instance.setStyle("initial");
        // Method calls:
        instance.setStyle((String) null);
        // Assertions:
        assertNull(instance.getStyle());
    }

    @Test
    public void setStyleWithStyleDecimalConstant() throws Exception {
        // Setup: PDPageLabelRange instance = new PDPageLabelRange();
        PDPageLabelRange instance = new PDPageLabelRange();
        // Method calls:
        instance.setStyle(PDPageLabelRange.STYLE_DECIMAL);
        // Assertions:
        assertEquals(PDPageLabelRange.STYLE_DECIMAL, instance.getStyle());
    }
}