package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDExtendedGraphicsState_getLineDashPattern_Test {

    @Test
    public void getLineDashPatternReturnsNullWhenDNotDefined() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Conceptual setup: The internal COSDictionary of 'instance' does not contain an entry for COSName.D.
        // This is the default state for a newly constructed PDExtendedGraphicsState if no other setup is performed.
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getLineDashPatternReturnsNullWhenDArraySizeIsNotTwo() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Conceptual setup: The internal COSDictionary of 'instance' contains COSName.D mapped to a COSArray
        // with a size other than 2 (e.g., an empty array, an array with one element, or an array with three elements).
        // For example, a COSArray containing only one COSArray:
        // COSArray dp = new COSArray();
        // COSArray dashArray = new COSArray();
        // dp.add(dashArray);
        // Assume dict.setItem(COSName.D, dp);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        COSArray dp = new COSArray();
        COSArray dashArray = new COSArray(); // An empty COSArray
        dp.add(dashArray); // dp now has size 1
        dict.setItem(COSName.D, dp);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getLineDashPatternReturnsNullWhenDashArrayIsNotCOSArray() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Conceptual setup: The internal COSDictionary of 'instance' contains COSName.D mapped to a COSArray of size 2.
        // The first element (index 0) is a COSNumber (e.g., COSNumber.get("1")), and the second element (index 1) is a COSNumber (e.g., COSNumber.get("0")).
        // COSArray dp = new COSArray();
        // COSNumber invalidDashArray = COSNumber.get("1");
        // COSNumber phase = COSNumber.get("0");
        // dp.add(invalidDashArray);
        // dp.add(phase);
        // Assume dict.setItem(COSName.D, dp);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        COSArray dp = new COSArray();
        COSNumber invalidDashArray = COSNumber.get("1");
        COSNumber phase = COSNumber.get("0");
        dp.add(invalidDashArray);
        dp.add(phase);
        dict.setItem(COSName.D, dp);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getLineDashPatternReturnsNullWhenPhaseIsNotCOSNumber() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Conceptual setup: The internal COSDictionary of 'instance' contains COSName.D mapped to a COSArray of size 2.
        // The first element (index 0) is a COSArray (e.g., new COSArray()), and the second element (index 1) is a COSArray (e.g., new COSArray()).
        // COSArray dp = new COSArray();
        // COSArray dashArray = new COSArray();
        // COSArray invalidPhase = new COSArray();
        // dp.add(dashArray);
        // dp.add(invalidPhase);
        // Assume dict.setItem(COSName.D, dp);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        COSArray dp = new COSArray();
        COSArray dashArray = new COSArray();
        COSArray invalidPhase = new COSArray(); // This is not a COSNumber
        dp.add(dashArray);
        dp.add(invalidPhase);
        dict.setItem(COSName.D, dp);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getLineDashPatternReturnsCorrectPatternWhenValid() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Conceptual setup: The internal COSDictionary of 'instance' contains COSName.D mapped to a COSArray of size 2.
        // The first element (index 0) is a COSArray (e.g., [3 2]), and the second element (index 1) is a COSNumber (e.g., 0).
        // COSArray dp = new COSArray();
        // COSArray dashArray = new COSArray();
        // dashArray.add(COSNumber.get("3"));
        // dashArray.add(COSNumber.get("2"));
        // COSNumber phase = COSNumber.get("0");
        // dp.add(dashArray);
        // dp.add(phase);
        // Assume dict.setItem(COSName.D, dp);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        COSArray dp = new COSArray();
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("3"));
        dashArray.add(COSNumber.get("2"));
        COSNumber phase = COSNumber.get("0");
        dp.add(dashArray);
        dp.add(phase);
        dict.setItem(COSName.D, dp);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);

        // Method calls:
        PDLineDashPattern result = instance.getLineDashPattern();

        // Assertions:
        assertNotNull(result);
        // Further assertions on the content of PDLineDashPattern are not possible due to API limitations
        // (PDLineDashPattern only exposes getCOSObject() in DEPENDENCY SIGNATURES).
    }
}