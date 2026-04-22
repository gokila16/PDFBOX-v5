package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDComplexFileSpecification_setEmbeddedFile_Test
{
    @Test
    public void setEmbeddedFile_efNullFileNotNull() throws Exception
    {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = new PDEmbeddedFile(new PDDocument());

        // Method calls:
        instance.setEmbeddedFile(file);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSDictionary efDict = (COSDictionary) cosObject.getDictionaryObject(COSName.EF);
        Assertions.assertNotNull(efDict);
        Assertions.assertSame(file, efDict.getDictionaryObject(COSName.F));
    }

    @Test
    public void setEmbeddedFile_efNotNullFileNotNull() throws Exception
    {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        COSDictionary existingEf = new COSDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setItem(COSName.EF, existingEf);
        PDEmbeddedFile file = new PDEmbeddedFile(new PDDocument());

        // Method calls:
        instance.setEmbeddedFile(file);

        // Assertions:
        COSDictionary cosObject2 = instance.getCOSObject();
        COSDictionary efDict = (COSDictionary) cosObject2.getDictionaryObject(COSName.EF);
        Assertions.assertSame(existingEf, efDict);
        Assertions.assertSame(file, efDict.getDictionaryObject(COSName.F));
    }

    @Test
    public void setEmbeddedFile_efNullFileNull() throws Exception
    {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = null;

        // Method calls:
        instance.setEmbeddedFile(file);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        Assertions.assertNull(cosObject.getDictionaryObject(COSName.EF));
    }

    @Test
    public void setEmbeddedFile_efNotNullFileNull() throws Exception
    {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        COSDictionary existingEf = new COSDictionary();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setItem(COSName.EF, existingEf);
        PDEmbeddedFile file = null;

        // Method calls:
        instance.setEmbeddedFile(file);

        // Assertions:
        COSDictionary cosObject2 = instance.getCOSObject();
        COSDictionary efDict = (COSDictionary) cosObject2.getDictionaryObject(COSName.EF);
        Assertions.assertSame(existingEf, efDict);
        Assertions.assertNull(efDict.getDictionaryObject(COSName.F));
    }
}