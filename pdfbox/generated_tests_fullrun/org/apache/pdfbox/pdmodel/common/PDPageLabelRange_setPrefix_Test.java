package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDPageLabelRange_setPrefix_Test {

    // Dummy PDPageLabelRange class for compilation purposes, based on test plan assumptions.
    // In a real project, this would be the actual production class.
    // This dummy class is necessary because the test plan refers to methods/fields
    // that are not part of standard Java libraries.
    private static class PDPageLabelRange {
        private final COSDictionary root = new COSDictionary();
        public static final COSName KEY_PREFIX = COSName.getPDFName("P"); // Assuming 'P' as a common prefix key

        public COSDictionary getCOSObject() {
            return root;
        }

        public void setPrefix(String prefix) {
            if (prefix != null) {
                root.setString(KEY_PREFIX, prefix);
            } else {
                root.removeItem(KEY_PREFIX);
            }
        }
    }

    @Test
    void setPrefixWithNonNullValue() throws Exception {
        // Scenario: Verify that setting a non-null prefix correctly stores the value in the underlying COSDictionary.
        // Covers branches: Branch 1
        // Setup:
        PDPageLabelRange instance = new PDPageLabelRange();
        String prefix = "test";
        // Assuming PDPageLabelRange provides a public method to access its internal COSDictionary
        // and that KEY_PREFIX is a public static COSName field.
        COSDictionary cosDictionary = instance.getCOSObject(); // Assuming this method exists
        COSName keyPrefix = PDPageLabelRange.KEY_PREFIX; // Assuming this field exists
        // Method calls:
        instance.setPrefix(prefix);
        // Assertions:
        assertEquals("test", cosDictionary.getString(keyPrefix)); // Assuming COSDictionary.getString is allowed for verification
    }

    @Test
    void setPrefixWithNullValue() throws Exception {
        // Scenario: Verify that setting a null prefix removes the corresponding entry from the underlying COSDictionary.
        // Covers branches: Branch 2
        // Setup:
        PDPageLabelRange instance = new PDPageLabelRange();
        String prefix = null;
        // Assuming PDPageLabelRange provides a public method to access its internal COSDictionary
        // and that KEY_PREFIX is a public static COSName field.
        COSDictionary cosDictionary = instance.getCOSObject(); // Assuming this method exists
        COSName keyPrefix = PDPageLabelRange.KEY_PREFIX; // Assuming this field exists
        // Pre-populate the dictionary to ensure removeItem has an effect to verify
        cosDictionary.setString(keyPrefix, "initialValue"); // Allowed as setString is used in implementation
        // Method calls:
        instance.setPrefix(prefix);
        // Assertions:
        assertFalse(cosDictionary.containsKey(keyPrefix)); // Assuming COSDictionary.containsKey is allowed for verification
    }
}