package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*; // Corrected: Added static import for Assertions
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

class PDAnnotationWidget_setHighlightingMode_Test
{
    @Test
    void setHighlightingMode_null_setsModeToNull() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = null;

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals(null, actualMode);
    }

    @Test
    void setHighlightingMode_N_setsModeToN() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "N";

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals("N", actualMode);
    }

    @Test
    void setHighlightingMode_I_setsModeToI() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "I";

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals("I", actualMode);
    }

    @Test
    void setHighlightingMode_O_setsModeToO() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "O";

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals("O", actualMode);
    }

    @Test
    void setHighlightingMode_P_setsModeToP() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "P";

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals("P", actualMode);
    }

    @Test
    void setHighlightingMode_T_setsModeToT() throws Exception
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "T";

        // Method calls:
        instance.setHighlightingMode(highlightingMode);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        String actualMode = cosObject.getNameAsString(COSName.H);
        assertEquals("T", actualMode);
    }

    @Test
    void setHighlightingMode_invalidString_throwsIllegalArgumentException()
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "X";

        // Assertions:
        assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
    }

    @Test
    void setHighlightingMode_emptyString_throwsIllegalArgumentException()
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "";

        // Assertions:
        assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
    }

    @Test
    void setHighlightingMode_lowercaseN_throwsIllegalArgumentException()
    {
        // Setup:
        PDAnnotationWidget instance = new PDAnnotationWidget();
        String highlightingMode = "n";

        // Assertions:
        assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
    }
}