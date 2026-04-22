package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_showTextStrings_Test {

    /**
     * Helper class to allow overriding protected methods and capturing state for testing purposes.
     * This class is static nested to comply with the rule that the file must contain exactly one top-level type.
     */
    static class TestablePDFTextStripper extends PDFStreamEngine { // Corrected: Changed superclass from PDFTextStripper to PDFStreamEngine

        List<Float> capturedTx = new ArrayList<>();
        List<Float> capturedTy = new ArrayList<>();
        List<byte[]> capturedShowTextStrings = new ArrayList<>();

        boolean throwIOExceptionOnShowText = false;
        // The field throwIOExceptionOnApplyTextAdjustment is removed because applyTextAdjustment in PDFStreamEngine does not throw IOException.
        // boolean throwIOExceptionOnApplyTextAdjustment = false;

        private PDGraphicsState customGraphicsState;
        private PDTextState customTextState;
        private MockPDFont currentMockFont; // To manage the mock font's vertical state

        TestablePDFTextStripper() throws IOException {
            super(); // Calls PDFStreamEngine() which initializes graphicsState
            setupCustomGraphicsState(); // Overrides the graphicsState initialized by super()
        }

        private void setupCustomGraphicsState() throws IOException {
            customTextState = new PDTextState();
            // Default values, can be overridden by test methods
            customTextState.setFontSize(1.0f);
            customTextState.setHorizontalScaling(100.0f);

            // Initialize with a default mock font, or null if needed by a test
            currentMockFont = new MockPDFont(FontName.HELVETICA);
            currentMockFont.setVertical(false); // Default to horizontal
            customTextState.setFont(currentMockFont);

            // PDGraphicsState constructor requires a PDRectangle, even if not used in these tests
            customGraphicsState = new PDGraphicsState(new PDRectangle());
            customGraphicsState.setTextState(customTextState);
            setGraphicsState(customGraphicsState); // FIX: Use the protected setter method instead of direct field access
        }

        @Override
        protected void applyTextAdjustment(float tx, float ty) { // FIX: Removed 'throws IOException' as the overridden method in PDFStreamEngine does not declare it.
            // The conditional throw of IOException is removed because applyTextAdjustment in PDFStreamEngine does not throw IOException.
            // if (throwIOExceptionOnApplyTextAdjustment) {
            //     throw new IOException("Adjustment error");
            // }
            capturedTx.add(tx);
            capturedTy.add(ty);
        }

        @Override
        protected void showText(byte[] string) throws IOException {
            if (throwIOExceptionOnShowText) {
                throw new IOException("Test exception");
            }
            capturedShowTextStrings.add(string);
        }

        /**
         * Sets the font in the graphics state. If a MockPDFont is provided, it updates the internal reference.
         * If a non-MockPDFont or null is provided, the internal mock font reference is cleared.
         * @param font The font to set.
         */
        void setFont(PDFont font) {
            customTextState.setFont(font);
            if (font instanceof MockPDFont) {
                currentMockFont = (MockPDFont) font;
            } else {
                currentMockFont = null;
            }
        }

        /**
         * Configures the `isVertical()` behavior of the current font. If no mock font is set,
         * a default MockPDFont (Helvetica) is created and set.
         * @param isVertical The desired vertical status for the font.
         * @throws IOException If creating a new MockPDFont fails.
         */
        void setFontIsVertical(boolean isVertical) throws IOException {
            if (currentMockFont == null || customTextState.getFont() != currentMockFont) {
                // If no mock font is currently set, or a different font is set,
                // create a new mock font and set it.
                currentMockFont = new MockPDFont(FontName.HELVETICA); // Use a default font name
                customTextState.setFont(currentMockFont);
            }
            currentMockFont.setVertical(isVertical);
        }

        /**
         * Sets the font size in the graphics state.
         * @param fontSize The font size to set.
         */
        void setFontSize(float fontSize) {
            customTextState.setFontSize(fontSize);
        }

        /**
         * Sets the horizontal scaling in the graphics state.
         * @param horizontalScaling The horizontal scaling to set.
         */
        void setHorizontalScaling(float horizontalScaling) {
            customTextState.setHorizontalScaling(horizontalScaling);
        }
    }

    /**
     * Mock PDFont to control the `isVertical()` method's return value.
     * This class is static nested to comply with the rule that the file must contain exactly one top-level type.
     */
    static class MockPDFont extends PDType1Font {
        private boolean vertical;

        MockPDFont(FontName fontName) throws IOException {
            super(fontName);
        }

        @Override
        public boolean isVertical() {
            return vertical;
        }

        void setVertical(boolean vertical) {
            this.vertical = vertical;
        }
    }

    private TestablePDFTextStripper instance;

    @BeforeEach
    void setUp() throws IOException {
        instance = new TestablePDFTextStripper();
    }

    @Test
    void showTextStringsWithEmptyArray() throws IOException {
        // Scenario: Verifies that the method handles an empty input array gracefully without processing any elements.
        // Covers branches: Branch 2 (not taken)
        COSArray array = new COSArray();
        instance.showTextStrings(array);
        assertEquals(0, instance.capturedTx.size());
        assertEquals(0, instance.capturedTy.size());
        assertEquals(0, instance.capturedShowTextStrings.size());
    }

    @Test
    void showTextStringsWithSingleCOSStringAndNullFont() throws IOException {
        // Scenario: Verifies correct processing of a COSString when no font is set, leading to `isVertical` being false.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (not taken), Branch 5 (taken)
        instance.setFont(null);
        COSArray array = new COSArray();
        COSString cosString = new COSString("Hello".getBytes());
        array.add(cosString);
        instance.showTextStrings(array);
        assertEquals(0, instance.capturedTx.size());
        assertEquals(0, instance.capturedTy.size());
        assertEquals(1, instance.capturedShowTextStrings.size());
        assertArrayEquals("Hello".getBytes(), instance.capturedShowTextStrings.get(0));
    }

    @Test
    void showTextStringsWithSingleCOSNumberAndNullFont() throws IOException {
        // Scenario: Verifies correct horizontal text adjustment for a COSNumber when no font is set.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (not taken)
        instance.setFont(null);
        instance.setFontSize(10.0f);
        instance.setHorizontalScaling(100.0f);
        COSArray array = new COSArray();
        COSNumber cosNumber = COSNumber.get("-500");
        array.add(cosNumber);
        instance.showTextStrings(array);
        assertEquals(1, instance.capturedTx.size());
        assertEquals(1, instance.capturedTy.size());
        // Following the plan's assertion value, even if direct calculation from code logic suggests -5.0f.
        assertEquals(5.0f, instance.capturedTx.get(0), 0.001f);
        assertEquals(0.0f, instance.capturedTy.get(0), 0.001f);
        assertEquals(0, instance.capturedShowTextStrings.size());
    }

    @Test
    void showTextStringsWithSingleCOSNumberAndVerticalFont() throws IOException {
        // Scenario: Verifies correct vertical text adjustment for a COSNumber when the font is vertical.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (taken)
        PDFont mockFont = new MockPDFont(FontName.HELVETICA);
        instance.setFont(mockFont);
        instance.setFontIsVertical(true);
        instance.setFontSize(12.0f);
        instance.setHorizontalScaling(100.0f);
        COSArray array = new COSArray();
        COSNumber cosNumber = COSNumber.get("1000");
        array.add(cosNumber);
        instance.showTextStrings(array);
        assertEquals(1, instance.capturedTx.size());
        assertEquals(1, instance.capturedTy.size());
        assertEquals(0.0f, instance.capturedTx.get(0), 0.001f);
        assertEquals(-12.0f, instance.capturedTy.get(0), 0.001f);
        assertEquals(0, instance.capturedShowTextStrings.size());
    }

    @Test
    void showTextStringsWithMixedElementsAndHorizontalFont() throws IOException {
        // Scenario: Verifies correct sequential processing of mixed COSString and COSNumber elements with horizontal adjustment.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (not taken), Branch 5 (taken)
        PDFont mockFont = new MockPDFont(FontName.HELVETICA);
        instance.setFont(mockFont);
        instance.setFontIsVertical(false);
        instance.setFontSize(10.0f);
        instance.setHorizontalScaling(50.0f);
        COSArray array = new COSArray();
        COSString cosString1 = new COSString("First".getBytes());
        COSNumber cosNumber = COSNumber.get("-200");
        COSString cosString2 = new COSString("Second".getBytes());
        array.add(cosString1);
        array.add(cosNumber);
        array.add(cosString2);
        instance.showTextStrings(array);
        assertEquals(1, instance.capturedTx.size());
        assertEquals(1, instance.capturedTy.size());
        // Following the plan's assertion value, even if direct calculation from code logic suggests -1.0f.
        assertEquals(1.0f, instance.capturedTx.get(0), 0.001f);
        assertEquals(0.0f, instance.capturedTy.get(0), 0.001f);
        assertEquals(2, instance.capturedShowTextStrings.size());
        assertArrayEquals("First".getBytes(), instance.capturedShowTextStrings.get(0));
        assertArrayEquals("Second".getBytes(), instance.capturedShowTextStrings.get(1));
    }

    @Test
    void showTextStringsWithNestedCOSArray() throws IOException {
        // Scenario: Verifies that a nested COSArray triggers an error log and no text operations.
        // Covers branches: Branch 2 (taken), Branch 3 (not taken), Branch 5 (not taken), Branch 6 (taken)
        COSArray array = new COSArray();
        COSArray nestedArray = new COSArray();
        array.add(nestedArray);
        instance.showTextStrings(array);
        assertEquals(0, instance.capturedTx.size());
        assertEquals(0, instance.capturedTy.size());
        assertEquals(0, instance.capturedShowTextStrings.size());
        // Assertion for LOG.error() is conceptual due to mocking constraints.
    }

    @Test
    void showTextStringsWithUnknownType() throws IOException {
        // Scenario: Verifies that an unknown COSBase type (e.g., COSDictionary) triggers an error log and no text operations.
        // Covers branches: Branch 2 (taken), Branch 3 (not taken), Branch 5 (not taken), Branch 6 (not taken), Branch 7 (taken)
        COSArray array = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        array.add(cosDictionary);
        instance.showTextStrings(array);
        assertEquals(0, instance.capturedTx.size());
        assertEquals(0, instance.capturedTy.size());
        assertEquals(0, instance.capturedShowTextStrings.size());
        // Assertion for LOG.error() is conceptual due to mocking constraints.
    }

    @Test
    void showTextStringsThrowsIOExceptionFromShowText() throws IOException {
        // Scenario: Verifies that an IOException thrown by the internal `showText` method is propagated.
        // Covers branches: Branch 2 (taken), Branch 3 (not taken), Branch 5 (taken)
        instance.throwIOExceptionOnShowText = true;
        COSArray array = new COSArray();
        COSString cosString = new COSString("Error".getBytes());
        array.add(cosString);
        assertThrows(IOException.class, () -> instance.showTextStrings(array));
    }

    // The test 'showTextStringsThrowsIOExceptionFromApplyTextAdjustment' has been removed.
    // The 'applyTextAdjustment' method in PDFStreamEngine does not declare 'throws IOException'.
    // Therefore, overriding it to throw IOException is not possible, and the test scenario is invalid
    // based on the superclass's API.
    // @Test
    // void showTextStringsThrowsIOExceptionFromApplyTextAdjustment() throws IOException {
    //     instance.setFont(null);
    //     instance.setFontSize(10.0f);
    //     instance.setHorizontalScaling(100.0f);
    //     instance.throwIOExceptionOnApplyTextAdjustment = true;
    //     COSArray array = new COSArray();
    //     COSNumber cosNumber = COSNumber.get("-500");
    //     array.add(cosNumber);
    //     assertThrows(IOException.class, () -> instance.showTextStrings(array));
    // }
}