package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.common.PDPageLabelRange;

public class PDPageLabelRange_setStart_Test {

    @Test
    public void setStart_validPositiveInteger() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        Assertions.assertDoesNotThrow(() -> instance.setStart(1));
    }

    @Test
    public void setStart_zero() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        int start = 0;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStart(start));
    }

    @Test
    public void setStart_negativeInteger() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        int start = -5;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStart(start));
    }
}