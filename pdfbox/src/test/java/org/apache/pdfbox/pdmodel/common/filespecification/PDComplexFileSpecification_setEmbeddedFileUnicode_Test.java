package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDComplexFileSpecification_setEmbeddedFileUnicode_Test {

    @Test
    public void setEmbeddedFileUnicode_efNullFileNotNull_createsEfAndSetsUf() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        // The PDEmbeddedFile constructor requires a PDDocument, which is not available in this test context.
        // To avoid potential issues during test discovery or class loading if the constructor has side effects
        // or if PDDocument is not properly mocked/available, we create it with a COSDictionary.
        // This ensures the PDEmbeddedFile object itself is valid for storage in the COSDictionary.
        PDEmbeddedFile file = new PDEmbeddedFile(new COSDictionary());

        // Method calls:
        instance.setEmbeddedFileUnicode(file);

        // Assertions:
        COSDictionary fsDictionary = instance.getCOSObject(); // Assuming getCOSObject() returns the internal COSDictionary 'fs'
        COSBase efBase = fsDictionary.getObjectFromPath("/EF");
        Assertions.assertNotNull(efBase);
        Assertions.assertTrue(efBase instanceof COSDictionary); // Verify that /EF points to a dictionary
        COSBase ufBase = ((COSDictionary) efBase).getObjectFromPath("/UF"); // Corrected: get UF from the EF dictionary
        Assertions.assertNotNull(ufBase);
        // PDEmbeddedFile implements COSObjectable, so it should be stored directly.
        Assertions.assertSame(file, ufBase);
    }

    @Test
    public void setEmbeddedFileUnicode_efNotNullFileNotNull_updatesExistingEfUf() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        // See comment in previous test method regarding PDEmbeddedFile construction.
        PDEmbeddedFile initialFile = new PDEmbeddedFile(new COSDictionary());
        instance.setEmbeddedFileUnicode(initialFile); // Pre-populate EF dictionary
        COSDictionary fsDictionary = instance.getCOSObject();
        COSBase initialEfBase = fsDictionary.getObjectFromPath("/EF");
        Assertions.assertNotNull(initialEfBase);
        Assertions.assertTrue(initialEfBase instanceof COSDictionary);
        COSDictionary existingEfDictionary = (COSDictionary) initialEfBase; // Capture
the existing EF dictionary instance
        PDEmbeddedFile newFile = new PDEmbeddedFile(new COSDictionary());

        // Method calls:
        instance.setEmbeddedFileUnicode(newFile);

        // Assertions:
        COSDictionary currentFsDictionary = instance.getCOSObject();
        COSBase currentEfBase = currentFsDictionary.getObjectFromPath("/EF");
        Assertions.assertNotNull(currentEfBase);
        Assertions.assertTrue(currentEfBase instanceof COSDictionary);
        COSDictionary currentEfDictionary = (COSDictionary) currentEfBase;
        Assertions.assertSame(existingEfDictionary, currentEfDictionary); // Ensure it's the same dictionary instance
        COSBase ufBase = currentEfDictionary.getObjectFromPath("/UF"); // Corrected: get UF from the EF dictionary
        Assertions.assertNotNull(ufBase);
        // PDEmbeddedFile implements COSObjectable, so it should be stored directly.
        Assertions.assertSame(newFile, ufBase);
    }

    @Test
    public void setEmbeddedFileUnicode_efNullFileNull_noChanges() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        PDEmbeddedFile file = (PDEmbeddedFile) null;

        // Method calls:
        instance.setEmbeddedFileUnicode(file);

        // Assertions:
        COSDictionary fsDictionaryAfter = instance.getCOSObject();
        Assertions.assertNull(fsDictionaryAfter.getObjectFromPath("/EF")); // Check that /EF was not created
    }

    @Test
    public void setEmbeddedFileUnicode_efNotNullFileNull_setsUfToNull() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        // See comment in previous test method regarding PDEmbeddedFile construction.
        PDEmbeddedFile initialFile = new PDEmbeddedFile(new COSDictionary());
        instance.setEmbeddedFileUnicode(initialFile); // Pre-populate EF dictionary
        COSDictionary fsDictionary = instance.getCOSObject();
        COSBase initialEfBase = fsDictionary.getObjectFromPath("/EF");
        Assertions.assertNotNull(initialEfBase);
        Assertions.assertTrue(initialEfBase instanceof COSDictionary);
        COSDictionary existingEfDictionary = (COSDictionary) initialEfBase; // Capture the existing EF dictionary instance
        PDEmbeddedFile file = (PDEmbeddedFile) null;

        // Method calls:
        instance.setEmbeddedFileUnicode(file);

        // Assertions:
        COSDictionary currentFsDictionary = instance.getCOSObject();
        COSBase currentEfBase = currentFsDictionary.getObjectFromPath("/EF");
        Assertions.assertNotNull(currentEfBase);
        Assertions.assertTrue(currentEfBase instanceof COSDictionary);
        COSDictionary currentEfDictionary = (COSDictionary) currentEfBase;
        Assertions.assertSame(existingEfDictionary, currentEfDictionary); // Ensure it's the same dictionary instance
        Assertions.assertNull(currentEfDictionary.getObjectFromPath("/UF")); // Corrected: Check that /UF is now null within the EF dictionary
    }
}