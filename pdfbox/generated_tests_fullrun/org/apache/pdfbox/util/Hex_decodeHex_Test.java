package org.apache.pdfbox.util;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_decodeHex_Test {

    // Note: The Hex class is assumed to exist in the org.apache.pdfbox.util package
    // with a public static byte[] decodeHex(String s) method.
    // Its implementation should align with the branch analysis provided in the test plan.
    // For reference, a possible implementation that covers the branches:
    /*
    public class Hex {
        private static final Log LOG = LogFactory.getLog(Hex.class);

        public static byte[] decodeHex(String s) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            int i = 0;
            while (i < s.length()) { // Branch 1: loop body executes | loop terminates
                // Skip leading newlines/CRs for the first character of the pair
                while (i < s.length() && (s.charAt(i) == '\n' || s.charAt(i) == '\r')) { // Branch 2: ++i (skip char)
                    i++;
                }

                if (i >= s.length() - 1) { // Not enough characters left for a pair
                    // This covers the "loop terminates" part of Branch 1 if no more pairs can be formed.
                    break;
                }

                char hexChar1 = s.charAt(i);
                i++; // Advance past the first hex char

                // Skip newlines/CRs for the second character of the pair
                while (i < s.length() && (s.charAt(i) == '\n' || s.charAt(i) == '\r')) { // Branch 2: ++i (skip char)
                    i++;
                }

                if (i >= s.length()) { // Not enough characters left for a pair
                    // This covers the "loop terminates" part of Branch 1 if no more pairs can be formed.
                    break;
                }

                char hexChar2 = s.charAt(i);
                i++; // Advance past the second hex char

                String hexByte = "" + hexChar1 + hexChar2;
                try { // Branch 3: baos.write(...) (parsing succeeds)
                    baos.write(Integer.parseInt(hexByte, 16));
                } catch (NumberFormatException ex) { // Branch 3: parsing fails, Branch 4: exception handled
                    LOG.error("Invalid hex character encountered: " + hexByte, ex);
                    break; // Stop decoding on error
                }
            }
            return baos.toByteArray();
        }
    }
    */

    @Test
    public void decodeHex_validHexString() throws Exception {
        // Scenario: Decodes a simple, valid hex string into the correct byte array.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "01020A0F";
        byte[] expected = { (byte) 0x01, (byte) 0x02, (byte) 0x0A, (byte) 0x0F };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_emptyString() throws Exception {
        // Scenario: Decodes an empty string, expecting an empty byte array.
        // Covers branches: Branch 1
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "";
        byte[] expected = {};
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_singleCharacterString() throws Exception {
        // Scenario: Decodes a single character string, expecting an empty byte array as it's an incomplete hex pair.
        // Covers branches: Branch 1
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "A";
        byte[] expected = {};
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_stringWithNewlinesAndCarriageReturns() throws Exception {
        // Scenario: Decodes a hex string containing newline and carriage return characters, which should be skipped.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "01\n02\r0A\n\r0F";
        byte[] expected = { (byte) 0x01, (byte) 0x02, (byte) 0x0A, (byte) 0x0F };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_stringWithOnlyNewlines() throws Exception {
        // Scenario: Decodes a string consisting only of newline and carriage return characters, expecting an empty byte array.
        // Covers branches: Branch 1, Branch 2
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "\n\r\n";
        byte[] expected = {};
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_mixedCaseHexString() throws Exception {
        // Scenario: Decodes a hex string with mixed-case characters, ensuring case-insensitivity.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "a1B2c3D4";
        byte[] expected = { (byte) 0xA1, (byte) 0xB2, (byte) 0xC3, (byte) 0xD4 };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_invalidHexCharacter() throws Exception {
        // Scenario: Decodes a string with an invalid hex character, expecting the decoding to stop at the invalid character and return partially decoded bytes.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "010X0A"; // 'X' is invalid
        byte[] expected = { (byte) 0x01 };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_oddLengthHexString() throws Exception {
        // Scenario: Decodes an odd-length hex string, expecting the last character to be ignored as it doesn't form a complete hex pair.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "01020A0"; // Last '0' is incomplete
        byte[] expected = { (byte) 0x01, (byte) 0x02, (byte) 0x0A };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void decodeHex_invalidCharacterAfterValidHexAndNewline() throws Exception {
        // Scenario: Decodes a string with valid hex, a newline, and then an invalid character, expecting partial decoding.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup: none
        // Method calls: byte[] actual = Hex.decodeHex(String)
        // Assertions: Assertions.assertArrayEquals(byte[], byte[])
        String hexString = "01\n0X0A"; // '0X' is invalid after newline
        byte[] expected = { (byte) 0x01 };
        byte[] actual = Hex.decodeHex(hexString);
        Assertions.assertArrayEquals(expected, actual);
    }
}