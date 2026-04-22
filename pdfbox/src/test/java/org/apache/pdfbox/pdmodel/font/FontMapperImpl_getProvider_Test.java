package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.pdmodel.font.FontMapperImpl;
import org.apache.pdfbox.pdmodel.font.FontProvider;
import org.apache.pdfbox.pdmodel.font.DefaultFontProvider;

public class FontMapperImpl_getProvider_Test {

    @Test
    public void getProviderInitialCallInitializesDefaultProvider() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();

        // Method calls:
        FontProvider result = instance.getProvider();

        // Assertions:
        assertSame(DefaultFontProvider.INSTANCE, result);
    }

    @Test
    public void getProviderSubsequentCallReturnsExistingProvider() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        instance.getProvider(); // Initialize the provider once

        // Method calls:
        FontProvider result = instance.getProvider();

        // Assertions:
        assertSame(DefaultFontProvider.INSTANCE, result);
    }
}