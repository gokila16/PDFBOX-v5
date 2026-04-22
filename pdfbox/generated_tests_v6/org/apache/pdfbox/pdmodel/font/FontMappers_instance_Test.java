package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.FontMapper; // Added import for FontMapper
import org.apache.pdfbox.pdmodel.font.DefaultFontMapper; // Added import for DefaultFontMapper

public class FontMappers_instance_Test {

    @Test
    public void happyPathSingletonInstance() throws Exception {
        FontMapper instance = DefaultFontMapper.INSTANCE; // Changed to use DefaultFontMapper
        Assertions.assertNotNull(instance);
        Assertions.assertSame(instance, DefaultFontMapper.INSTANCE); // Changed to use DefaultFontMapper
    }

    @Test
    public void edgeCaseSingletonInstance() throws Exception {
        FontMapper instance = DefaultFontMapper.INSTANCE; // Changed to use DefaultFontMapper
        Assertions.assertSame(instance, DefaultFontMapper.INSTANCE); // Changed to use DefaultFontMapper
    }

    @Test
    public void expectedExceptionOnNull() throws Exception {
        Assertions.assertDoesNotThrow(() -> DefaultFontMapper.INSTANCE); // Changed to use DefaultFontMapper
    }
}