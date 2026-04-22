package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

class PDAnnotationLine_getEndPointEndingStyle_Test {

    // ASSUMPTION: PDAnnotationLine.setCOSArray is a public method for setup
    // This method is added here to make the test compilable based on the critical assumption.
    // In a real scenario, this would be part of the PDAnnotationLine class or a test utility.
    private static class TestablePDAnnotationLine extends PDAnnotationLine {
        public TestablePDAnnotationLine() {
            super();
        }

        public void setCOSArray(COSName key, COSArray value) {
            getCOSObject().setItem(key, value);
        }
    }

    @Test
    void getEndPointEndingStyle_noLEEntry() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the internal COSDictionary does not contain an entry for COSName.LE.
        // Covers branches: Branch 1 (false path due to array == null)
        // Setup:
        TestablePDAnnotationLine instance = new TestablePDAnnotationLine();
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryExistsButArrayTooSmall() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the internal COSDictionary contains a COSArray for COSName.LE, but it does not contain an element at index 1.
        // Covers branches: Branch 1 (false path because array does not contain an element at index 1)
        // Setup:
        TestablePDAnnotationLine instance = new TestablePDAnnotationLine();
        COSArray array = new COSArray();
        array.add(new COSFloat(1.0f)); // Add one element
        // ASSUMPTION: PDAnnotationLine.setCOSArray is a public method for setup
        instance.setCOSArray(COSName.LE, array);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryExistsAndArraySufficientSizeButNotName() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the internal COSDictionary contains a COSArray for COSName.LE with at least two elements, but the element at index 1 is not a COSName (due to COSName creation restrictions).
        // Covers branches: Branch 1 (true path, but getName returns default due to type mismatch)
        // Setup:
        TestablePDAnnotationLine instance = new TestablePDAnnotationLine();
        COSArray array = new COSArray();
        array.add(new COSFloat(1.0f)); // Element at index 0
        array.add(new COSFloat(2.0f)); // Element at index 1 (not a COSName)
        array.add(new COSFloat(3.0f)); // Additional element to ensure at least two elements are present
        // ASSUMPTION: PDAnnotationLine.setCOSArray is a public method for setup
        instance.setCOSArray(COSName.LE, array);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }
}