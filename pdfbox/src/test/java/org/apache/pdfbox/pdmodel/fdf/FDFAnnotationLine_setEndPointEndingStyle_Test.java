package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class FDFAnnotationLine_setEndPointEndingStyle_Test
{
    @Test
    void setEndPointEndingStyle_nullStyle_noExistingArray() throws Exception
    {
        // Scenario: Verifies that when a null style is provided and no COSArray for LE exists,
        // a new COSArray is created with LE_NONE for both start and end, and the end style is correctly set to LE_NONE.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        
        // Method calls:
        instance.setEndPointEndingStyle(null);
        
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_noExistingArray() throws Exception
    {
        // Scenario: Verifies that when a valid style is provided and no COSArray for LE exists,
        // a new COSArray is created with LE_NONE for start and the provided style for end.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        
        // Method calls:
        String style = "Square";
        instance.setEndPointEndingStyle(style);
        
        // Assertions:
        Assertions.assertEquals("Square", instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_nullStyle_existingArray() throws Exception
    {
        // Scenario: Verifies that when a null style is provided and a COSArray for LE already exists,
        // the existing array's end style is updated to LE_NONE.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        instance.setEndPointEndingStyle("Circle"); // Pre-populate to create the COSArray
        
        // Method calls:
        instance.setEndPointEndingStyle(null);
        
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_existingArray() throws Exception
    {
        // Scenario: Verifies that when a valid style is provided and a COSArray for LE already exists,
        // the existing array's end style is updated to the new style.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        instance.setEndPointEndingStyle("OpenArrow"); // Pre-populate to create the COSArray
        
        // Method calls:
        String style = "Diamond";
        instance.setEndPointEndingStyle(style);
        
        // Assertions:
        Assertions.assertEquals("Diamond", instance.getEndPointEndingStyle());
    }
}