package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDComplexFileSpecification_setEmbeddedFile_Test {

    @Test
    public void testSetEmbeddedFile_HappyPath() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = new PDEmbeddedFile((InputStream) null);
        COSDictionary ef = instance.getEFDictionary();
        instance.setEmbeddedFile(file);
        ef = instance.getEFDictionary();
        Assertions.assertNotNull(ef);
        Assertions.assertEquals(file, ef.getCOSObject(COSName.F));
    }

    @Test
    public void testSetEmbeddedFile_NullFile() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = (PDEmbeddedFile) null;
        instance.setEmbeddedFile(file);
        COSDictionary ef = instance.getEFDictionary();
        Assertions.assertNull(ef);
    }

    @Test
    public void testSetEmbeddedFile_EmptyEFDictionary() throws Exception {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = new PDEmbeddedFile((InputStream) null);
        COSDictionary efBefore = instance.getEFDictionary();
        instance.setEmbeddedFile(file);
        COSDictionary efAfter = instance.getEFDictionary();
        Assertions.assertNull(efBefore);
        Assertions.assertNotNull(efAfter);
    }
}