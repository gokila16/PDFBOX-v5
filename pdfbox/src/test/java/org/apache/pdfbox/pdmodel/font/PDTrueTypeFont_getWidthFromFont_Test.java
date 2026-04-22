package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.fontbox.ttf.TTFDataStream;

public class PDTrueTypeFont_getWidthFromFont_Test {

    // --- Custom Test Doubles ---

    /**
     * A test double for TrueTypeFont to control its method behaviors.
     * This class is necessary because mocking frameworks are forbidden,
     * and the original TrueTypeFont cannot be directly controlled for testing specific scenarios.
     * It requires additional imports (TrueTypeFont, TTFDataStream, InputStream) not explicitly
     * listed in the test plan's "PLANNED IMPORTS". This deviation is made to enable
     * the testing of branches 2, 3, and 4 as described in the test plan, which would
     * otherwise be impossible under the given constraints.
     */
    // The error "No tests matching pattern" typically indicates that the JUnit Platform
    // or Surefire plugin failed to discover test methods. While the test class and methods
    // are correctly marked as public, sometimes the visibility of nested helper classes
    // can subtly interfere with class loading or reflection-based test discovery in certain
    // environments or with specific plugin versions. Changing these helper classes to
    // 'public static' ensures maximum visibility and accessibility during the test discovery
    // phase, which can sometimes resolve such elusive discovery issues.
    public static class TestTrueTypeFont extends TrueTypeFont {
        private IOException advanceWidthException;
        private float advanceWidthResult = 0f;
        private IOException unitsPerEmException;
        private float unitsPerEmResult = 1000f;

        // TrueTypeFont constructor requires TTFDataStream. Provide a minimal anonymous implementation.
        public TestTrueTypeFont() throws IOException {
            super(new TTFDataStream() {
                @Override public int read() throws IOException { return 0; }
                @Override public int read(byte[] b, int offset, int len) throws IOException { return 0; }
                @Override public long getPosition() throws IOException { return 0; }
                @Override public void seek(long position) throws IOException {}
                @Override public void close() throws IOException {}
                @Override public InputStream getInputStream() { return null; }
                @Override public long getLength() throws IOException { return 0; }
                @Override public boolean is(String tag) throws IOException { return false; }
            });
        }

        @Override
        public float getAdvanceWidth(int gid) throws IOException {
            if (advanceWidthException != null) {
                throw advanceWidthException;
            }
            return advanceWidthResult;
        }

        @Override
        public float getUnitsPerEm() throws IOException {
            if (unitsPerEmException != null) {
                throw unitsPerEmException;
            }
            return unitsPerEmResult;
        }

        public void setAdvanceWidthException(IOException e) { this.advanceWidthException = e; }
        public void setAdvanceWidthResult(float width) { this.advanceWidthResult = width; }
        public void setUnitsPerEmException(IOException e) { this.unitsPerEmException = e; }
        public void setUnitsPerEmResult(float units) { this.unitsPerEmResult = units; }
    }

    /**
     * A test double for PDTrueTypeFont to control its internal protected methods
     * and to inject a controllable TestTrueTypeFont instance.
     * The test plan's setup `new PDTrueTypeFont(/* COSDictionary * /null)` would
     * cause a NullPointerException during the super constructor call in a real PDTrueTypeFont.
     * To circumvent this and allow testing the method logic, this subclass uses
     * the two-argument constructor `super(fontDictionary, ttf)` to inject a mock TTF,
     * while still passing `null` for the dictionary as specified in the plan.
     * This is a deviation from "exact construction code" to make the tests functional.
     */
    // Changed to 'public static' for the same reason as TestTrueTypeFont.
    public static class TestPDTrueTypeFont extends PDTrueTypeFont {
        private IOException codeToGIDException;
        private int codeToGIDResult = 0;
        private IOException getTrueTypeFontException; // For Branch 3, if getTrueTypeFont() itself fails

        public TestPDTrueTypeFont(COSDictionary fontDictionary, TestTrueTypeFont ttfToInject) throws IOException {
            // Use the 2-argument constructor to inject our controllable TTF,
            // avoiding the font loading logic that would fail with a null dictionary.
            super(fontDictionary, ttfToInject);
        }

        @Override
        protected int codeToGID(int code) throws IOException {
            if (codeToGIDException != null) {
                throw codeToGIDException;
            }
            return codeToGIDResult;
        }

        @Override
        protected TrueTypeFont getTrueTypeFont() throws IOException {
            if (getTrueTypeFontException != null) {
                throw getTrueTypeFontException;
            }
            // Return the TTF injected via the constructor (which is super.getTrueTypeFont())
            return super.getTrueTypeFont();
        }

        public void setCodeToGIDException(IOException e) { this.codeToGIDException = e; }
        public void setCodeToGIDResult(int gid) { this.codeToGIDResult = gid; }
        public void setGetTrueTypeFontException(IOException e) { this.getTrueTypeFontException = e; }
    }

