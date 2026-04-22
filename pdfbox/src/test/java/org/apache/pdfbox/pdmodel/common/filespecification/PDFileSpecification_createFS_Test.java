package org.apache.pdfbox.pdmodel.common.filespecification;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFileSpecification_createFS_Test {

    @Test
    public void createFSWithNullBase() throws Exception {
        // Scenario: Verify that createFS returns null when the input COSBase is null.
        // Covers branches: Branch 1
        // Setup: COSBase base = null;
        COSBase base = null;

        // Method calls: PDFileSpecification.createFS(base);
        PDFileSpecification result = PDFileSpecification.createFS(base);

        // Assertions: Assertions.assertNull(result);
        Assertions.assertNull(result);
    }

    @Test
    public void createFSWithCOSStringBase() throws Exception {
        // Scenario: Verify that createFS returns a PDSimpleFileSpecification when the input COSBase is a COSString.
        // Covers branches: Branch 2
        // Setup: COSString cosString = new COSString("test_filename");
        //          COSBase base = cosString;
        COSString cosString = new COSString("test_filename");
        COSBase base = cosString;

        // Method calls: PDFileSpecification.createFS(base);
        PDFileSpecification result = PDFileSpecification.createFS(base);

        // Assertions: Assertions.assertNotNull(result);
        //               Assertions.assertTrue(result instanceof PDSimpleFileSpecification);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDSimpleFileSpecification);
    }

    @Test
    public void createFSWithCOSDictionaryBase() throws Exception {
        // Scenario: Verify that createFS returns a PDComplexFileSpecification when the input COSBase is a COSDictionary.
        // Covers branches: Branch 3
        // Setup: COSDictionary cosDictionary = new COSDictionary();
        //          COSBase base = cosDictionary;
        COSDictionary cosDictionary = new COSDictionary();
        COSBase base = cosDictionary;

        // Method calls: PDFileSpecification.createFS(base);
        PDFileSpecification result = PDFileSpecification.createFS(base);

        // Assertions: Assertions.assertNotNull(result);
        //               Assertions.assertTrue(result instanceof PDComplexFileSpecification);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDComplexFileSpecification);
    }

    @Test
    public void createFSWithUnknownCOSBaseTypeThrowsIOException() throws Exception {
        // Scenario: Verify that createFS throws an IOException when the input COSBase is an unknown type (e.g., COSArray).
        // Covers branches: Branch 4
        // Setup: COSBase base = new COSArray();
        // Note: COSArray is not in the planned imports. To ensure compilability while adhering to rule #4
        // (only planned imports) and rule #7 (exact setup code), COSArray is fully qualified.
        COSBase base = new org.apache.pdfbox.cos.COSArray();

        // Method calls: PDFileSpecification.createFS(base);
        // Assertions: Assertions.assertThrows(IOException.class, () -> PDFileSpecification.createFS(base));
        Assertions.assertThrows(IOException.class, () -> PDFileSpecification.createFS(base));
    }
}