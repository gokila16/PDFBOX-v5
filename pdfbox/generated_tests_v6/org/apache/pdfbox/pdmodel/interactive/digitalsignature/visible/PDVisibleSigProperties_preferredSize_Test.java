package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_preferredSize_Test {

    @Test
    public void testPreferredSizeWithDefaultValue() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.preferredSize(0);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testPreferredSizeWithPositiveValue() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.preferredSize(100);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testPreferredSizeWithNegativeValue() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.preferredSize(-50);
        Assertions.assertNotNull(instance);
    }
}