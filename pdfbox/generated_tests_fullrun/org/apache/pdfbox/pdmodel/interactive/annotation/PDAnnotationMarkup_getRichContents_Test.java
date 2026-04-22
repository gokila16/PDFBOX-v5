package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;

public class PDAnnotationMarkup_getRichContents_Test {

    @Test
    public void getRichContents_returnsStringWhenRCIsCOSString() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        String expectedContent = "This is rich text content.";
        COSString cosString = new COSString(expectedContent);
        dictionary.setItem(COSName.RC, cosString);
        PDAnnotationMarkup instance = new PDAnnotationMarkup(dictionary);

        // Method calls:
        String actualResult = instance.getRichContents();

        // Assertions:
        assertEquals(expectedContent, actualResult);
    }

    @Test
    public void getRichContents_returnsNullWhenRCIsNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotationMarkup instance = new PDAnnotationMarkup(dictionary);

        // Method calls:
        String actualResult = instance.getRichContents();

        // Assertions:
        assertNull(actualResult);
    }

    @Test
    public void getRichContents_returnsNullWhenRCIsOtherCOSBaseType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Using COSDictionary itself as an example of another COSBase type
        COSDictionary otherCOSBase = new COSDictionary();
        dictionary.setItem(COSName.RC, otherCOSBase);
        PDAnnotationMarkup instance = new PDAnnotationMarkup(dictionary);

        // Method calls:
        String actualResult = instance.getRichContents();

        // Assertions:
        assertNull(actualResult);
    }
}