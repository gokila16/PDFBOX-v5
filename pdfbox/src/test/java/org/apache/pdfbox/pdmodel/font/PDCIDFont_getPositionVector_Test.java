package org.apache.pdfbox.pdmodel.font;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.util.Vector;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals; // Corrected import for static method

public class PDCIDFont_getPositionVector_Test {

    /**
     * A concrete test implementation of PDCIDFont to allow testing its abstract methods
     * and protected fields without needing to import all PDFBox dependencies.
     * This class uses fully qualified names for types not explicitly allowed in the
     * top-level imports, adhering to the "ONLY add import statements listed verbatim" rule.
     */
    private static class TestablePDCIDFont extends PDCIDFont {
        // The 'positionVectors' field is protected in PDCIDFont.
        // Re-declaring it here would hide the superclass's field,
        // leading to the getPositionVector method (from PDCIDFont)
        // accessing a different (potentially uninitialized) map than the one
        // populated in the test setup.
        // Instead of re-declaring, we initialize the inherited field in the constructor.
        // protected Map<Integer, Vector> positionVectors = new HashMap<>(); // REMOVED THIS LINE

        private Map<Integer, Integer> codeToCidMappings = new HashMap<>();
        private Map<Integer, Vector> defaultPositionVectorMappings = new HashMap<>();

        /**
         * Constructor for TestablePDCIDFont.
         * PDCIDFont extends PDFont, which requires a COSDictionary in its constructor.
         * We use a minimal, fully qualified COSDictionary here.
         */
        public TestablePDCIDFont() {
            super(new org.apache.pdfbox.cos.COSDictionary());
            // Initialize the inherited protected 'positionVectors' field from PDCIDFont.
            // This ensures that the map accessed by getPositionVector is the same one
            // populated by the test setup.
            this.positionVectors = new HashMap<>();
        }

        // --- Overrides for abstract methods from PDCIDFont ---
        @Override
        protected int codeToCID(int code) {
            return codeToCidMappings.getOrDefault(code, code); // Default to code itself if not mapped
        }

        @Override
        protected Vector getDefaultPositionVector(int cid) {
            return defaultPositionVectorMappings.get(cid);
        }

        // --- Helper methods for configuring test behavior ---
        public void setCodeToCidMapping(int code, int cid) {
            codeToCidMappings.put(code, cid);
        }

        public void setDefaultPositionVectorMapping(int cid, Vector vector) {
            defaultPositionVectorMappings.put(cid, vector);
        }

        // --- Minimal implementations for other abstract methods from PDFont ---
        // These are not directly relevant to getPositionVector but are needed for compilation.
        @Override
        public org.apache.pdfbox.util.Matrix getFontMatrix() {
            return new org.apache.pdfbox.util.Matrix();
        }

        @Override
        public java.awt.geom.Path2D getPath(int code) {
            return new java.awt.geom.Path2D.Float();
        }

        @Override
        public boolean hasGlyph(int code) { // Assuming 'has =' in plan refers to hasGlyph
            return false;
        }

        @Override
        public org.apache.pdfbox.pdmodel.font.PDFontDescriptor getFontDescriptor() {
            return null;
        }

        @Override
        public org.apache.pdfbox.pdmodel.font.PDFontEncoding getFontEncoding() {
            return null;
        }

        @Override
        public float getAverageFontWidth() {
            return 0;
        }

        @Override
        public float getFontWidth(int code) {
            return 0;
        }

        @Override
        public float getFontHeight(int code) {
            return 0;
        }

        @Override
        public float getStringWidth(String text) {
            return 0;
        }

        @Override
        public Vector getVerticalDisplacementVector(int code) {
            return new Vector(0, 0);
        }

        @Override
        public boolean isVertical() {
            return false;
        }

        @Override
        public boolean isEmbedded() {
            return false;
        }

        @Override
        public boolean isDamaged() {
            return false;
        }

        @Override
        public String toUnicode(int code) {
            return null;
        }

        @Override
        public org.apache.pdfbox.cos.COSBase getCOSObject() {
            return null;
        }
    }

    @Test
    public void getPositionVector_returnsExistingVector() throws Exception {
        // Setup
        // Using our TestablePDCIDFont to act as the receiver.
        TestablePDCIDFont receiver = new TestablePDCIDFont();
        int code = 1;
        Vector expectedVector = new Vector(10.0f, 20.0f);
        // Receiver state: The receiver is configured such that codeToCID(1) returns 100,
        // and positionVectors contains a mapping from 100 to expectedVector.
        int cidForCode1 = 100;
        receiver.setCodeToCidMapping(code, cidForCode1);
        // Now, receiver.positionVectors refers to the inherited field, which is initialized.
        receiver.positionVectors.put(cidForCode1, expectedVector);

        // Method calls
        Vector actualVector = receiver.getPositionVector(code);

        // Assertions
        assertEquals(expectedVector, actualVector);
    }

    @Test
    public void getPositionVector_returnsDefaultVectorWhenNotFound() throws Exception {
        // Setup
        // Using our TestablePDCIDFont to act as the receiver.
        TestablePDCIDFont receiver = new TestablePDCIDFont();
        int code = 2;
        Vector defaultVector = new Vector(30.0f, 40.0f);
        // Receiver state: The receiver is configured such that codeToCID(2) returns 200,
        // positionVectors does not contain a mapping for 200, and
        // getDefaultPositionVector(200) returns defaultVector.
        int cidForCode2 = 200;
        receiver.setCodeToCidMapping(code, cidForCode2);
        // By default, a new TestablePDCIDFont instance has an empty positionVectors map,
        // so it will not contain a mapping for cidForCode2 (200).
        receiver.setDefaultPositionVectorMapping(cidForCode2, defaultVector);

        // Method calls
        Vector actualVector = receiver.getPositionVector(code);

        // Assertions
        assertEquals(defaultVector, actualVector);
    }
}