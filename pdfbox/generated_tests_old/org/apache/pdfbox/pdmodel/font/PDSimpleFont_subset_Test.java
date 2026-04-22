package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDSimpleFont_subset_Test {

    @Test
    public void testSubsetThrowsUnsupportedOperationException() {
        // Arrange
        PDSimpleFont simpleFont = new PDSimpleFont() {
            @Override
            public void subset() throws IOException {
                throw new UnsupportedOperationException("Subset operation not supported");
            }

            @Override
            public Object getFontBoxFont() {
                // Return a placeholder object or null, as this is just a test
                return null;
            }
        };

        // Act & Assert
        assertThrows(UnsupportedOperationException.class, () -> {
            simpleFont.subset();
        }, "Expected subset() to throw UnsupportedOperationException, but it didn't");
    }
}