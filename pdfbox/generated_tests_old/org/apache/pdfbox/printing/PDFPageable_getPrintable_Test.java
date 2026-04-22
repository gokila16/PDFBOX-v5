package org.apache.pdfbox.printing;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.print.Printable;
import org.apache.pdfbox.pdmodel.PDDocument; // Assuming PDDocument is the correct class to use
import org.apache.pdfbox.printing.Orientation; // Assuming Orientation is the correct class to use

public class PDFPageable_getPrintable_Test {

    private PDFPageable pdfPageable;
    private PDDocument mockDocument; // Changed to PDDocument

    @BeforeEach
    public void setUp() {
        mockDocument = Mockito.mock(PDDocument.class); // Mocking PDDocument
        // Assuming Orientation is an enum or class that can be instantiated
        pdfPageable = new PDFPageable(mockDocument, Orientation.PORTRAIT); // Use a valid Orientation
    }

    @Test
    public void testGetPrintable_ValidPageIndex_ReturnsPrintable() {
        int validPageIndex = 0; // A valid page index within the range
        Printable printable = pdfPageable.getPrintable(validPageIndex);
        
        assertNotNull(printable, "Expected a non-null Printable object for a valid page index.");
        assertTrue(printable instanceof PDFPrintable, "Expected the Printable object to be an instance of PDFPrintable.");
    }

    @Test
    public void testGetPrintable_InvalidPageIndex_ThrowsIndexOutOfBoundsException() {
        int invalidPageIndex = 1; // Assuming there is only one page for the mock document
        
        IndexOutOfBoundsException exception = assertThrows(IndexOutOfBoundsException.class, () -> {
            pdfPageable.getPrintable(invalidPageIndex);
        });
        
        assertEquals(invalidPageIndex + " >= " + 1, exception.getMessage(), "Exception message should indicate the out of bounds index.");
    }

    @Test
    public void testGetPrintable_ZeroPageIndex_ReturnsPrintable() {
        int zeroPageIndex = 0; // Testing the first page index
        Printable printable = pdfPageable.getPrintable(zeroPageIndex);
        
        assertNotNull(printable, "Expected a non-null Printable object for the first page index.");
        assertTrue(printable instanceof PDFPrintable, "Expected the Printable object to be an instance of PDFPrintable.");
    }
}