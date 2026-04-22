package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFAnnotationSquare_getInteriorColor_Test
{
    // Assuming FDFAnnotationSquare class is available on the classpath with the following structure:
    // public class FDFAnnotationSquare {
    //     public COSDictionary annot;
    //
    //     public Color getInteriorColor() {
    //         Color retval = null;
    //         COSArray array = annot.getCOSArray(COSName.IC);
    //         if (array != null) {
    //             float[] rgb = array.toFloatArray();
    //             if (rgb.length >= 3) {
    //                 retval = new Color(rgb[0], rgb[1], rgb[2]);
    //             }
    //         }
    //         return retval;
    //     }
    // }

    @Test
    public void getInteriorColor_nullCOSArray() throws Exception
    {
        // Scenario: The `annot` dictionary does not contain an entry for `COSName.IC`, causing `annot.getCOSArray(COSName.IC)` to return `null`.
        // Covers branches: Branch 1 (false)
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSDictionary annotDictionary = new COSDictionary();
        // By default, an empty COSDictionary will return null for a non-existent key.
        // Assuming 'annot' field is public for direct assignment.
        instance.annot = annotDictionary;
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getInteriorColor_COSArrayWithLessThanThreeElements() throws Exception
    {
        // Scenario: The `annot` dictionary contains a `COSArray` for `COSName.IC`, but `toFloatArray()` on this array returns an array with fewer than 3 elements.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSDictionary annotDictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        COSFloat float1 = new COSFloat(0.1f);
        COSFloat float2 = new COSFloat(0.2f);
        colorArray.add(float1);
        colorArray.add(float2);
        // Assuming COSDictionary.setItem(COSName, COSBase) is available.
        annotDictionary.setItem(COSName.IC, colorArray);
        // Assuming 'annot' field is public for direct assignment.
        instance.annot = annotDictionary;
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getInteriorColor_validCOSArrayWithThreeElements() throws Exception
    {
        // Scenario: The `annot` dictionary contains a `COSArray` for `COSName.IC`, and `toFloatArray()` on this array returns an array with exactly 3 elements, representing a valid RGB color.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSDictionary annotDictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        COSFloat floatR = new COSFloat(0.5f);
        COSFloat floatG = new COSFloat(0.25f);
        COSFloat floatB = new COSFloat(0.75f);
        colorArray.add(floatR);
        colorArray.add(floatG);
        colorArray.add(floatB);
        // Assuming COSDictionary.setItem(COSName, COSBase) is available.
        annotDictionary.setItem(COSName.IC, colorArray);
        // Assuming 'annot' field is public for direct assignment.
        instance.annot = annotDictionary;
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(0.5f, 0.25f, 0.75f), result);
    }

    @Test
    public void getInteriorColor_validCOSArrayWithMoreThanThreeElements() throws Exception
    {
        // Scenario: The `annot` dictionary contains a `COSArray` for `COSName.IC`, and `toFloatArray()` on this array returns an array with more than 3 elements. The method should correctly use only the first three elements for the RGB color.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSDictionary annotDictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        COSFloat floatR = new COSFloat(0.1f);
        COSFloat floatG = new COSFloat(0.2f);
        COSFloat floatB = new COSFloat(0.3f);
        COSFloat floatAlpha = new COSFloat(0.4f); // Extra element
        colorArray.add(floatR);
        colorArray.add(floatG);
        colorArray.add(floatB);
        colorArray.add(floatAlpha);
        // Assuming COSDictionary.setItem(COSName, COSBase) is available.
        annotDictionary.setItem(COSName.IC, colorArray);
        // Assuming 'annot' field is public for direct assignment.
        instance.annot = annotDictionary;
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(0.1f, 0.2f, 0.3f), result);
    }
}