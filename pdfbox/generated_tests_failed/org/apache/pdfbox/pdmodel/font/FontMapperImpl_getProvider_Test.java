package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test; // Implicitly required for a JUnit 5 test class

public class FontMapperImpl_getProvider_Test {

    @Test
    public void getProviderInitializesWhenNull() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();

        // Method calls:
        FontProvider result = instance.getProvider();

        // Assertions:
        Assertions.assertSame(DefaultFontProvider.INSTANCE, result);
    }

    @Test
    public void getProviderReturnsExistingProvider() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        // First call to getProvider() initializes fontProvider to DefaultFontProvider.INSTANCE
        instance.getProvider();

        // Method calls:
        FontProvider result = instance.getProvider();

        // Assertions:
        Assertions.assertSame(DefaultFontProvider.INSTANCE, result);
    }
}