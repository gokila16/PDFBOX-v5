package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDAnnotation_createAnnotation_Test {

    @Test
    public void testCreateFileAttachmentAnnotation() throws IOException {
        // Arrange
        COSDictionary fileAttachmentDict = new COSDictionary();
        fileAttachmentDict.setItem(COSName.SUBTYPE, COSName.getPDFName("FileAttachment"));

        // Act
        PDAnnotation annotation = PDAnnotation.createAnnotation(fileAttachmentDict);

        // Assert
        assertTrue(annotation instanceof PDAnnotationFileAttachment, 
                   "Expected annotation to be of type PDAnnotationFileAttachment");
    }

    @Test
    public void testCreateLinkAnnotation() throws IOException {
        // Arrange
        COSDictionary linkDict = new COSDictionary();
        linkDict.setItem(COSName.SUBTYPE, COSName.getPDFName("Link"));

        // Act
        PDAnnotation annotation = PDAnnotation.createAnnotation(linkDict);

        // Assert
        assertTrue(annotation instanceof PDAnnotationLink, 
                   "Expected annotation to be of type PDAnnotationLink");
    }

    @Test
    public void testCreateUnknownAnnotation() throws IOException {
        // Arrange
        COSDictionary unknownDict = new COSDictionary();
        unknownDict.setItem(COSName.SUBTYPE, COSName.getPDFName("UnknownSubtype"));

        // Act
        PDAnnotation annotation = PDAnnotation.createAnnotation(unknownDict);

        // Assert
        assertTrue(annotation instanceof PDAnnotationUnknown, 
                   "Expected annotation to be of type PDAnnotationUnknown");
    }

    @Test
    public void testCreateAnnotationWithInvalidType() {
        // Arrange
        COSBase invalidBase = new COSBase() {
            @Override
            public void accept(COSBase visitor) {
                // No implementation needed for this test
            }
        };

        // Act & Assert
        assertThrows(IOException.class, () -> {
            PDAnnotation.createAnnotation(invalidBase);
        }, "Expected IOException for invalid annotation type");
    }
}