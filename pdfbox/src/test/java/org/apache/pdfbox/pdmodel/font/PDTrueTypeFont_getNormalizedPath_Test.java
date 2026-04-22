package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDTrueTypeFont_getNormalizedPath_Test {

    // Helper class to stub PDTrueTypeFont's behavior for testing purposes.
    // This static nested class allows overriding methods that getNormalizedPath depends on,
    // enabling the "Conceptual setup" described in the test plan without using Mockito or reflection.
    static class TestPDTrueTypeFont extends PDTrueTypeFont {
        boolean mockIsPostScript;
        GeneralPath mockPathForPostScript; // Corresponds to getPathFromOutlines(code) in test plan
        int mockGID;
        boolean mockIsEmbedded;
        boolean mockIsStandard14;
        GeneralPath mockPathForNonPostScript; // Corresponds to getPath(code) in test plan
        int mockUnitsPerEm;

        TestPDTrueTypeFont() throws IOException {
            // PDTrueTypeFont's protected constructor requires a COSDictionary.
            // Passing null as per the test plan's setup.
            super((COSDictionary) null); // Cast null to COSDictionary to avoid ambiguity
        }

        @Override
        public boolean isPostScript() {
            return mockIsPostScript;
        }

        @Override
        protected int codeToGID(int code) throws IOException {
            return mockGID;
        }

        @Override
        public boolean isEmbedded() {
            return mockIsEmbedded;
        }

        @Override
        public boolean isStandard14() {
            return mockIsStandard14;
        }

        @Override
        public GeneralPath getPath(int code) throws IOException {
            // The test plan conceptually distinguishes between getPathFromOutlines(code)
            // and getPath(code) based on the isPostScript() flag.
            // This override simulates that distinction by returning the appropriate mock path.
            if (mockIsPostScript) {
                // In the actual PDTrueTypeFont, getPath(code) is called when isPostScript() is false.
                // However, the mock setup for getPath(code) is used for non-PostScript cases.
                // The mockPathForPostScript is conceptually for getPathFromOutlines(code).
                // To align with the test plan's conceptual setup, we return the non-PostScript path here
                // if this method is called in a non-PostScript context.
                // The actual method under test calls getPathFromOutlines(code) if isPostScript() is true,
                // and getPath(code) if isPostScript
() is false.
                // So, if this mock getPath is called, it means isPostScript() is false.
                return mockPathForNonPostScript;
            } else {
                return mockPathForNonPostScript;
            }
        }

        // This method is called by the actual getNormalizedPath when isPostScript() is true.
        // We need to override it to return the mockPathForPostScript.
        @Override
        protected GeneralPath getPathFromOutlines(int code) throws IOException {
            return mockPathForPostScript;
        }

        @Override
        public int getUnitsPerEm() {
            return mockUnitsPerEm;
        }
    }

    // Helper method to create a 100x100 square GeneralPath for common use in tests.
    private GeneralPath createSquarePath() {
        GeneralPath square = new GeneralPath();
        square.moveTo(0, 0);
        square.lineTo(100, 0);
        square.lineTo(100, 100);
        square.lineTo(0, 100);
        square.closePath();
        return square;
    }

    @Test
    public void getNormalizedPath_otfIsPostScript_noScaling() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be non-null and its isPostScript() method returns true.
        instance.mockIsPostScript = true;
        // instance.getPathFromOutlines(code) is configured to return a GeneralPath representing a 100x100 square.
        instance.mockPathForPostScript = createSquarePath();
        // instance.ttf is configured to be non-null and its getUnitsPerEm() method returns 1000.
        instance.mockUnitsPerEm = 1000;
        GeneralPath expectedPath = createSquarePath(); // No scaling, so initial path is expected
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.isEmpty());
        Assertions.assertEquals(expectedPath.getBounds2D(), resultPath.getBounds2D());
    }

    @Test
    public void getNormalizedPath_otfIsPostScript_withScaling() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be non-null and
        instance.mockIsPostScript = true;
        // instance.getPathFromOutlines(code) is configured to return a GeneralPath representing a 100x100 square.
        instance.mockPathForPostScript = createSquarePath();
        // instance.ttf is configured to be non-null and its getUnitsPerEm() method returns 500.
        instance.mockUnitsPerEm = 500;
        GeneralPath initialPath = createSquarePath();
        float scale = 1000f / 500f; // 2.0f
        AffineTransform transform = AffineTransform.getScaleInstance(scale, scale);
        initialPath.transform(transform);
        Rectangle2D expectedBounds = initialPath.getBounds2D();
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.isEmpty());
        Assertions.assertEquals(expectedBounds, resultPath.getBounds2D());
    }

    @Test
    public void getNormalizedPath_otfNotPostScript_gid0NotEmbeddedNotStandard14_returnsEmptyPath() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be null OR its isPostScript() method returns false.
        instance.mockIsPostScript = false; // Simulates otf not PostScript
        // instance.codeToGID(code) is configured to return 0.
        instance.mockGID = 0;
        // instance.isEmbedded() is configured to return false.
        instance.mockIsEmbedded = false;
        // instance.isStandard14() is configured to return false.
        instance.mockIsStandard14 = false;
        // instance.getPath(code) is configured to return a non-null GeneralPath (e.g., a 100x100 square).
        instance.mockPathForNonPostScript = createSquarePath(); // This path should be ignored due to gid=0 and not embedded/standard14
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertTrue(resultPath.isEmpty());
    }

    @Test
    public void getNormalizedPath_otfNotPostScript_gid0Embedded_noScaling() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be null OR its isPostScript() method returns false.
        instance.mockIsPostScript = false;
        // instance.codeToGID(code) is configured to return 0.
        instance.mockGID = 0;
        // instance.isEmbedded() is configured to return true.
        instance.mockIsEmbedded = true;
        // instance.isStandard14() is configured to return false.
        instance.mockIsStandard14 = false;
        // instance.getPath(code) is configured to return a GeneralPath representing a 100x100 square.
        instance.mockPathForNonPostScript = createSquarePath();
        // instance.ttf is configured to be non-null and its getUnitsPerEm() method returns 1000.
        instance.mockUnitsPerEm = 1000;
        GeneralPath expectedPath = createSquarePath();
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.isEmpty());
        Assertions.assertEquals(expectedPath.getBounds2D(), resultPath.getBounds2D());
    }

    @Test
    public void getNormalizedPath_otfNotPostScript_gid0Standard14_withScaling() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be null OR its isPostScript() method returns false.
        instance.mockIsPostScript = false;
        // instance.codeToGID(code) is configured to return 0.
        instance.mockGID = 0;
        // instance.isEmbedded() is configured to return false.
        instance.mockIsEmbedded = false;
        // instance.isStandard14() is configured to return true.
        instance.mockIsStandard14 = true;
        // instance.getPath(code) is configured to return a GeneralPath representing a 100x100 square.
        instance.mockPathForNonPostScript = createSquarePath();
        // instance.ttf is configured to be non-null and its getUnitsPerEm() method returns 500.
        instance.mockUnitsPerEm = 500;
        GeneralPath initialPath = createSquarePath();
        float scale = 1000f / 500f; // 2.0f
        AffineTransform transform = AffineTransform.getScaleInstance(scale, scale);
        initialPath.transform(transform);
        Rectangle2D expectedBounds = initialPath.getBounds2D();
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.isEmpty());
        Assertions.assertEquals(expectedBounds, resultPath.getBounds2D());
    }

    @Test
    public void getNormalizedPath_otfNotPostScript_gidNonZero_noScaling() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be null OR its isPostScript() method returns false.
        instance.mockIsPostScript = false;
        // instance.codeToGID(code) is configured to return 1 (non-zero).
        instance.mockGID = 1;
        // instance.isEmbedded() is configured to return false.
        instance.mockIsEmbedded = false;
        // instance.isStandard14() is configured to return false.
        instance.mockIsStandard14 = false;
        // instance.getPath(code) is configured to return a GeneralPath representing a 100x100 square.
        instance.mockPathForNonPostScript = createSquarePath();
        // instance.ttf is configured to be non-null and its getUnitsPerEm() method returns 1000.
        instance.mockUnitsPerEm = 1000;
        GeneralPath expectedPath = createSquarePath();
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertFalse(resultPath.isEmpty());
        Assertions.assertEquals(expectedPath.getBounds2D(), resultPath.getBounds2D());
    }

    @Test
    public void getNormalizedPath_otfIsPostScript_getPathFromOutlinesReturnsNull_returnsEmptyPath() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be non-null and its isPostScript() method returns true.
        instance.mockIsPostScript = true;
        // instance.getPathFromOutlines(code) is configured to return null.
        instance.mockPathForPostScript = null;
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertTrue(resultPath.isEmpty());
    }

    @Test
    public void getNormalizedPath_otfNotPostScript_getPathReturnsNull_returnsEmptyPath() throws IOException {
        // Setup:
        TestPDTrueTypeFont instance = new TestPDTrueTypeFont();
        int code = 0;
        // Conceptual setup:
        // instance.otf is configured to be null OR its isPostScript() method returns false.
        instance.mockIsPostScript = false;
        // instance.codeToGID(code) is configured to return 1 (non-zero).
        instance.mockGID = 1;
        // instance.isEmbedded() is configured to return false.
        instance.mockIsEmbedded = false;
        // instance.isStandard14() is configured to return false.
        instance.mockIsStandard14 = false;
        // instance.getPath(code) is configured to return null.
        instance.mockPathForNonPostScript = null;
        // Method calls:
        GeneralPath resultPath = instance.getNormalizedPath(code);
        // Assertions:
        Assertions.assertNotNull(resultPath);
        Assertions.assertTrue(resultPath.isEmpty());
    }
}