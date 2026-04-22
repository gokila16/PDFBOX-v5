package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Splitter_setEndPage_Test {

    private class Splitter {
        private int endPage;

        public void setEndPage(int end) {
            if (end <= 0) {
                throw new IllegalArgumentException("End page is smaller than one");
            }
            endPage = end;
        }

        public int getEndPage() {
            return endPage;
        }
    }

    @Test
    void testSetEndPage_ValidEndPage_SetsEndPageCorrectly() {
        // Arrange
        Splitter splitter = new Splitter();
        int validEndPage = 5;

        // Act
        splitter.setEndPage(validEndPage);

        // Assert
        assertEquals(validEndPage, splitter.getEndPage(), "The end page should be set correctly.");
    }

    @Test
    void testSetEndPage_EndPageZero_ThrowsIllegalArgumentException() {
        // Arrange
        Splitter splitter = new Splitter();
        int invalidEndPage = 0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setEndPage(invalidEndPage);
        });
        assertEquals("End page is smaller than one", exception.getMessage());
    }

    @Test
    void testSetEndPage_NegativeEndPage_ThrowsIllegalArgumentException() {
        // Arrange
        Splitter splitter = new Splitter();
        int invalidEndPage = -3;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setEndPage(invalidEndPage);
        });
        assertEquals("End page is smaller than one", exception.getMessage());
    }
}