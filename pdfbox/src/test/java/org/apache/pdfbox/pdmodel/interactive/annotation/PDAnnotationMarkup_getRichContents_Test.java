package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;

public class PDAnnotationMarkup_getRichContents_Test {

    @Test
    public void getRichContentsReturnsStringWhenRCIsCOSString() throws Exception {
        // Scenario: Verifies that `getRichContents` returns the string value when the 'RC' entry in the underlying dictionary is a `COSString`.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        String expectedContent = "This is rich text content.";
        COSString cosString = new COSString(expectedContent);
        dictionary.setItem(COSName.RC, cosString);
        PDAnnotationMarkup instance = new PDAnnotationMarkup();
        instance.setCOSObject(dictionary);
        // Method calls:
        String actualRichContents = instance.getRichContents();
        // Assertions:
        assertEquals("This is rich text content.", actualRichContents);
    }

    @Test
    public void getRichContentsReturnsTextStringWhenRCIsCOSStream() throws Exception {
        // Scenario: Verifies that `getRichContents` returns the text string value when the 'RC' entry in the underlying dictionary is a `COSStream`.
        // Covers branches: Branch 2
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        dictionary.setItem(COSName.RC, cosStream);
        PDAnnotationMarkup instance = new PDAnnotationMarkup();
        instance.setCOSObject(dictionary);
        // Method calls:
        String actualRichContents = instance.getRichContents();
        // Assertions:
        assertEquals("", actualRichContents);
    }

    @Test
    public void getRichContentsReturnsNullWhenRCIsNeitherStringNorStream() throws Exception {
        // Scenario: Verifies that `getRichContents` returns `null` when the 'RC' entry in the underlying dictionary is present but is neither a `COSString` nor a `COSStream`.
        // Covers branches: Branch 3
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Use COSName.RC itself as a COSBase that is not COSString or COSStream
        dictionary.setItem(COSName.RC, COSName.RC);
        PDAnnotationMarkup instance = new PDAnnotationMarkup();
        instance.setCOSObject(dictionary);
        // Method calls:
        String actualRichContents = instance.getRichContents();
        // Assertions:
        assertNull(actualRichContents);
    }

    @Test
    public void getRichContentsReturnsNullWhenRCIsMissing() throws Exception {
        // Scenario: Verifies that `getRichContents` returns `null` when the 'RC' entry is missing from the underlying dictionary.
        // Covers branches: Branch 3
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // RC entry is not set, so getDictionaryObject(COSName.RC) will return null.
        PDAnnotationMarkup instance = new PDAnnotationMarkup();
        instance.setCOSObject(dictionary);
        // Method calls:
        String actualRichContents = instance.getRichContents();
        // Assertions:
        assertNull(actualRichContents);
    }
}