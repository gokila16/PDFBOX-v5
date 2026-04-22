package org.apache.pdfbox.pdmodel.common.PDPageLabels;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class LabelGenerator_remove_Test {

    private final PDPageLabels.LabelGenerator receiver = new PDPageLabels.LabelGenerator();

    @Test
    void removeThrowsUnsupportedOperationException() throws Exception {
        Assertions.assertThrows(UnsupportedOperationException.class, () -> receiver.remove());
    }

    @Test
    void removeDoesNotAllowRemoval() throws Exception {
        Assertions.assertThrows(UnsupportedOperationException.class, () -> receiver.remove());
    }
}