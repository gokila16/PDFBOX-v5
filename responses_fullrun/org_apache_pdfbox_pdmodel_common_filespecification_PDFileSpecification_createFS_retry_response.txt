package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDSimpleFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDFileSpecification_createFS_Test
{
    @Test
    void createFSWithNullBase() throws Exception
    {
        // Setup:
        COSBase base = null;

        // Method calls:
        PDFileSpecification result = PDFileSpecification.createFS(base);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void createFSWithCOSString() throws Exception
    {
        // Setup:
        COSString cosString = new COSString("test.txt");

        // Method calls:
        PDFileSpecification result = PDFileSpecification.createFS(cosString);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDSimpleFileSpecification.class, result);
    }

    @Test
    void createFSWithCOSDictionary() throws Exception
    {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();

        // Method calls:
        PDFileSpecification result = PDFileSpecification.createFS(cosDictionary);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDComplexFileSpecification.class, result);
    }

    @Test
    void createFSWithUnknownCOSBaseTypeThrowsIOException() throws Exception
    {
        // Setup:
        COSBase base = new COSArray();

        // Method calls:
        // No direct method call, wrapped in lambda for assertThrows
        
        // Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> PDFileSpecification.createFS(base));
        Assertions.assertEquals("Error: Unknown file specification " + base, thrown.getMessage());
    }
}