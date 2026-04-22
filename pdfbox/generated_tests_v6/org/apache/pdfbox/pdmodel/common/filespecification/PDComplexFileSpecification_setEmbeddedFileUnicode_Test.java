package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDComplexFileSpecification_setEmbeddedFileUnicode_Test {

    @Test
    public void setEmbeddedFileUnicode_happyPath() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = new PDEmbeddedFile((PDDocument) null);
        instance.setEmbeddedFileUnicode(file);
        COSDictionary ef = instance.getEFDictionary();
        Assertions.assertNotNull(ef);
        Assertions.assertEquals(file, ef.getObjectFromPath(COSName.UF));
    }

    @Test
    public void setEmbeddedFileUnicode_nullFile() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setEmbeddedFileUnicode(null);
        COSDictionary ef = instance.getEFDictionary();
        Assertions.assertNull(ef);
    }

    @Test
    public void setEmbeddedFileUnicode_noEFDictionary() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = new PDEmbeddedFile((PDDocument) null);
        instance.setEmbeddedFileUnicode(file);
        COSDictionary ef = instance.getEFDictionary();
        Assertions.assertNotNull(ef);
        Assertions.assertEquals(file, ef.getObjectFromPath(COSName.UF));
    }
}