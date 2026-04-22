package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPopup_getParent_Test {

    @Test
    public void getParentReturnsMarkupAnnotationWhenParentExistsAndIsCorrectType() throws Exception {
        // Setup:
        COSDictionary popupDict = new COSDictionary();
        COSDictionary markupDict = new COSDictionary();
        markupDict.setItem(COSName.SUBTYPE, COSName.TEXT); // PDAnnotationText is a PDAnnotationMarkup
        String expectedRichContents = "Test Rich Contents";
        markupDict.setString(COSName.RC, expectedRichContents); // Set a property that can be retrieved via allowed method
        popupDict.setItem(COSName.PARENT, markupDict);
        PDAnnotationPopup instance = new PDAnnotationPopup(popupDict); // Use constructor to provide the dictionary

        // Method calls:
        PDAnnotationMarkup result = instance.getParent();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup);
        Assertions.assertEquals(expectedRichContents, result.getRichContents()); // Assert using an allowed method
    }

    @Test
    public void getParentReturnsNullWhenParentExistsButIsNotMarkupAnnotation() throws Exception {
        // Setup:
        COSDictionary popupDict = new COSDictionary();
        COSDictionary linkDict = new COSDictionary();
        linkDict.setItem(COSName.SUBTYPE, COSName.LINK); // PDAnnotationLink is not a PDAnnotationMarkup
        popupDict.setItem(COSName.PARENT, linkDict);
        PDAnnotationPopup instance = new PDAnnotationPopup(popupDict); // Use constructor to provide the dictionary

        // Method calls:
        PDAnnotationMarkup result = instance.getParent();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getParentReturnsNullWhenCreateAnnotationThrowsIOExceptionDueToMalformedBase() throws Exception {
        // Setup:
        COSDictionary popupDict = new COSDictionary();
        popupDict.setItem(COSName.PARENT, COSName.P); // COSName.P is not a COSDictionary, will cause IOException
        PDAnnotationPopup instance = new PDAnnotationPopup(popupDict); // Use constructor to provide the dictionary

        // Method calls:
        PDAnnotationMarkup result = instance.getParent();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getParentReturnsNullWhenParentEntryIsMissing() throws Exception {
        // Setup:
        COSDictionary popupDict = new COSDictionary(); // Create an empty dictionary
        PDAnnotationPopup instance = new PDAnnotationPopup(popupDict); // No item set for COSName.PARENT

        // Method calls:
        PDAnnotationMarkup result = instance.getParent();

        // Assertions:
        Assertions.assertNull(result);
    }
}