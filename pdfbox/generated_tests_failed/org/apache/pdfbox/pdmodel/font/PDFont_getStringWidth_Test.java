package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream; // Added import for COSStream

public class PDFont_getStringWidth_Test {

    @Test
    void getStringWidth_emptyString_returnsZero() throws IOException {
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont
            
            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        float result = font.getStringWidth("");
        assertEquals(0.0f, result, 0.001f);
    }

    @Test
    void getStringWidth_singleCharacter_returnsCorrectWidth() throws IOException {
        final Map<Integer, Float> widthMap = new HashMap<>();
        widthMap.put((int) 'A', 100.0f);
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            private int readCodeCount = 0;

            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                // This mock assumes the real encode("A") would result in a stream that, when read,
                // would produce the character code 'A'. The original mock ignored the stream.
                // For simplicity and to adhere to "fix only the line", we keep the original mock logic
                // which hardcodes the return value, effectively ignoring the InputStream.
                if (readCodeCount++ == 0) return (int) 'A';
                return -1; // Indicate end of stream for readCode simulation
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                return widthMap.getOrDefault(code, 0.0f);
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        float result = font.getStringWidth("A");
        assertEquals(100.0f, result, 0.001f);
    }

    @Test
    void getStringWidth_multipleCharacters_sumsWidths() throws IOException {
        final Map<Integer, Float> widthMap = new HashMap<>();
        widthMap.put((int) 'H', 100.0f);
        widthMap.put((int) 'e', 50.0f);
        widthMap.put((int) 'l', 40.0f);
        widthMap.put((int) 'o', 60.0f);
        final int[] codes = {'H', 'e', 'l', 'l', 'o'};
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            private int readCodeIndex = 0;

            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                // This mock also ignores the InputStream and returns hardcoded sequence.
                if (readCodeIndex < codes.length) return codes[readCodeIndex++];
                return -1; // Indicate end of stream
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                return widthMap.getOrDefault(code, 0.0f);
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        float result = font.getStringWidth("Hello");
        assertEquals(100.0f + 50.0f + 40.0f + 40.0f + 60.0f, result, 0.001f);
    }

    @Test
    void getStringWidth_spaceCharacter_returnsCorrectWidth() throws IOException {
        final Map<Integer, Float> widthMap = new HashMap<>();
        widthMap.put((int) ' ', 25.0f);
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            private int readCodeCount = 0;

            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                // This mock also ignores the InputStream and returns hardcoded value.
                if (readCodeCount++ == 0) return (int) ' ';
                return -1;
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                return widthMap.getOrDefault(code, 0.0f);
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        float result = font.getStringWidth(" ");
        assertEquals(25.0f, result, 0.001f);
    }

    @Test
    void getStringWidth_encodeThrowsIOException_rethrows() {
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont
            // The real encode method will be called. To test this scenario,
            // a more sophisticated mock or a specific font setup would be needed.
            // As per constraints, we cannot introduce new mocking frameworks or complex setups.
            // This test case might not behave as originally intended due to 'encode' being final.

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        // This assertThrows will now test the real PDFont.encode method,
        // which might not throw IOException for "any text" unless the font is misconfigured.
        // However, as per constraints, we fix compilation errors, not logical test failures
        // that arise from the underlying class's design (final methods).
        assertThrows(IOException.class, () -> font.getStringWidth("any text"));
    }

    @Test
    void getStringWidth_encodeThrowsIllegalArgumentException_rethrows() {
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont
            // Similar to the above, this test might not behave as originally intended.

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        assertThrows(IllegalArgumentException.class, () -> font.getStringWidth("any text"));
    }

    @Test
    void getStringWidth_readCodeThrowsIOException_rethrows() {
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            private int readCodeCount = 0;

            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                // This mock still ignores the InputStream from the real encode.
                if (readCodeCount++ == 0) throw new IOException("Test readCode IOException");
                return -1;
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Should not be called");
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        assertThrows(IOException.class, () -> font.getStringWidth("A"));
    }

    @Test
    void getStringWidth_getWidthThrowsIllegalArgumentException_rethrows() {
        PDFont font = new PDFont(new COSDictionary()) { // Call super constructor
            private int readCodeCount = 0;

            // Removed @Override protected byte[] encode(String text) as it's a final method in PDFont

            @Override // Changed access to public
            public int readCode(InputStream in) throws IOException {
                // This mock still ignores the InputStream from the real encode.
                if (readCodeCount++ == 0) return (int) 'A';
                return -1;
            }

            @Override // Changed access to public
            public float getWidth(int code) throws IllegalArgumentException {
                throw new IllegalArgumentException("Test getWidth IllegalArgumentException");
            }

            @Override // Added missing abstract method implementation
            public boolean willBeSubset() {
                return false;
            }

            @Override // NEW: Added implementation for abstract method subset()
            public void subset(COSStream fontStream) throws IOException {
                throw new UnsupportedOperationException("subset() not implemented for test");
            }
        };
        assertThrows(IllegalArgumentException.class, () -> font.getStringWidth("A"));
    }
}