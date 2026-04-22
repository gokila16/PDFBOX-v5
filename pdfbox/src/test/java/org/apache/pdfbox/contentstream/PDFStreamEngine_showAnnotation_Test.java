package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_showAnnotation_Test {

    @Test
    void showsAnnotationWithAppearanceStream() throws IOException {
        // Setup:
        COSDictionary annotationDict = new COSDictionary();
        COSDictionary appearanceDict = new COSDictionary();
        COSStream normalAppearanceStream = new COSStream();
        appearanceDict.setItem(COSName.N, normalAppearanceStream);
        annotationDict.setItem(COSName.AP, appearanceDict);
        PDAnnotation annotation = PDAnnotation.createAnnotation(annotationDict);
        PDFStreamEngine instance = new PDFTextStripper();

        // Method calls:
        instance.showAnnotation(annotation);
        // Assertions:
        // No exception is thrown, indicating successful execution.
    }

    @Test
    void showsAnnotationWithoutAppearanceStream() throws IOException {
        // Setup:
        PDAnnotation annotation = new PDAnnotationCaret();
        PDFStreamEngine instance = new PDFTextStripper();

        // Method calls:
        instance.showAnnotation(annotation);
        // Assertions:
        // No exception is thrown, indicating successful execution without processing an appearance stream.
    }

    @Test
    void throwsIOExceptionWhenProcessingMalformedAppearanceStream() {
        // Setup:
        COSDictionary annotationDict = new COSDictionary();
        COSDictionary appearanceDict = new COSDictionary();
        COSStream malformedAppearanceStream = new COSStream();
        // An empty COSStream is used here, assuming that processAnnotation would expect valid content
        // and throw an IOException if the stream is empty or malformed.
        appearanceDict.setItem(COSName.N, malformedAppearanceStream);
        annotationDict.setItem(COSName.AP, appearanceDict);
        PDAnnotation annotation = PDAnnotation.createAnnotation(annotationDict);
        PDFStreamEngine instance = new PDFTextStripper();

        // Method calls:
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.showAnnotation(annotation));
    }
}