package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class Splitter_setEndPage_Test {

    @Test
    public void setEndPage_throwsIllegalArgumentException_whenEndIsZero() {
        // Setup: Splitter instance = new Splitter();
        Splitter instance = new Splitter();
        // Assertions: Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(0));
    }

    @Test
    public void setEndPage_throwsIllegalArgumentException_whenEndIsNegative() {
        // Setup: Splitter instance = new Splitter();
        Splitter instance = new Splitter();
        // Assertions: Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(-5));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(-5));
    }

    @Test
    public void setEndPage_doesNotThrowException_whenEndIsPositive() throws Exception {
        // Setup: Splitter instance = new Splitter();
        Splitter instance = new Splitter();
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setEndPage(1));
        Assertions.assertDoesNotThrow(() -> instance.setEndPage(1));
    }
}