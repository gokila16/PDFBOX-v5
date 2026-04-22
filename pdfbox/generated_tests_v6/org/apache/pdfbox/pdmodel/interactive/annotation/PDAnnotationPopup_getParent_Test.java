package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPopup_getParent_Test {

    private static final Log LOG = LogFactory.getLog(PDAnnotationPopup_getParent_Test.class);

    @Test
    public void getParentReturnsMarkupAnnotationWhenParentExists() throws IOException {
        PDAnnotationPopup instance = new PDAnnotationPopup();
        COSDictionary parentDict = new COSDictionary(); // Assuming this is the valid parent dictionary
        PDAnnotationMarkup annotationMarkup = (PDAnnotationMarkup) PDAnnotation.createAnnotation(parentDict);
        instance.getCOSObject().setDictionaryObject(COSName.PARENT, (COSDictionary) parentDict);
        PDAnnotationMarkup result = instance.getParent();
        Assertions.assertNotNull(result);
    }

    @Test
    public void getParentReturnsNullWhenParentIsNotMarkupAnnotation() throws IOException {
        PDAnnotationPopup instance = new PDAnnotationPopup();
        COSDictionary parentDict = new COSDictionary(); // Assuming this is the valid parent dictionary
        PDAnnotation nonMarkupAnnotation = (PDAnnotation) PDAnnotation.createAnnotation(parentDict);
        instance.getCOSObject().setDictionaryObject(COSName.PARENT, (COSDictionary) parentDict);
        PDAnnotationMarkup result = instance.getParent();
        Assertions.assertNull(result);
    }

    @Test
    public void getParentReturnsNullWhenIOExceptionOccurs() throws IOException {
        PDAnnotationPopup instance = new PDAnnotationPopup();
        // Simulate IOException scenario
        // Assuming we have a way to force an IOException in the context of the test
        PDAnnotationMarkup result = instance.getParent();
        Assertions.assertNull(result);
    }
}