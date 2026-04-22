package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

class PDPageLabelRange_setStart_Test {

    // Assuming PDPageLabelRange is in the same package or implicitly available.
    // If PDPageLabelRange requires a COSDictionary in its constructor,
    // the setup would need to be adjusted, but the plan specifies `new PDPageLabelRange()`.
    // For the purpose of this test, we assume a default constructor exists.

    @Test
    void setStartThrowsExceptionForZero() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStart(0));
    }

    @Test
    void setStartThrowsExceptionForNegative() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStart(-1));
    }

    @Test
    void setStartSucceedsForPositiveValue() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        Assertions.assertDoesNotThrow(() -> instance.setStart(1));
    }
}