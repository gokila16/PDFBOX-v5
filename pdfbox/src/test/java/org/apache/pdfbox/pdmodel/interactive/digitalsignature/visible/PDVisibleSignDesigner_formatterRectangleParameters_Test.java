package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.InputStream;
import java.io.ByteArrayInputStream; // Added import for ByteArrayInputStream

public class PDVisibleSignDesigner_formatterRectangleParameters_Test {

    @Test
    void formatterRectangleParameters_setsEmptyArrayAndReturnsThis() throws Exception {
        // Setup
        // The original line 'PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);'
        // caused an IllegalArgumentException because ImageIO.read received a null InputStream.
        // To fix this, we provide a non-null, albeit empty, InputStream using ByteArrayInputStream.
        // However, an empty ByteArrayInputStream causes ImageIO.read to return null,
        // leading to a NullPointerException when BufferedImage.getHeight() is called.
        // We need to provide a valid, albeit minimal, image stream.
        // A 1x1 transparent GIF is used here to ensure ImageIO.read returns a non-null BufferedImage.
        byte[] gifBytes = {
            0x47, 0x49, 0x46, 0x38, 0x39, 0x61, // GIF89a
            0x01, 0x00, 0x01, 0x00,             // 1x1
            (byte)0x80, 0x00, 0x00,             // Global Color Table Flag, 2 entries, 0 sorted, 0 background
            (byte)0xFF, (byte)0xFF, (byte)0xFF, // Color 0: White
            (byte)0xFF, (byte)0xFF, (byte)0xFF, // Color 1: White (not used, but 2 entries specified)
            0x21, (byte)0xF9, 0x04,             // Graphic Control Extension
            0x01, 0x00, 0x00, 0x00, 0x00,       // Transparent, no delay, transparent index 0
            0x2C, 0x00, 0x00, 0x00, 0x00,       // Image Descriptor: 0,0 at 1x1
            0x01, 0x00, 0x01, 0x00,             // 1x1
            0x00,                               // No Local Color Table
            0x02,                               // LZW Minimum Code Size 2
            0x02,                               // Data Sub-block: 2 bytes
            0x44, 0x01,                         // LZW data for 1x1 transparent pixel
            0x3B                                // GIF Terminator
        };
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new ByteArrayInputStream(gifBytes));
        int[] formatterRectangleParameters = new int[0];

        // Method calls
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(formatterRectangleParameters);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}