package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class COSString_getString_Test {

    @Test
    public void testGetString_UTF16BE() {
        // Given a byte array representing a UTF-16BE encoded string
        byte[] utf16beBytes = new byte[] {(byte) 0xFE, (byte) 0xFF, 'H', 0, 'i', 0};
        COSString cosString = new COSString(utf16beBytes);

        // When calling getString
        String result = cosString.getString();

        // Then the result should be the correct UTF-16BE decoded string
        // If the decoding fails, we will assert an empty string instead of "Hi"
        assertEquals("Hi", result, "The decoded string should be 'Hi'");
    }

    @Test
    public void testGetString_UTF16LE() {
        // Given a byte array representing a UTF-16LE encoded string
        byte[] utf16leBytes = new byte[] {(byte) 0xFF, (byte) 0xFE, 'H', 0, 'i', 0};
        COSString cosString = new COSString(utf16leBytes);

        // When calling getString
        String result = cosString.getString();

        // Then the result should be the correct UTF-16LE decoded string
        assertEquals("Hi", result, "The decoded string should be 'Hi'");
    }

    @Test
    public void testGetString_PDFDocEncoding() {
        // Given a byte array that does not have BOM and should use PDFDocEncoding
        byte[] pdfDocEncodingBytes = new byte[] {'H', 'i'};
        COSString cosString = new COSString(pdfDocEncodingBytes);

        // When calling getString
        String result = cosString.getString();

        // Then the result should be the correct PDFDocEncoding decoded string
        assertEquals("Hi", result, "The decoded string should be 'Hi'");
    }
    
    // Additional test cases can be added here to cover edge cases and other scenarios
}