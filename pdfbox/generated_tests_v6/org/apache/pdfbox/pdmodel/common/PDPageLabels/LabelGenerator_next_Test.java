package org.apache.pdfbox.pdmodel.common.PDPageLabels;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class LabelGenerator_next_Test {

    private LabelGenerator generator;

    @BeforeEach
    void setUp() {
        // Setup code can be added here if needed for multiple tests
    }

    @Test
    void happyPathNext() throws Exception {
        LabelInfo labelInfo = new LabelInfo("Page", "1", 1);
        generator = new LabelGenerator(labelInfo, 5);
        String result = generator.next();
        Assertions.assertEquals("Page1", result);
    }

    @Test
    void edgeCaseNextWithNullLabel() throws Exception {
        LabelInfo labelInfo = new LabelInfo(null, "1", 1);
        generator = new LabelGenerator(labelInfo, 5);
        String result = generator.next();
        Assertions.assertEquals("1", result);
    }

    @Test
    void exceptionOnNoNext() throws Exception {
        LabelInfo labelInfo = new LabelInfo("Page", "1", 1);
        generator = new LabelGenerator(labelInfo, 1);
        generator.next(); // consume the only label
        Assertions.assertThrows(NoSuchElementException.class, () -> generator.next());
    }
}