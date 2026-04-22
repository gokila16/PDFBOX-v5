package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespec.PDEmbeddedFile;

public class PDComplexFileSpecification_getEmbeddedFile_Test {

    @Test
    void getEmbeddedFile_returnsPDEmbeddedFile_whenBaseIsCOSStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        dictionary.setItem(COSName.F, cosStream);
        PDComplexFileSpecification instance = new PDComplexFileSpecification(dictionary);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFile();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof PDEmbeddedFile);
    }

    @Test
    void getEmbeddedFile_returnsNull_whenBaseIsNull() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFile();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getEmbeddedFile_returnsNull_whenBaseIsNotCOSStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName cosName = COSName.A;
        dictionary.setItem(COSName.F, cosName);
        PDComplexFileSpecification instance = new PDComplexFileSpecification(dictionary);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFile();

        // Assertions:
        assertNull(result);
    }
}