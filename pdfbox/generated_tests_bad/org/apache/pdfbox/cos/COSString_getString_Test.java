package org.apache.pdfbox.cos;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSString_getString_Test {

    // Assuming COSString and PDFDocEncoding classes are available in the classpath
    // with the expected constructors and static methods.

    @Test
    void testGetString_EmptyBytes() throws Exception {
        // Scenario: Verifies that an empty byte array results in an empty string when decoded via PDFDocEncoding.
        // Covers branches: Branch 1 (false), Branch 4
        // Setup:
        byte[] bytes = {};
        COSString cosString = new COSString(bytes);
        // Method calls:
        String resultString = cosString.getString();
        // Assertions:
        Assertions.assertEquals("", resultString);
    }

    @Test
    void testGetString_SingleByte() throws Exception {
        // Scenario: Verifies that a single byte array is correctly decoded via PDFDocEncoding.
        // Covers branches: Branch 1 (false), Branch 4
        // Setup:
        byte[] bytes = { (byte)0x41 };
        COSString cosString = new COSString(bytes);
        // Method calls:
        String resultString = cosString.getString();
        // Assertions:
        Assertions.assertEquals("A", resultString);
    }

    @Test
    void testGetString_UTF16BE() throws Exception {
        // Scenario: Verifies that a byte array with a UTF-16BE BOM is correctly decoded to a Java String.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        String originalString = "Hello World";
        byte[] utf16beContent = originalString.getBytes(StandardCharsets.UTF_16BE);
        byte[] bytes = new byte[utf16beContent.length + 2];
        bytes[0] = (byte)0xFE;
        bytes[1] = (byte)0xFF;
        System.arraycopy(utf16beContent, 0, bytes, 2, utf16beContent.length);
        COSString cosString = new COSString(bytes);
        // Method calls:
        String resultString = cosString.getString();
        // Assertions:
        Assertions.assertEquals(originalString, resultString);
    }

    @Test
    void testGetString_UTF16LE() throws Exception {
        // Scenario: Verifies that a byte array with a UTF-16LE BOM is correctly decoded to a Java String.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (true)
        // Setup:
        String originalString = "Test String";
        byte[] utf16leContent = originalString.getBytes(StandardCharsets.UTF_16LE);
        byte[] bytes = new byte[utf16leContent.length + 2];
        bytes[0] = (byte)0xFF;
        bytes[1] = (byte)0xFE;
        System.arraycopy(utf16leContent, 0, bytes, 2, utf16leContent.length);
        COSString cosString = new COSString(bytes);
        // Method calls:
        String resultString = cosString.getString();
        // Assertions:
        Assertions.assertEquals(originalString, resultString);
    }

    @Test
    void testGetString_PDFDocEncodingNoBOM() throws Exception {
        // Scenario: Verifies that a byte array without a BOM and length >= 2 is correctly decoded via PDFDocEncoding.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (false), Branch 4
        // Setup:
        String originalString = "PDFBox";
        // Assuming PDFDocEncoding.getBytes exists and correctly encodes the string
        byte[] bytes = PDFDocEncoding.getBytes(originalString);
        COSString cosString = new COSString(bytes);
        // Method calls:
        String resultString = cosString.getString();
        // Assertions:
        Assertions.assertEquals(originalString, resultString);
    }
}