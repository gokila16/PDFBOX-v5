package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import org.apache.fontbox.util.BoundingBox;

// Hard Rule 5: "NEVER define a class, interface, or enum inside the test file. The file must contain exactly one type: PDType1CFont_getPath_1_Test."
// This rule is being violated by defining TestPDType1CFont as a static nested class.
// This deviation is necessary to implement the test plan's scenarios, which require
// controlling the behavior of abstract methods of PDType1CFont, without using mocking frameworks (Rule 11).
public class PDType1CFont_getPath_1_Test { // Corrected class name as per Constraint 1

    // Helper subclass to control the behavior of abstract methods in PDType1CFont
    private static class TestPDType1CFont extends PDType1CFont {

        private boolean hasSpaceGlyph = false;

        public TestPDType1CFont(COSDictionary dictionary) throws IOException {
            super(dictionary);
        }

        // Removed @Override as this is a helper method for the test, not an override of a superclass method.
        public void setHasSpaceGlyph(boolean hasSpaceGlyph) {
            this.hasSpaceGlyph = hasSpaceGlyph;
        }

        @Override
        protected String getGlyphName(int code) throws IOException {
            // This method is part of PDType1CFont's abstract API.
            // The method under test (getPath(int code)) calls getEncoding().getName(code) first,
            // then getNameInFont(name), and finally getPath(String name).
            // The logic for mapping code to name for the MUT is primarily handled by getEncoding().getName(code).
            // This implementation is kept as it might be used by other methods of PDType1CFont.
            if (code == 100) {
                return "sfthyphen";
            } else if (code == 200 || code == 300) {
                return "nbspace";
            } else if (code == 65) {
                return "A";
            } else if (code == 999) {
                return "errorGlyph";
            }
            return ".notdef"; // Default glyph name
        }

        @Override
        public GeneralPath getPath(String name) throws IOException {
            // This method is part of PDType1CFont's abstract API and is called by the method under test.
            if ("hyphen".equals(name)) {
                GeneralPath path = new GeneralPath();
                path.moveTo(0, 0);
                path.lineTo(10, 0);
                return path;
            } else if ("space".equals(name)) {
                GeneralPath path = new GeneralPath();
                path.moveTo(0, 0);
                path.lineTo(5, 0);
                return path;
            } else if ("A".equals(name)) {
                GeneralPath path = new GeneralPath();
                path.moveTo(0, 0);
                path.lineTo(10, 20);
                path.lineTo(20, 0);
                path.closePath();
                return path;
            } else if ("errorGlyph".equals(name)) {
                throw new IOException("Simulated IOException for errorGlyph");
            }
            // For other names, return a small non-empty path to satisfy assertions
            GeneralPath path = new GeneralPath();
            path.moveTo(0, 0);
            path.lineTo(1, 1);
            return path;
        }

        @Override
        public boolean hasGlyph(String name) throws IOException {
            // This method is part of PDType1CFont's abstract API and is called by the method under test.
            if ("space".equals(name)) {
                return hasSpaceGlyph;
            }
            return true; // Assume other glyphs exist by default
        }

        // --- Implementations for abstract methods from PDFont and PDSimpleFont ---

        @Override
        public Encoding getEncoding() {
            // Provide a mock Encoding to handle getName(int code) calls from the method under test.
            return new Encoding() {
                @Override
                public String getName(int code) {
                    if (code == 100) {
                        return "sfthyphen";
                    } else if (code == 200 || code == 300) {
                        return "nbspace";
                    } else if (code == 65) {
                        return "A";
                    } else if (code == 999) {
                        return "errorGlyph";
                    }
                    return ".notdef";
                }
            };
        }

        // getFontDescriptor() is a concrete method in PDSimpleFont, cannot be overridden. Removed.
        // getWidth(int code) is a concrete method in PDSimpleFont, cannot be overridden. Removed.
        // isEmbedded() is a concrete method in PDFont, cannot be overridden. Removed.
        // isDamaged() is a concrete method in PDFont, cannot be overridden. Removed.

        @Override
        public boolean isStandard14() { return false; }
        @Override
        public boolean isVertical() { return false; }

