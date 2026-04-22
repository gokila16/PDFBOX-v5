package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDFStreamEngine_decreaseLevel_Test {

    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    public void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            private int level = 0;

            @Override
            public void decreaseLevel() {
                --level;
                if (level < 0) {
                    // LOG.error("level is " + level); // Logging is omitted for the test
                }
            }

            public int getLevel() {
                return level;
            }
        };
    }

    @Test
    public void testDecreaseLevelNormal() {
        pdfStreamEngine.decreaseLevel();
        assertEquals(-1, pdfStreamEngine.getLevel());
    }

    @Test
    public void testDecreaseLevelBelowZero() {
        pdfStreamEngine.decreaseLevel(); // level goes to -1
        pdfStreamEngine.decreaseLevel(); // level goes to -2
        assertEquals(-2, pdfStreamEngine.getLevel());
    }

    @Test
    public void testDecreaseLevelMultipleCalls() {
        for (int i = 0; i < 5; i++) {
            pdfStreamEngine.decreaseLevel();
        }
        assertEquals(-5, pdfStreamEngine.getLevel());
    }
}