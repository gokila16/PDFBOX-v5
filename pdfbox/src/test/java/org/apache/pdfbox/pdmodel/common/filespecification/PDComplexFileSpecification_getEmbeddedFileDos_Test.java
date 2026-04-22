package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespec.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespec.PDEmbeddedFile;

public class PDComplexFileSpecification_getEmbeddedFileDos_Test
{
    @Test
    public void getEmbeddedFileDosReturnsPDEmbeddedFileWhenCOSStreamExists() throws Exception
    {
        // Setup:
        COSStream cosStream = new COSStream();
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFile(cosStream, COSName.DOS);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileDos();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDEmbeddedFile.class, result);
    }

    @Test
    public void getEmbeddedFileDosReturnsNullWhenNoEntryForDos() throws Exception
    {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        // By default, an empty PDComplexFileSpecification will not have an entry for COSName.DOS.
        // Explicitly setting to null ensures the helper method returns null.
        instance.setFile(null, COSName.DOS);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileDos();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getEmbeddedFileDosReturnsNullWhenCOSDictionaryExistsForDos() throws Exception
    {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setFile(cosDictionary, COSName.DOS);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileDos();

        // Assertions:
        Assertions.assertNull(result);
    }
}