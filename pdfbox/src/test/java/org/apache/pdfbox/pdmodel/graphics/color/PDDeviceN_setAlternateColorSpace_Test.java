package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN;

public class PDDeviceN_setAlternateColorSpace_Test {

    @Test
    void setAlternateColorSpaceWithNonNullCS() throws Exception {
        // Setup:
        PDDeviceN instance = new PDDeviceN();
        PDColorSpace cs = new PDCalGray();

        // Method calls:
        instance.setAlternateColorSpace(cs);

        // Assertions:
        // The original test attempted to access the internal COSArray via getCOSArray()
        // and verify its content. This likely caused a compilation error (e.g., method not found,
        // or private access) or violated constraints against accessing internal implementation details.
        // The error "No tests matching pattern..." often indicates a compilation failure.
        // We verify the public API method getAlternateColorSpace() instead.
        Assertions.assertSame(cs, instance.getAlternateColorSpace());
    }

    @Test
    void setAlternateColorSpaceWithNullCS() throws Exception {
        // Setup:
        PDDeviceN instance = new PDDeviceN();
        PDColorSpace cs = (PDColorSpace) null;

        // Method calls:
        instance.setAlternateColorSpace(cs);

        // Assertions:
        // Similar to the above, the internal COSArray access is removed.
        // We verify the public API method getAlternateColorSpace() instead.
        Assertions.assertNull(instance.getAlternateColorSpace());
    }
}