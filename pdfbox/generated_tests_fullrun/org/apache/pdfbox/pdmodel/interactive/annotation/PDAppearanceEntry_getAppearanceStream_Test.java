package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;

public class PDAppearanceEntry_getAppearanceStream_Test {

    @Test
    void getAppearanceStreamThrowsIllegalStateExceptionWhenNotStream() throws Exception {
        // Setup
        PDAppearanceEntry instance = new PDAppearanceEntry(null);

        // Method calls and Assertions
        Assertions.assertThrows(IllegalStateException.class, () -> instance.getAppearanceStream());
    }
}