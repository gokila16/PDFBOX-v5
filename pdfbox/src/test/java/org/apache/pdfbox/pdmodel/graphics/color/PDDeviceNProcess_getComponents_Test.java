package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

class PDDeviceNProcess_getComponents_Test {

    @Test
    void getComponentsReturnsEmptyListWhenNoComponentsArray() throws Exception {
        // Scenario: Verifies that an an empty list is returned when the internal dictionary
        // does not contain a COSArray for COSName.COMPONENTS.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDDeviceNProcess instance = new PDDeviceNProcess();
        // Method calls:
        List<String> result = instance.getComponents();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }
}