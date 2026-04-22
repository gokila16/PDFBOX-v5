package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Splitter_setSplitAtPage_Test {

    // Assuming a basic Splitter class exists for compilation purposes,
    // as the actual Splitter class is not provided in the prompt.
    // In a real scenario, this would be the actual Splitter class from the project.
    private static class Splitter {
        private int splitLength;

        public Splitter() {
            // Default constructor, initialize splitLength to a default value if necessary
            // For the purpose of this test, its initial value doesn't matter for setSplitAtPage.
            this.splitLength = 1; // A common default
        }

        public void setSplitAtPage(int split) {
            if (split <= 0) {
                throw new IllegalArgumentException("Number of pages is smaller than one");
            }
            this.splitLength = split;
        }

        // Other methods of Splitter would go here, but are not relevant for this test.
    }

    @Test
    public void setSplitAtPage_validPositiveSplit_noExceptionThrown() throws Exception {
        Splitter instance = new Splitter();
        instance.setSplitAtPage(1);
        // No explicit assertion needed, test passes if no exception is thrown
    }

    @Test
    public void setSplitAtPage_zeroSplit_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setSplitAtPage(0));
    }

    @Test
    public void setSplitAtPage_negativeSplit_throwsIllegalArgumentException() {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setSplitAtPage(-1));
    }
}