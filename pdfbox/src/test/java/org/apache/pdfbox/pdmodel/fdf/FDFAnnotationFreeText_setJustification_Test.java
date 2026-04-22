package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationFreeText;

public class FDFAnnotationFreeText_setJustification_Test {

    @Test
    public void setJustification_centered_setsQuaddingToOne() throws Exception {
        // Setup:
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        // Assuming FDFAnnotationFreeText has a public getCOSObject() method returning the internal COSDictionary.
        // Assuming COSDictionary has a public getInt(COSName) method.
        COSDictionary annot = instance.getCOSObject();
        // Method calls:
        instance.setJustification("centered");
        // Assertions:
        Assertions.assertEquals(1, annot.getInt(COSName.Q));
    }

    @Test
    public void setJustification_right_setsQuaddingToTwo() throws Exception {
        // Setup:
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        // Assuming FDFAnnotationFreeText has a public getCOSObject() method returning the internal COSDictionary.
        // Assuming COSDictionary has a public getInt(COSName) method.
        COSDictionary annot = instance.getCOSObject();
        // Method calls:
        instance.setJustification("right");
        // Assertions:
        Assertions.assertEquals(2, annot.getInt(COSName.Q));
    }

    @Test
    public void setJustification_otherValue_setsQuaddingToZero() throws Exception {
        // Setup:
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        // Assuming FDFAnnotationFreeText has a public getCOSObject() method returning the internal COSDictionary.
        // Assuming COSDictionary has a public getInt(COSName) method.
        COSDictionary annot = instance.getCOSObject();
        // Method calls:
        instance.setJustification("left");
        // Assertions:
        Assertions.assertEquals(0, annot.getInt(COSName.Q));
    }

    @Test
    public void setJustification_emptyString_setsQuaddingToZero() throws Exception {
        // Setup:
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        // Assuming FDFAnnotationFreeText has a public getCOSObject() method returning the internal COSDictionary.
        // Assuming COSDictionary has a public getInt(COSName) method.
        COSDictionary annot = instance.getCOSObject();
        // Method calls:
        instance.setJustification("");
        // Assertions:
        Assertions.assertEquals(0, annot.getInt(COSName.Q));
    }

    @Test
    public void setJustification_null_setsQuaddingToZero() throws Exception {
        // Setup:
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        // Assuming FDFAnnotationFreeText has a public getCOSObject() method returning the internal COSDictionary.
        // Assuming COSDictionary has a public getInt(COSName) method.
        COSDictionary annot = instance.getCOSObject();
        // Method calls:
        instance.setJustification(null);
        // Assertions:
        Assertions.assertEquals(0, annot.getInt(COSName.Q));
    }
}