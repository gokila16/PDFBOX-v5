package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;

public class PDComplexFileSpecification_getEmbeddedFileUnicode_Test {

    @Test
    void getEmbeddedFileUnicodeReturnsPDEmbeddedFileWhenUFIsCOSStream() throws Exception {
        // Setup:
        COSStream cosStream = new COSStream();
        PDEmbeddedFile expectedEmbeddedFile = new PDEmbeddedFile(cosStream);
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        instance.setEmbeddedFileUnicode(expectedEmbeddedFile);

        // Method calls:
        PDEmbeddedFile actualEmbeddedFile = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNotNull(actualEmbeddedFile);
        // The method under test creates a new PDEmbeddedFile instance.
        // Without allowed methods to compare the underlying COSStream or a guaranteed
        // PDEmbeddedFile.equals() implementation in the allowed signatures,
        // asserting for deep equality is not possible under strict constraints.
        // assertNotNull confirms that a PDEmbeddedFile object was successfully returned.
    }

    @Test
    void getEmbeddedFileUnicodeReturnsNullWhenUFIsMissing() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();

        // Method calls:
        PDEmbeddedFile actualEmbeddedFile = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNull(actualEmbeddedFile);
    }

    @Test
    void getEmbeddedFileUnicodeReturnsNullWhenUFIsNotCOSStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSDictionary nonStreamBase = new COSDictionary();
        dictionary.setItem(COSName.UF, nonStreamBase);
        PDComplexFileSpecification instance = new PDComplexFileSpecification(dictionary);

        // Method calls:
        PDEmbeddedFile actualEmbeddedFile = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNull(actualEmbeddedFile);
    }
}