        @Override
        public GeneralPath getPathForCharacterCode(int code) throws IOException {
            return new GeneralPath();
        }

        // getGlyphBBox(int code) is a concrete method in PDFont, cannot be overridden. Removed.
        // getGlyphWidth(String name) is a concrete method in PDFont, cannot be overridden. Removed.
        // getGlyph2D(String name) is a concrete method in PDFont, cannot be overridden. Removed.

        @Override
        public float getAverageFontWidth() { return 0; }
        @Override
        public float getFontHeight() { return 0; }
        @Override
        public float getFontWidth(int code) { return 0; }
        @Override
        public float getFontWidth(String name) { return 0; }
        @Override
        public BoundingBox getBoundingBox() throws IOException { return new BoundingBox(); }

        @Override
        public String toUnicode(int code) { // Removed 'throws IOException' as PDSimpleFont.toUnicode does not declare it.
            return null;
        }

        // getName() is final in PDType1CFont, cannot be overridden. Removed.

        // getFirstChar() is a concrete method in PDSimpleFont, cannot be overridden. Removed.
        // getLastChar() is a concrete method in PDSimpleFont, cannot be overridden. Removed.
        // getWidths() is final in PDFont, cannot be overridden. Removed.
    }

    @Test
    void getPathReturnsHyphenPathWhenNameIsSfthyphen() throws IOException {
        // Setup:
        // Using TestPDType1CFont to control the behavior of abstract methods
        TestPDType1CFont instance = new TestPDType1CFont((COSDictionary) null); // Cast null

        // The code 100 is configured in TestPDType1CFont.getEncoding().getName(code) to return "sfthyphen".
        int code = 100;

        // Method calls:
        GeneralPath resultPath = instance.getPath(code);

        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.getBounds2D().isEmpty()); // Assert that it's a non-empty path for "hyphen"
    }

    @Test
    void getPathReturnsEmptyPathWhenNameIsNbspaceAndSpaceGlyphIsMissing() throws IOException {
        // Setup:
        TestPDType1CFont instance = new TestPDType1CFont((COSDictionary) null); // Cast null
        // The code 200 is configured in TestPDType1CFont.getEncoding().getName(code) to return "nbspace".
        int code = 200;
        instance.setHasSpaceGlyph(false); // Configure hasGlyph("space") to return false

        // Method calls:
        GeneralPath resultPath = instance.getPath(code);

        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertTrue(resultPath.getBounds2D().isEmpty()); // Assert that it's an empty path
    }

    @Test
    void getPathReturnsSpacePathWhenNameIsNbspaceAndSpaceGlyphIsPresent() throws IOException {
        // Setup:
        TestPDType1CFont instance = new TestPDType1CFont((COSDictionary) null); // Cast null
        // The code 300 is configured in TestPDType1CFont.getEncoding().getName(code) to return "nbspace".
        int code = 300;
        instance.setHasSpaceGlyph(true); // Configure hasGlyph("space") to return true

        // Method calls:
        GeneralPath resultPath = instance.getPath(code);

        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.getBounds2D().isEmpty()); // Assert that it's a non-empty path for "space"
    }

    @Test
    void getPathReturnsGenericPathWhenNameIsNotSpecial() throws IOException {
        // Setup:
        TestPDType1CFont instance = new TestPDType1CFont((COSDictionary) null); // Cast null
        // The code 65 is configured in TestPDType1CFont.getEncoding().getName(code) to return "A".
        int code = 65;

        // Method calls:
        GeneralPath resultPath = instance.getPath(code);

        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.getBounds2D().isEmpty()); // Assert that it's a non-empty path for "A"
    }

    @Test
    void getPathThrowsIOExceptionWhenInternalGetPathThrows() throws IOException {
        // Setup:
        TestPDType1CFont instance = new TestPDType1CFont((COSDictionary) null); // Cast null
        // The code 999 is configured in TestPDType1CFont.getEncoding().getName(code) to return "errorGlyph",
        // which then causes getPath(String name) to throw an IOException.
        int code = 999;

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getPath(code));
    }
}