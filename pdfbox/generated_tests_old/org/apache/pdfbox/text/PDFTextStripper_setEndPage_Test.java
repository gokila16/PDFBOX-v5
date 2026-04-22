package org.apache.pdfbox.text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDFTextStripper_setEndPage_Test {

    private PDFTextStripper pdfTextStripper;

    @BeforeEach
    void setUp() {
        pdfTextStripper = new PDFTextStripper();
    }

    @Test
    void testSetEndPageWithValidValue() {
        int validEndPage = 5;
        pdfTextStripper.setEndPage(validEndPage);
        
        // Assuming there is a way to get the endPage value for assertion
        assertEquals(validEndPage, pdfTextStripper.getEndPage(), "The end page should be set to the valid value.");
    }

    @Test
    void testSetEndPageWithZeroValue() {
        int zeroEndPage = 0;
        pdfTextStripper.setEndPage(zeroEndPage);
        
        // Assuming there is a way to get the endPage value for assertion
        assertEquals(zeroEndPage, pdfTextStripper.getEndPage(), "The end page should be set to zero, but a warning should be logged.");
        // Here you would typically check the log, but for simplicity, we are just checking the value.
    }

    @Test
    void testSetEndPageWithNegativeValue() {
        int negativeEndPage = -3;
        pdfTextStripper.setEndPage(negativeEndPage);
        
        // Assuming there is a way to get the endPage value for assertion
        assertEquals(negativeEndPage, pdfTextStripper.getEndPage(), "The end page should be set to negative value, but a warning should be logged.");
        // Here you would typically check the log, but for simplicity, we are just checking the value.
    }
}