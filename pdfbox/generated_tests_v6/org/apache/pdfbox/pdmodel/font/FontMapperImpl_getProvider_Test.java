package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FontMapperImpl_getProvider_Test {

    @Test
    void testGetProviderReturnsDefaultProvider() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        FontProvider provider = instance.getProvider();
        Assertions.assertNotNull(provider); // provider should not be null
    }

    @Test
    void testGetProviderReturnsExistingProvider() throws Exception {
        FontMapperImpl instance = new FontMapperImpl(); 
        FontProvider customProvider = DefaultFontProvider.INSTANCE; // Changed to DefaultFontProvider.INSTANCE
        instance.setProvider(customProvider);
        FontProvider provider = instance.getProvider();
        Assertions.assertEquals(customProvider, provider); // provider should be the custom provider
    }

    @Test
    void testGetProviderThrowsExceptionOnNullProvider() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getProvider());
    }
}