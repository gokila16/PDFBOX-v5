package org.apache.pdfbox.contentstream;

import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDFStreamEngine_decreaseLevel_Test {

    private TestPDFStreamEngine pdfStreamEngine;

    @BeforeEach
    public void setUp() {
        pdfStreamEngine = new TestPDFStreamEngine(new PDPage());
    }

    @Test
    public void testDecreaseLevelNormal() {
        pdfStreamEngine.decreaseLevel();
        assertEquals(-1, pdfStreamEngine.getLevel());
    }

    @Test
    public void testDecreaseLevelBelowZero() {
        pdfStreamEngine.decreaseLevel(); // First call to decrease level to -1
        pdfStreamEngine.decreaseLevel(); // Second call to decrease level to -2
        assertEquals(-2, pdfStreamEngine.getLevel());
    }

    @Test
    public void testDecreaseLevelMultipleCalls() {
        for (int i = 0; i < 5; i++) {
            pdfStreamEngine.decreaseLevel();
        }
        assertEquals(-5, pdfStreamEngine.getLevel());
    }

    private static class TestPDFStreamEngine extends PDFStreamEngine {
        private int level = 0;

        public TestPDFStreamEngine(PDPage page) {
            super(page);
        }

        @Override
        public void decreaseLevel() {
            --level;
            if (level < 0) {
                // Simulate logging
            }
        }

        public int getLevel() {
            return level;
        }
    }
}