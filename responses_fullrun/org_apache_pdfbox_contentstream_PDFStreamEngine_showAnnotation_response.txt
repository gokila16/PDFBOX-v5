package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.text.PDFTextStripper; // Required for instantiation as per test plan setup

public class PDFStreamEngine_showAnnotation_Test {

    @Test
    void showAnnotationWhenAppearanceStreamIsNull() throws IOException {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        PDAnnotation annotation = new PDAnnotationCaret();

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }

    @Test
    void showAnnotationWhenAppearanceStreamIsNonNull() throws IOException {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        COSDictionary apDict = new COSDictionary();
        apDict.setItem(COSName.getPDFName("N"), new COSDictionary());
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(COSName.getPDFName("Type"), COSName.getPDFName("Annot"));
        annotationDict.setItem(COSName.getPDFName("Subtype"), COSName.getPDFName("Text"));
        annotationDict.setItem(COSName.getPDFName("AP"), apDict);
        PDAnnotation annotation = PDAnnotation.createAnnotation(annotationDict);

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }
}