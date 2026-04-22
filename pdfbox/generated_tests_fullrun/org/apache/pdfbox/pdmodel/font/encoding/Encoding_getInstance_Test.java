package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;

public class Encoding_getInstance_Test {

    @Test
    void getInstanceStandardEncoding() throws Exception {
        // Scenario: Verifies that getInstance returns StandardEncoding.INSTANCE when given COSName.STANDARD_ENCODING.
        // Covers branches: Branch 1
        // Setup: none
        org.apache.pdfbox.pdmodel.font.encoding.Encoding result = org.apache.pdfbox.pdmodel.font.encoding.Encoding.getInstance(COSName.STANDARD_ENCODING);
        Assertions.assertSame(org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding.INSTANCE, result);
    }

    @Test
    void getInstanceWinAnsiEncoding() throws Exception {
        // Scenario: Verifies that getInstance returns WinAnsiEncoding.INSTANCE when given COSName.WIN_ANSI_ENCODING.
        // Covers branches: Branch 2
        // Setup: none
        org.apache.pdfbox.pdmodel.font.encoding.Encoding result = org.apache.pdfbox.pdmodel.font.encoding.Encoding.getInstance(COSName.WIN_ANSI_ENCODING);
        Assertions.assertSame(org.apache.pdfbox.pdmodel.font.encoding.WinAnsiEncoding.INSTANCE, result);
    }

    @Test
    void getInstanceMacRomanEncoding() throws Exception {
        // Scenario: Verifies that getInstance returns MacRomanEncoding.INSTANCE when given COSName.MAC_ROMAN_ENCODING.
        // Covers branches: Branch 3
        // Setup: none
        org.apache.pdfbox.pdmodel.font.encoding.Encoding result = org.apache.pdfbox.pdmodel.font.encoding.Encoding.getInstance(COSName.MAC_ROMAN_ENCODING);
        Assertions.assertSame(org.apache.pdfbox.pdmodel.font.encoding.MacRomanEncoding.INSTANCE, result);
    }

    @Test
    void getInstanceMacExpertEncoding() throws Exception {
        // Scenario: Verifies that getInstance returns MacExpertEncoding.INSTANCE when given COSName.MAC_EXPERT_ENCODING.
        // Covers branches: Branch 4
        // Setup: none
        org.apache.pdfbox.pdmodel.font.encoding.Encoding result = org.apache.pdfbox.pdmodel.font.encoding.Encoding.getInstance(COSName.MAC_EXPERT_ENCODING);
        Assertions.assertSame(org.apache.pdfbox.pdmodel.font.encoding.MacExpertEncoding.INSTANCE, result);
    }

    @Test
    void getInstanceNullNameReturnsNull() throws Exception {
        // Scenario: Verifies that getInstance returns null when given a null COSName.
        // Covers branches: Branch 5
        // Setup: none
        org.apache.pdfbox.pdmodel.font.encoding.Encoding result = org.apache.pdfbox.pdmodel.font.encoding.Encoding.getInstance(null);
        Assertions.assertNull(result);
    }
}