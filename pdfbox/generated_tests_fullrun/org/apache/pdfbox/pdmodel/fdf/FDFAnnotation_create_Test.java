package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotation;

public class FDFAnnotation_create_Test {

    @Test
    void create_nullFdfDic_returnsNull() throws Exception {
        // Scenario: Verifies that passing a null COSDictionary returns null.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        // COSDictionary fdfDic = null;
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create((COSDictionary) null);
        // Assertions:
        assertNull(result);
    }

    @Test
    void create_fdfDicWithTextSubtype_returnsFDFAnnotationText() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Text" subtype creates an FDFAnnotationText object.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationText.SUBTYPE has a value like "Text"
        fdfDic.setName(COSName.SUBTYPE, "Text");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationText);
    }

    @Test
    void create_fdfDicWithCaretSubtype_returnsFDFAnnotationCaret() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Caret" subtype creates an FDFAnnotationCaret object.
        // Covers branches: Branch 1 (taken path), Branch 2 (not-taken path), Branch 3 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationCaret.SUBTYPE has a value like "Caret"
        fdfDic.setName(COSName.SUBTYPE, "Caret");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationCaret);
    }

    @Test
    void create_fdfDicWithFreeTextSubtype_returnsFDFAnnotationFreeText() throws Exception {
        // Scenario: Verifies that a COSDictionary with "FreeText" subtype creates an FDFAnnotationFreeText object.
        // Covers branches: Branch 1 (taken path), Branch 2 (not-taken path), Branch 3 (not-taken path), Branch 4 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationFreeText.SUBTYPE has a value like "FreeText"
        fdfDic.setName(COSName.SUBTYPE, "FreeText");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationFreeText);
    }

    @Test
    void create_fdfDicWithFileAttachmentSubtype_returnsFDFAnnotationFileAttachment() throws Exception {
        // Scenario: Verifies that a COSDictionary with "FileAttachment" subtype creates an FDFAnnotationFileAttachment object.
        // Covers branches: Branch 1 (taken path), Branch 2-4 (not-taken paths), Branch 5 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationFileAttachment.SUBTYPE has a value like "FileAttachment"
        fdfDic.setName(COSName.SUBTYPE, "FileAttachment");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationFileAttachment);
    }

    @Test
    void create_fdfDicWithHighlightSubtype_returnsFDFAnnotationHighlight() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Highlight" subtype creates an FDFAnnotationHighlight object.
        // Covers branches: Branch 1 (taken path), Branch 2-5 (not-taken paths), Branch 6 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationHighlight.SUBTYPE has a value like "Highlight"
        fdfDic.setName(COSName.SUBTYPE, "Highlight");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationHighlight);
    }

    @Test
    void create_fdfDicWithInkSubtype_returnsFDFAnnotationInk() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Ink" subtype creates an FDFAnnotationInk object.
        // Covers branches: Branch 1 (taken path), Branch 2-6 (not-taken paths), Branch 7 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationInk.SUBTYPE has a value like "Ink"
        fdfDic.setName(COSName.SUBTYPE, "Ink");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationInk);
    }

    @Test
    void create_fdfDicWithLineSubtype_returnsFDFAnnotationLine() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Line" subtype creates an FDFAnnotationLine object.
        // Covers branches: Branch 1 (taken path), Branch 2-7 (not-taken paths), Branch 8 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationLine.SUBTYPE has a value like "Line"
        fdfDic.setName(COSName.SUBTYPE, "Line");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationLine);
    }

    @Test
    void create_fdfDicWithLinkSubtype_returnsFDFAnnotationLink() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Link" subtype creates an FDFAnnotationLink object.
        // Covers branches: Branch 1 (taken path), Branch 2-8 (not-taken paths), Branch 9 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationLink.SUBTYPE has a value like "Link"
        fdfDic.setName(COSName.SUBTYPE, "Link");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationLink);
    }

    @Test
    void create_fdfDicWithCircleSubtype_returnsFDFAnnotationCircle() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Circle" subtype creates an FDFAnnotationCircle object.
        // Covers branches: Branch 1 (taken path), Branch 2-9 (not-taken paths), Branch 10 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationCircle.SUBTYPE has a value like "Circle"
        fdfDic.setName(COSName.SUBTYPE, "Circle");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationCircle);
    }

    @Test
    void create_fdfDicWithSquareSubtype_returnsFDFAnnotationSquare() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Square" subtype creates an FDFAnnotationSquare object.
        // Covers branches: Branch 1 (taken path), Branch 2-10 (not-taken paths), Branch 11 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationSquare.SUBTYPE has a value like "Square"
        fdfDic.setName(COSName.SUBTYPE, "Square");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationSquare);
    }

    @Test
    void create_fdfDicWithPolygonSubtype_returnsFDFAnnotationPolygon() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Polygon" subtype creates an FDFAnnotationPolygon object.
        // Covers branches: Branch 1 (taken path), Branch 2-11 (not-taken paths), Branch 12 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationPolygon.SUBTYPE has a value like "Polygon"
        fdfDic.setName(COSName.SUBTYPE, "Polygon");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationPolygon);
    }

    @Test
    void create_fdfDicWithPolylineSubtype_returnsFDFAnnotationPolyline() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Polyline" subtype creates an FDFAnnotationPolyline object.
        // Covers branches: Branch 1 (taken path), Branch 2-12 (not-taken paths), Branch 13 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationPolyline.SUBTYPE has a value like "Polyline"
        fdfDic.setName(COSName.SUBTYPE, "Polyline");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationPolyline);
    }

    @Test
    void create_fdfDicWithSoundSubtype_returnsFDFAnnotationSound() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Sound" subtype creates an FDFAnnotationSound object.
        // Covers branches: Branch 1 (taken path), Branch 2-13 (not-taken paths), Branch 14 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationSound.SUBTYPE has a value like "Sound"
        fdfDic.setName(COSName.SUBTYPE, "Sound");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationSound);
    }

    @Test
    void create_fdfDicWithSquigglySubtype_returnsFDFAnnotationSquiggly() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Squiggly" subtype creates an FDFAnnotationSquiggly object.
        // Covers branches: Branch 1 (taken path), Branch 2-14 (not-taken paths), Branch 15 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationSquiggly.SUBTYPE has a value like "Squiggly"
        fdfDic.setName(COSName.SUBTYPE, "Squiggly");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationSquiggly);
    }

    @Test
    void create_fdfDicWithStampSubtype_returnsFDFAnnotationStamp() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Stamp" subtype creates an FDFAnnotationStamp object.
        // Covers branches: Branch 1 (taken path), Branch 2-15 (not-taken paths), Branch 16 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationStamp.SUBTYPE has a value like "Stamp"
        fdfDic.setName(COSName.SUBTYPE, "Stamp");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationStamp);
    }

    @Test
    void create_fdfDicWithStrikeOutSubtype_returnsFDFAnnotationStrikeOut() throws Exception {
        // Scenario: Verifies that a COSDictionary with "StrikeOut" subtype creates an FDFAnnotationStrikeOut object.
        // Covers branches: Branch 1 (taken path), Branch 2-16 (not-taken paths), Branch 17 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationStrikeOut.SUBTYPE has a value like "StrikeOut"
        fdfDic.setName(COSName.SUBTYPE, "StrikeOut");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationStrikeOut);
    }

    @Test
    void create_fdfDicWithUnderlineSubtype_returnsFDFAnnotationUnderline() throws Exception {
        // Scenario: Verifies that a COSDictionary with "Underline" subtype creates an FDFAnnotationUnderline object.
        // Covers branches: Branch 1 (taken path), Branch 2-17 (not-taken paths), Branch 18 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Assuming FDFAnnotationUnderline.SUBTYPE has a value like "Underline"
        fdfDic.setName(COSName.SUBTYPE, "Underline");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.fdf.FDFAnnotationUnderline);
    }

    @Test
    void create_fdfDicWithUnknownSubtype_returnsNull() throws Exception {
        // Scenario: Verifies that a COSDictionary with an unknown subtype returns null.
        // Covers branches: Branch 1 (taken path), Branch 2-18 (not-taken paths), Branch 19 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        fdfDic.setName(COSName.SUBTYPE, "UnknownType");
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNull(result);
    }

    @Test
    void create_fdfDicWithNullSubtype_returnsNull() throws Exception {
        // Scenario: Verifies that a COSDictionary with a null subtype entry returns null.
        // Covers branches: Branch 1 (taken path), Branch 2-18 (not-taken paths), Branch 19 (taken path)
        // Setup:
        COSDictionary fdfDic = new COSDictionary();
        // Not setting COSName.SUBTYPE, so getNameAsString(COSName.SUBTYPE) will return null.
        // Method calls:
        FDFAnnotation result = FDFAnnotation.create(fdfDic);
        // Assertions:
        assertNull(result);
    }
}