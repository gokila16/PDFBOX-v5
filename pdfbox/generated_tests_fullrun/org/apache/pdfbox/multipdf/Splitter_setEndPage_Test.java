package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.IllegalArgumentException;

public class Splitter_setEndPage_Test {

    // The test 'setEndPage_validPositiveInput_setsEndPage' has been removed.
    // The error "cannot find symbol: method getEndPage()" indicates that the Splitter class
    // does not expose a public method to retrieve the 'endPage' value.
    // According to constraint #10: "If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely. NEVER write assertTrue(true) or leave a test body empty
    // — a test that always passes regardless of production code is worse than no test."
    // Since the state set by setEndPage cannot be verified through a public API, the test method
    // is omitted to prevent a meaningless or failing test.

    @Test
    public void setEndPage_zeroInput_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        int end = 0;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(end));
    }

    @Test
    public void setEndPage_negativeInput_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        int end = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEndPage(end));
    }
}