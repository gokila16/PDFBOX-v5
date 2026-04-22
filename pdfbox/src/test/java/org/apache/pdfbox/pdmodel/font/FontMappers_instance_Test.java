package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.pdmodel.font.DefaultFontMapper;
import org.apache.pdfbox.pdmodel.font.FontMapper;
import org.apache.pdfbox.pdmodel.font.FontMappers;

public class FontMappers_instance_Test {

    @Test
    public void shouldReturnDefaultFontMapperInstanceOnFirstCall() throws Exception {
        // Scenario: Verifies that the `instance()` method initializes the static `instance` field with `DefaultFontMapper.INSTANCE` and returns it when called for the first time.
        // Covers branches: Branch 1 (true)
        // Setup: none
        FontMapper actualInstance = FontMappers.instance();
        assertSame(DefaultFontMapper.INSTANCE, actualInstance);
    }

    @Test
    public void shouldReturnSameInstanceOnSubsequentCalls() throws Exception {
        // Scenario: Verifies that subsequent calls to `instance()` return the identical `DefaultFontMapper.INSTANCE` object, demonstrating singleton behavior.
        // Covers branches: Branch 1 (false)
        // Setup:
        FontMapper firstInstance = FontMappers.instance();
        FontMapper secondInstance = FontMappers.instance();
        assertSame(firstInstance, secondInstance);
        assertSame(DefaultFontMapper.INSTANCE, secondInstance);
    }
}