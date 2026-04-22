package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDFTextStripper_setEndPage_Test {

    @Test
    void setEndPageWithPositiveValue() throws Exception {
        // Setup:
        PDFTextStripper stripper = new PDFTextStripper();
        // Method calls:
        stripper.setEndPage(5);
        // Assertions:
        Assertions.assertEquals(5, stripper.getEndPage());
    }

    @Test
    void setEndPageWithZeroValue() throws Exception {
        // Setup:
        PDFTextStripper stripper = new PDFTextStripper();
        // Method calls:
        stripper.setEndPage(0);
        // Assertions:
        Assertions.assertEquals(0, stripper.getEndPage());
    }

    @Test
    void setEndPageWithNegativeValue() throws Exception {
        // Setup:
        PDFTextStripper stripper = new PDFTextStripper();
        // Method calls:
        stripper.setEndPage(-1);
        // Assertions:
        Assertions.assertEquals(-1, stripper.getEndPage());
    }
}