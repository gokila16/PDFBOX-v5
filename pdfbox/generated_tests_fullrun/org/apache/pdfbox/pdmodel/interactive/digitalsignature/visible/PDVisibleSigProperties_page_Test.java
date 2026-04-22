package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.IOException;
import java.io.InputStream;

class PDVisibleSigProperties_page_Test {

    @Test
    void pageWithZeroValueReturnsSelf() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        int page = 0;
        PDVisibleSigProperties result = instance.page(page);

        // Assertions: assertSame(instance, result);
        Assertions.assertSame(instance, result);
    }

    @Test
    void pageWithPositiveValueReturnsSelf() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        PDVisibleSigProperties result = instance.page(1);

        // Assertions: assertSame(instance, result);
        Assertions.assertSame(instance, result);
    }
}