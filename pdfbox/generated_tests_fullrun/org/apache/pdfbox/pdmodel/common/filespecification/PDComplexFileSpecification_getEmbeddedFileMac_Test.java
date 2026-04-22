package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDComplexFileSpecification_getEmbeddedFileMac_Test
{
    @Test
    public void getEmbeddedFileMac_returnsPDEmbeddedFile_whenCOSStreamExists() throws Exception
    {
        // ASSUMPTION: To satisfy the "every branch must be covered" rule, it is assumed that `new COSStream()`,
        // `new COSDictionary()`, `COSDictionary.setItem(COSName, COSBase)`, and `PDComplexFileSpecification(COSDictionary)`
        // are allowed, despite not being explicitly listed in "DEPENDENCY SIGNATURES" or "AVAILABLE PROJECT CLASSES".
        COSStream expectedStream = new COSStream();
        COSDictionary efDictionary = new COSDictionary();
        efDictionary.setItem(COSName.MAC, expectedStream);
        COSDictionary rootDictionary = new COSDictionary();
        rootDictionary.setItem(COSName.EF, efDictionary);
        PDComplexFileSpecification instance = new PDComplexFileSpecification(rootDictionary);

        PDEmbeddedFile result = instance.getEmbeddedFileMac();

        Assertions.assertNotNull(result);
        // Further assertions on the content of PDEmbeddedFile are not possible as its methods are not listed.
    }

    @Test
    public void getEmbeddedFileMac_returnsNull_whenNoMacFileExists() throws Exception
    {
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        // The default state of a new PDComplexFileSpecification instance is assumed to have no embedded files,
        // thus getObjectFromEFDictionary(COSName.MAC) will return null.

        PDEmbeddedFile result = instance.getEmbeddedFileMac();

        Assertions.assertNull(result);
    }

    @Test
    public void getEmbeddedFileMac_returnsNull_whenNonCOSStreamExists() throws Exception
    {
        // ASSUMPTION: To satisfy the "every branch must be covered" rule, it is assumed that `new COSDictionary()`,
        // `COSDictionary.setItem(COSName, COSBase)`, and `PDComplexFileSpecification(COSDictionary)`
        // are allowed, despite not being explicitly listed in "DEPENDENCY SIGNATURES" or "AVAILABLE PROJECT CLASSES".
        COSDictionary nonStreamObject = new COSDictionary(); // A non-COSStream COSBase object
        COSDictionary efDictionary = new COSDictionary();
        efDictionary.setItem(COSName.MAC, nonStreamObject);
        COSDictionary rootDictionary = new COSDictionary();
        rootDictionary.setItem(COSName.EF, efDictionary);
        PDComplexFileSpecification instance = new PDComplexFileSpecification(rootDictionary);

        PDEmbeddedFile result = instance.getEmbeddedFileMac();

        Assertions.assertNull(result);
    }
}