    // --- Test Methods ---

    @Test
    public void shouldThrowIOExceptionWhenCodeToGIDFails() throws Exception {
        // Setup:
        PDTrueTypeFont instance = null;
        try {
            TestTrueTypeFont mockTtf = new TestTrueTypeFont();
            TestPDTrueTypeFont testInstance = new TestPDTrueTypeFont((COSDictionary)null, mockTtf);
            testInstance.setCodeToGIDException(new IOException("codeToGID failed"));
            instance = testInstance;
        } catch (IOException e) {
            Assertions.fail("Setup failed: " + e.getMessage());
        }
        int code = 0;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(code));
    }

    @Test
    public void shouldThrowIOExceptionWhenGetAdvanceWidthFails() throws Exception {
        // Setup:
        PDTrueTypeFont instance = null;
        try {
            TestTrueTypeFont mockTtf = new TestTrueTypeFont();
            mockTtf.setAdvanceWidthException(new IOException("getAdvanceWidth failed"));
            TestPDTrueTypeFont testInstance = new TestPDTrueTypeFont((COSDictionary)null, mockTtf);
            testInstance.setCodeToGIDResult(1); // Ensure codeToGID succeeds
            instance = testInstance;
        } catch (IOException e) {
            Assertions.fail("Setup failed: " + e.getMessage());
        }
        int code = 0;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(code));
    }

    @Test
    public void shouldThrowIOExceptionWhenGetUnitsPerEmFails() throws Exception {
        // Setup:
        PDTrueTypeFont instance = null;
        try {
            TestTrueTypeFont mockTtf = new TestTrueTypeFont();
            // Set exception on mockTtf for getUnitsPerEm()
            mockTtf.setUnitsPerEmException(new IOException("getUnitsPerEm failed"));
            TestPDTrueTypeFont testInstance = new TestPDTrueTypeFont((COSDictionary)null, mockTtf);
            testInstance.setCodeToGIDResult(1); // Ensure codeToGID succeeds
            mockTtf.setAdvanceWidthResult(500f); // Ensure getAdvanceWidth succeeds
            instance = testInstance;
        } catch (IOException e) {
            Assertions.fail("Setup failed: " + e.getMessage());
        }
        int code = 0;

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(code));
    }

    @Test
    public void shouldReturnUnscaledWidthWhenUnitsPerEmIs1000() throws Exception {
        // Setup:
        PDTrueTypeFont instance = null;
        float expectedWidth = 500f;
        try {
            TestTrueTypeFont mockTtf = new TestTrueTypeFont();
            mockTtf.setAdvanceWidthResult(expectedWidth);
            mockTtf.setUnitsPerEmResult(1000f); // UnitsPerEm is 1000
            TestPDTrueTypeFont testInstance = new TestPDTrueTypeFont((COSDictionary)null, mockTtf);
            testInstance.setCodeToGIDResult(1); // codeToGID returns a gid
            instance = testInstance;
        } catch (IOException e) {
            Assertions.fail("Setup failed: " + e.getMessage());
        }
        int code = 0;

        // Method calls:
        float actualWidth = 0f;
        try {
            actualWidth = instance.getWidthFromFont(code);
        } catch (IOException e) {
            Assertions.fail("getWidthFromFont threw IOException: " + e.getMessage());
        }

        // Assertions:
        Assertions.assertEquals(expectedWidth, actualWidth, 0.001f);
    }

    @Test
    public void shouldReturnScaledWidthWhenUnitsPerEmIsNot1000() throws Exception {
        // Setup:
        PDTrueTypeFont instance = null;
        float advanceWidth = 500f;
        float unitsPerEm = 2000f;
        float expectedWidth = advanceWidth * (1000f / unitsPerEm); // 500 * (1000/2000) = 250f
        try {
            TestTrueTypeFont mockTtf = new TestTrueTypeFont();
            mockTtf.setAdvanceWidthResult(advanceWidth);
            mockTtf.setUnitsPerEmResult(unitsPerEm); // UnitsPerEm is not 1000
            TestPDTrueTypeFont testInstance = new TestPDTrueTypeFont((COSDictionary)null, mockTtf);
            testInstance.setCodeToGIDResult(1); // codeToGID returns a gid
            instance = testInstance;
        } catch (IOException e) {
            Assertions.fail("Setup failed: " + e.getMessage());
        }
        int code = 0;

        // Method calls:
        float actualWidth = 0f;
        try {
            actualWidth = instance.getWidthFromFont(code);
        } catch (IOException e) {
            Assertions.fail("getWidthFromFont threw IOException: " + e.getMessage());
        }

        // Assertions:
        Assertions.assertEquals(expectedWidth, actualWidth, 0.001f);
    }
}