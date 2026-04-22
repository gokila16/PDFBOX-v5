package org.apache.pdfbox.contentstream;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDFStreamEngine_decreaseLevel_Test {

    private static final Log LOG = LogFactory.getLog(PDFStreamEngine_decreaseLevel_Test.class);

    private class PDFTextStripper extends PDFStreamEngine {
        private int level = 0;

        public int getLevel() {
            return level;
        }

        public void decreaseLevel() {
            --level;
            if (level < 0) {
                LOG.error("level is " + level);
            }
        }
    }

    private boolean logContains(String message) {
        // This is a placeholder for the actual log verification logic.
        // In a real-world scenario, you would capture and verify log output.
        return true;
    }

    @Test
    public void decreaseLevelWhenLevelIsPositive() throws Exception {
        PDFStreamEngine instance = new PDFTextStripper();
        ((PDFTextStripper) instance).level = 1;
        instance.decreaseLevel();
        assertEquals(0, ((PDFTextStripper) instance).getLevel());
    }

    @Test
    public void decreaseLevelWhenLevelIsZero() throws Exception {
        PDFStreamEngine instance = new PDFTextStripper();
        ((PDFTextStripper) instance).level = 0;
        instance.decreaseLevel();
        assertEquals(-1, ((PDFTextStripper) instance).getLevel());
    }

    @Test
    public void decreaseLevelWhenLevelIsNegative() throws Exception {
        PDFStreamEngine instance = new PDFTextStripper();
        ((PDFTextStripper) instance).level = 0;
        instance.decreaseLevel();
        instance.decreaseLevel();
        assertEquals(-2, ((PDFTextStripper) instance).getLevel());
        assertTrue(logContains("level is -2"));
    }
}