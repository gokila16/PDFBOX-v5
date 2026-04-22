package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class FontMappers_instance_Test {

    @Test
    void shouldReturnNonNullInstanceOnFirstCall() throws Exception {
        // Scenario: Verifies that the `instance()` method returns a non-null `FontMapper` object when called for the first time.
        // Covers branches: Branch 1 (true path)
        // Setup: none
        FontMapper fontMapper = FontMappers.instance();
        assertNotNull(fontMapper);
    }

    @Test
    void shouldReturnSameInstanceOnSubsequentCalls() throws Exception {
        // Scenario: Verifies that the `instance()` method always returns the same `FontMapper` object across multiple calls, demonstrating its singleton behavior.
        // Covers branches: Branch 1 (true path, false path)
        // Setup: none
        FontMapper firstInstance = FontMappers.instance();
        FontMapper secondInstance = FontMappers.instance();
        FontMapper thirdInstance = FontMappers.instance();
        assertNotNull(firstInstance);
        assertSame(firstInstance, secondInstance);
        assertSame(firstInstance, thirdInstance);
    }
}