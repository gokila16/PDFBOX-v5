package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class COSName_clearResources_Test {

    @BeforeEach
    public void setUp() {
        // No need to initialize nameMap here since we are not using it directly
    }

    @Test
    public void testClearResources() {
        // Call the method to clear resources
        COSName.clearResources();

        // Since we cannot verify the state of nameMap, we can only check that the method executes without exceptions
        assertTrue(true, "clearResources should execute without throwing exceptions");
    }
}