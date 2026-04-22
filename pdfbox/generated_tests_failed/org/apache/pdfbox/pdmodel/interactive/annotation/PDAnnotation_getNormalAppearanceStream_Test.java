package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotation_getNormalAppearanceStream_Test {

    @Test
    void getNormalAppearanceStream_appearanceDictIsNull() throws Exception {
        // Scenario: Verifies that null is returned when the internal `getAppearance()` method implicitly returns null (i.e., no appearance dictionary is set).
        // Covers branches: Branch 1 (true)
        // Setup:
        COSDictionary annotationDict = new COSDictionary();
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getNormalAppearanceStream_normalAppearanceIsNull() throws Exception {
        // Scenario: Verifies that null is returned when `getAppearance()` returns a dictionary, but `getNormalAppearance()` on that dictionary implicitly returns null (i.e., no normal appearance entry is set).
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        COSDictionary apDictCOS = new COSDictionary();
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(new COSName("AP"), apDictCOS);
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getNormalAppearanceStream_isSubDictionaryReturnsTrueAndStateFound() throws Exception {
        // Scenario: Verifies that the correct appearance stream is returned when the normal appearance is a sub-dictionary and the appearance state is found within it.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup:
        COSName stateName = new COSName("On");
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream expectedStream = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream(new COSDictionary());
        COSDictionary normalAppearanceSubDictCOS = new COSDictionary();
        normalAppearanceSubDictCOS.setItem(stateName, expectedStream.getCOSObject()); // Assuming getCOSObject() returns COSStream
        COSDictionary apDictCOS = new COSDictionary();
        apDictCOS.setItem(new COSName("N"), normalAppearanceSubDictCOS);
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(new COSName("AP"), apDictCOS);
        annotationDict.setItem(new COSName("AS"), stateName);
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertEquals(expectedStream, result);
    }

    @Test
    void getNormalAppearanceStream_isSubDictionaryReturnsTrueAndStateNotFound() throws Exception {
        // Scenario: Verifies that null is returned when the normal appearance is a sub-dictionary but the appearance state is not found in it.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup:
        COSName stateName = new COSName("Off"); // State not present in the sub-dictionary
        COSName existingStateName = new COSName("On");
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream dummyStream = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream(new COSDictionary());
        COSDictionary normalAppearanceSubDictCOS = new COSDictionary();
        normalAppearanceSubDictCOS.setItem(existingStateName, dummyStream.getCOSObject());
        COSDictionary apDictCOS = new COSDictionary();
        apDictCOS.setItem(new COSName("N"), normalAppearanceSubDictCOS);
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(new COSName("AP"), apDictCOS);
        annotationDict.setItem(new COSName("AS"), stateName);
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getNormalAppearanceStream_isSubDictionaryReturnsTrueAndAppearanceStateIsNull() throws Exception {
        // Scenario: Verifies that null is returned when the normal appearance is a sub-dictionary but `getAppearanceState()` implicitly returns null.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup:
        COSName existingStateName = new COSName("On");
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream dummyStream = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream(new COSDictionary());
        COSDictionary normalAppearanceSubDictCOS = new COSDictionary();
        normalAppearanceSubDictCOS.setItem(existingStateName, dummyStream.getCOSObject());
        COSDictionary apDictCOS = new COSDictionary();
        apDictCOS.setItem(new COSName("N"), normalAppearanceSubDictCOS);
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(new COSName("AP"), apDictCOS);
        // No "AS" entry in annotationDict, so getAppearanceState() will return null
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getNormalAppearanceStream_isSubDictionaryReturnsFalse() throws Exception {
        // Scenario: Verifies that the appearance stream is returned directly when the normal appearance is not a sub-dictionary (i.e., it's a direct stream).
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false)
        // Setup:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream expectedStream = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream(new COSDictionary());
        COSDictionary apDictCOS = new COSDictionary();
        apDictCOS.setItem(new COSName("N"), expectedStream.getCOSObject()); // Set /N to a COSStream, not a COSDictionary
        COSDictionary annotationDict = new COSDictionary();
        annotationDict.setItem(new COSName("AP"), apDictCOS);
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation annotation = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation(annotationDict);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream result = annotation.getNormalAppearanceStream();
        // Assertions:
        Assertions.assertEquals(expectedStream, result);
    }
}