package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;

public class PDShadingPattern_getExtendedGraphicsState_Test {

    @Test
    void getExtendedGraphicsState_initialCall_noExtGState() throws Exception {
        // Setup:
        // The plan specifies `new PDShadingPattern()`, but PDShadingPattern in PDFBox
        // requires a COSDictionary in its constructor. To make the test compilable
        // while adhering to the spirit of an initially empty pattern, we create
        // a new COSDictionary and pass it.
        COSDictionary cosObject = new COSDictionary();
        PDShadingPattern instance = new PDShadingPattern(cosObject);
        // Assumption: PDShadingPattern.getCOSObject() is a public method of the class under test
        // and returns the internal COSDictionary, which is initially empty for new PDShadingPattern().
        // No EXT_G_STATE entry is added to the internal COSDictionary.

        // Method calls:
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getExtendedGraphicsState_initialCall_withExtGState() throws Exception {
        // Setup:
        // The plan specifies `new PDShadingPattern()`, but PDShadingPattern in PDFBox
        // requires a COSDictionary in its constructor. To make the test compilable,
        // we create a new COSDictionary and pass it.
        COSDictionary cosObject = new COSDictionary();
        PDShadingPattern instance = new PDShadingPattern(cosObject);
        // Assumption: PDShadingPattern.getCOSObject() is a public method of the class under test
        // and returns the internal COSDictionary.
        
        COSDictionary extGStateDict = new COSDictionary();
        // The COSDictionary.setItem method is an instance method and takes two arguments.
        cosObject.setItem(COSName.EXT_G_STATE, extGStateDict);

        // Method calls:
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();

        // Assertions:
        assertNotNull(result);
        // Further assertions could check properties of PDExtendedGraphicsState if its methods were available.
    }

    @Test
    void getExtendedGraphicsState_subsequentCall_returnsCachedInstance() throws Exception {
        // Setup:
        // The plan specifies `new PDShadingPattern()`, but PDShadingPattern in PDFBox
        // requires a COSDictionary in its constructor. To make the test compilable,
        // we create a new COSDictionary and pass it.
        COSDictionary cosObject = new COSDictionary();
        PDShadingPattern instance = new PDShadingPattern(cosObject);
        // Assumption: PDShadingPattern.getCOSObject() is a public method of the class under test
        // and returns the internal COSDictionary.
        
        COSDictionary extGStateDict = new COSDictionary();
        // The COSDictionary.setItem method is an instance method and takes two arguments.
        cosObject.setItem(COSName.EXT_G_STATE, extGStateDict);
        
        PDExtendedGraphicsState firstResult = instance.getExtendedGraphicsState();

        // Method calls:
        PDExtendedGraphicsState secondResult = instance.getExtendedGraphicsState();

        // Assertions:
        assertNotNull(firstResult);
        assertSame(firstResult, secondResult);
    }
}