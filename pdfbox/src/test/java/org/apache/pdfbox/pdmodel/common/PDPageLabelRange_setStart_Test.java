package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.IllegalArgumentException;

public class PDPageLabelRange_setStart_Test {

    @Test
    public void setStartThrowsExceptionForNonPositiveStart() throws Exception {
        // Setup:
        PDPageLabelRange instance = new PDPageLabelRange();
        int start = 0;

        // Assertions:
        assertThrows(IllegalArgumentException.class, () -> instance.setStart(start));
    }

    @Test
    public void setStartAcceptsPositiveStartValue() throws Exception {
        // Setup:
        PDPageLabelRange instance = new PDPageLabelRange();
        int start = 1;

        // Assertions:
        assertDoesNotThrow(() -> instance.setStart(start));
    }
}