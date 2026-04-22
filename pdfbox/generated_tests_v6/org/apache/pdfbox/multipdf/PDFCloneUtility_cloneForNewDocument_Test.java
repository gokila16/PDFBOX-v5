package org.apache.pdfbox.multipdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFCloneUtility_cloneForNewDocument_Test {

    private PDDocument document = new PDDocument();
    private PDFCloneUtility pdfCloneUtility = new PDFCloneUtility(document);

    @Test
    public void cloneForNewDocument_happyPath() throws IOException {
        COSObject originalObject = new COSObject(new COSBase() {}); // TODO: Initialize with valid data
        COSBase clonedObject = pdfCloneUtility.cloneForNewDocument(originalObject);
        Assertions.assertNotNull(clonedObject);
        Assertions.assertNotSame(originalObject, clonedObject);
    }

    @Test
    public void cloneForNewDocument_cloneAlreadyExists() throws IOException {
        COSObject originalObject = new COSObject(new COSBase() {}); // TODO: Initialize with valid data
        COSBase firstClone = pdfCloneUtility.cloneForNewDocument(originalObject);
        COSBase secondClone = pdfCloneUtility.cloneForNewDocument(originalObject);
        Assertions.assertSame(firstClone, secondClone);
    }

    @Test
    public void cloneForNewDocument_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> pdfCloneUtility.cloneForNewDocument(null));
    }
}