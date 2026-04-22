package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class Splitter_setStartPage_Test {

    // This test method is removed because the Splitter class does not expose a public getStartPage() method,
    // making it impossible to verify the state change under the given constraints.

    @Test
    public void setStartPage_zeroInput_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStartPage(0));
    }

    @Test
    public void setStartPage_negativeInput_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStartPage(-5));
    }
}