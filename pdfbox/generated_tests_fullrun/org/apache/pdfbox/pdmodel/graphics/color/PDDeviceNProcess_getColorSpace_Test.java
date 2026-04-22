package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceNProcess;

class PDDeviceNProcess_getColorSpace_Test {

    @Test
    void getColorSpaceReturnsNullWhenColorSpaceEntryIsMissing() throws IOException {
        // Setup:
        PDDeviceNProcess instance = new PDDeviceNProcess();

        // Method calls:
        PDColorSpace result = instance.getColorSpace();

        // Assertions:
        assertNull(result);
    }
}