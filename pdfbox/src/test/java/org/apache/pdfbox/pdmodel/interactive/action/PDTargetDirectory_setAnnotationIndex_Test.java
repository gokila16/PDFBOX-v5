package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDTargetDirectory;

public class PDTargetDirectory_setAnnotationIndex_Test
{
    @Test
    void setAnnotationIndex_negativeIndexRemovesEntry() throws Exception
    {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary dict = (COSDictionary) instance.getCOSObject();
        dict.setInt(COSName.A, 10);
        instance.setAnnotationIndex(-1);
        Assertions.assertFalse(dict.containsKey(COSName.A));
    }

    @Test
    void setAnnotationIndex_zeroIndexSetsEntryToZero() throws Exception
    {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary dict = (COSDictionary) instance.getCOSObject();
        instance.setAnnotationIndex(0);
        Assertions.assertTrue(dict.containsKey(COSName.A));
        Assertions.assertEquals(0, dict.getInt(COSName.A));
    }

    @Test
    void setAnnotationIndex_positiveIndexSetsEntryToValue() throws Exception
    {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary dict = (COSDictionary) instance.getCOSObject();
        dict.setInt(COSName.A, 99); // Pre-populate with a different value to ensure overwrite
        instance.setAnnotationIndex(5);
        Assertions.assertTrue(dict.containsKey(COSName.A));
        Assertions.assertEquals(5, dict.getInt(COSName.A));
    }
}