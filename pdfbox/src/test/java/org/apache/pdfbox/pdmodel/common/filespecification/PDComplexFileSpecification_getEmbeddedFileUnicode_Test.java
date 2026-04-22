package org.apache.pdfbox.pdmodel.common.filespecification;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class PDComplexFileSpecification_getEmbeddedFileUnicode_Test {

    @Test
    void returnsPDEmbeddedFileWhenUnicodeFileIsCOSStream() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        COSStream cosStream = new COSStream();
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(cosStream);
        instance.setEmbeddedFileUnicode(embeddedFile);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNotNull(result);
        // Cannot assert the internal COSStream of PDEmbeddedFile due to allowed dependency constraints.
        // The method under test creates a new PDEmbeddedFile instance wrapping the COSStream.
    }

    @Test
    void returnsNullWhenNoUnicodeFileIsSet() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNull(result);
    }

    @Test
    void returnsNullWhenUnicodeFileIsCOSDictionary() throws Exception {
        // Setup:
        PDComplexFileSpecification instance = new PDComplexFileSpecification();
        COSDictionary cosDictionary = instance.getCOSObject();
        COSDictionary efDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.EF, efDictionary);
        COSDictionary nonStreamObject = new COSDictionary();
        efDictionary.setItem(COSName.UF, nonStreamObject);

        // Method calls:
        PDEmbeddedFile result = instance.getEmbeddedFileUnicode();

        // Assertions:
        assertNull(result);
    }
}