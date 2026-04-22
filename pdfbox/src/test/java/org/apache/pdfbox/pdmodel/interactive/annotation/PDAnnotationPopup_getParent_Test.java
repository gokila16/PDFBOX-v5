package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationPopup_getParent_Test {

    @Test
    void getParentReturnsMarkupAnnotationWhenParentIsMarkup() throws Exception {
        // Scenario: The popup annotation's parent entry points to a valid PDAnnotationMarkup object.
        // Covers branches: Branch 1, Branch 2, Branch 4
        // Setup:
        COSDictionary parentMarkupDict = new COSDictionary();
        PDAnnotationMarkup expectedParent = new PDAnnotationMarkup(parentMarkupDict);
        PDAnnotationPopup instance = new PDAnnotationPopup();
        COSDictionary popupDict = instance.getCOSObject();
        popupDict.setItem(COSName.PARENT, parentMarkupDict);
        // Method calls:
        PDAnnotationMarkup actualParent = instance.getParent();
        // Assertions:
        Assertions.assertSame(expectedParent, actualParent);
    }

    @Test
    void getParentReturnsNullWhenParentIsNotMarkup() throws Exception {
        // Scenario: The popup annotation's parent entry points to a PDAnnotation object that is not a PDAnnotationMarkup.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        COSDictionary parentAnnDict = new COSDictionary();
        PDAnnotation nonMarkupParent = new PDAnnotation(parentAnnDict);
        PDAnnotationPopup instance = new PDAnnotationPopup();
        COSDictionary popupDict = instance.getCOSObject();
        popupDict.setItem(COSName.PARENT, parentAnnDict);
        // Method calls:
        PDAnnotationMarkup actualParent = instance.getParent();
        // Assertions:
        Assertions.assertNull(actualParent);
    }

    @Test
    void getParentReturnsNullWhenParentEntryIsMissing() throws Exception {
        // Scenario: The popup annotation's dictionary does not contain a PARENT entry, leading to createAnnotation(null) returning null.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        PDAnnotationPopup instance = new PDAnnotationPopup();
        // The dictionary obtained via getCOSObject() is initially empty, so PARENT will be missing.
        // Method calls:
        PDAnnotationMarkup actualParent = instance.getParent();
        // Assertions:
        Assertions.assertNull(actualParent);
    }

    // The test case 'getParentReturnsNullWhenCreateAnnotationThrowsIOException' has been removed
    // because it relies on 'org.apache.pdfbox.cos.COSString', which is not listed in the
    // 'SOURCE FILE IMPORTS' and is not a JUnit 5 or Java SE class.
    // According to constraint #5: "If a class is not listed there and is not a JUnit 5 / Java SE class, remove it from the test."
    // And constraint #10: "If a specific assertion cannot be written due to access constraints, omit that test method entirely."
    // The setup for this test cannot be performed under the given constraints.
}