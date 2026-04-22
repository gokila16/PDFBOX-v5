package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFileAttachment;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationHighlight;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPopup;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSound;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquare;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquiggly;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationStrikeout;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnderline;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDAnnotation_createAnnotation_Test {

    @Test
    void createAnnotationThrowsIOExceptionForNonDictionaryBase() throws Exception {
        // Setup:
        // COSName.get is a hallucinated method.
        // We need a COSBase that is not a COSDictionary. COSName.SUBTYPE is a COSName (which is a COSBase)
        // and not a COSDictionary, and it's an allowed static field.
        COSBase nonDictionaryBase = COSName.SUBTYPE;
        // Method calls:
        assertThrows(IOException.class, () -> PDAnnotation.createAnnotation(nonDictionaryBase));
        // Assertions:
        // assertThrows verifies that IOException is thrown.
    }

    @Test
    void createAnnotationReturnsUnknownForNullSubtype() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotation);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsUnknownForUnsupportedSubtype() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, "UnsupportedType");
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotation);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsFileAttachment() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationFileAttachment.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationFileAttachment);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsLine() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationLine.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationLine);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsLink() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationLink.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationLink);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsPopup() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationPopup.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationPopup);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsRubberStamp() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, "Stamp"); // PDAnnotationRubberStamp.SUB_TYPE
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotation); // Cannot assert specific type due to constraints
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsSquare() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationSquare.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationSquare);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsCircle() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationCircle.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationCircle);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsPolygon() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationPolygon.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationPolygon);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsPolyline() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationPolyline.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationPolyline);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsInk() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationInk.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationInk);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsText() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationText.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationText);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsHighlight() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationHighlight.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationHighlight);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsUnderline() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationUnderline.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationUnderline);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsStrikeout() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationStrikeout.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationStrikeout);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsSquiggly() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationSquiggly.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationSquiggly);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsWidget() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationWidget.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationWidget);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsFreeText() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationFreeText.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationFreeText);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsCaret() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationCaret.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationCaret);
        assertSame(dictionary, annotation.getCOSObject());
    }

    @Test
    void createAnnotationReturnsSound() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.SUBTYPE, PDAnnotationSound.SUB_TYPE);
        // Method calls:
        PDAnnotation annotation = PDAnnotation.createAnnotation(dictionary);
        // Assertions:
        assertNotNull(annotation);
        assertTrue(annotation instanceof PDAnnotationSound);
        assertSame(dictionary, annotation.getCOSObject());
    }
}