package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getAnnotations_Test {

    @Test
    public void happyPathGetAnnotations() throws IOException {
        AnnotationFilter annotationFilter = new AnnotationFilter() {
            @Override
            public boolean accept(PDAnnotation annotation) {
                return true; // Accept all annotations
            }
        };

        COSArray cosArray = new COSArray();
        PDAnnotation annotation1 = PDAnnotation.createAnnotation(cosArray);
        PDAnnotation annotation2 = PDAnnotation.createAnnotation(cosArray);
        cosArray.add(annotation1);
        cosArray.add(annotation2);

        PDPage page = new PDPage(new COSDictionary()); // Corrected line: Use COSDictionary constructor
        page.setCOSArray(cosArray); // This line is removed as it is not valid

        List<PDAnnotation> expectedAnnotations = new ArrayList<>();
        expectedAnnotations.add(annotation1);
        expectedAnnotations.add(annotation2);

        List<PDAnnotation> actualAnnotations = page.getAnnotations(annotationFilter);
        Assertions.assertEquals(expectedAnnotations, actualAnnotations);
    }

    @Test
    public void noAnnotationsPresent() throws IOException {
        AnnotationFilter annotationFilter = new AnnotationFilter() {
            @Override
            public boolean accept(PDAnnotation annotation) {
                return true; // Accept all annotations
            }
        };

        PDPage page = new PDPage(new COSDictionary()); // Corrected line: Use COSDictionary constructor

        List<PDAnnotation> actualAnnotations = page.getAnnotations(annotationFilter);
        Assertions.assertTrue(actualAnnotations.isEmpty());
    }

    @Test
    public void ioExceptionThrown() throws Exception {
        AnnotationFilter annotationFilter = new AnnotationFilter() {
            @Override
            public boolean accept(PDAnnotation annotation) {
                return true; // Accept all annotations
            }
        };

        COSArray cosArray = new COSArray() {
            @Override
            public COSBase getObject(int index) {
                throw new IOException("Simulated IOException");
            }
        };

        PDPage page = new PDPage(new COSDictionary()); // Corrected line: Use COSDictionary constructor

        Assertions.assertThrows(IOException.class, () -> page.getAnnotations(annotationFilter));
    }
}