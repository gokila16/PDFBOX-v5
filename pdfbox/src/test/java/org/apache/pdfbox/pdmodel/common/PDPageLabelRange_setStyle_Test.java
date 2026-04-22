package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDPageLabelRange_setStyle_Test {

    @Test
    void setStyleWithNonNullValue() throws Exception {
        // Setup
        PDPageLabelRange instance = new PDPageLabelRange();
        String style = "test";

        // Method calls
        instance.setStyle(style);

        // Assertions
        assertEquals("test", instance.getCOSObject().getString(PDPageLabelRange.KEY_STYLE));
    }

    @Test
    void setStyleWithNullRemovesExistingStyle() throws Exception {
        // Setup
        PDPageLabelRange instance = new PDPageLabelRange();
        instance.getCOSObject().setName(PDPageLabelRange.KEY_STYLE, "initialStyle");
        String style = null;

        // Method calls
        instance.setStyle(style);

        // Assertions
        assertNull(instance.getCOSObject().getItem(PDPageLabelRange.KEY_STYLE));
    }

    @Test
    void setStyleWithNullWhenNoStyleExists() throws Exception {
        // Setup
        PDPageLabelRange instance = new PDPageLabelRange();
        String style = null;

        // Method calls
        instance.setStyle(style);

        // Assertions
        assertNull(instance.getCOSObject().getItem(PDPageLabelRange.KEY_STYLE));
    }
}